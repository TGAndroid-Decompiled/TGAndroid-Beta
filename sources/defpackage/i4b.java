package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class i4b extends FrameLayout implements jr7 {
    public final tec a;
    public final ysb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final h4b h;
    public n7c n;
    public String r;

    public i4b(Context context, boolean z, long j, int i, int i2, int i3, ysb ysbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = ysbVar;
        this.h = new h4b(i2, i, j, z);
        tec tecVar = new tec(context, i2, i3, true, new bn8(this, (byte) 29), new cla(this, (byte) 11), null, ysbVar);
        this.a = tecVar;
        addView(tecVar, uxe.c(-1.0f, -1));
        tecVar.setOnScrollListener(new vt7(this, (byte) 29));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.A3;
        tec tecVar = this.a;
        if (i == i3) {
            tecVar.g3.O(true);
            if (tecVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < tecVar.getChildCount(); i4++) {
                    if (!(tecVar.getChildAt(i4) instanceof sm4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == nr7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                tecVar.g3.O(true);
            }
        } else if (i == nr7.c4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            tecVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            nr7.f(i2).b(this, nr7.E3);
        } else {
            nr7.f(i2).b(this, nr7.A3);
            if (this.e) {
                nr7.f(i2).b(this, nr7.c4);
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
            nr7.f(i2).n(this, nr7.E3);
            return;
        }
        nr7.f(i2).n(this, nr7.A3);
        if (this.e) {
            nr7.f(i2).n(this, nr7.c4);
        }
    }
}
