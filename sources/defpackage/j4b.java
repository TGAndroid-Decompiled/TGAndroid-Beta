package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class j4b extends FrameLayout implements kr7 {
    public final vec a;
    public final atb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final i4b h;
    public p7c n;
    public String r;

    public j4b(Context context, boolean z, long j, int i, int i2, int i3, atb atbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = atbVar;
        this.h = new i4b(i2, i, j, z);
        vec vecVar = new vec(context, i2, i3, true, new cn8(this, (byte) 29), new ioa(this, (byte) 10), null, atbVar);
        this.a = vecVar;
        addView(vecVar, vxe.c(-1.0f, -1));
        vecVar.setOnScrollListener(new wt7(this, (byte) 29));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.A3;
        vec vecVar = this.a;
        if (i == i3) {
            vecVar.g3.O(true);
            if (vecVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < vecVar.getChildCount(); i4++) {
                    if (!(vecVar.getChildAt(i4) instanceof rm4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == or7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                vecVar.g3.O(true);
            }
        } else if (i == or7.c4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            vecVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            or7.f(i2).b(this, or7.E3);
        } else {
            or7.f(i2).b(this, or7.A3);
            if (this.e) {
                or7.f(i2).b(this, or7.c4);
            }
        }
        this.a.g3.O(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            or7.f(i2).n(this, or7.E3);
            return;
        }
        or7.f(i2).n(this, or7.A3);
        if (this.e) {
            or7.f(i2).n(this, or7.c4);
        }
    }
}
