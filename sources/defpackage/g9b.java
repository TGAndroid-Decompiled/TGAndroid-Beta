package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class g9b extends FrameLayout implements nv7 {
    public final wjc a;
    public final yxb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final e9b h;
    public qcc n;
    public String r;

    public g9b(Context context, boolean z, long j, int i, int i2, int i3, yxb yxbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = yxbVar;
        this.h = new e9b(i2, i, j, z);
        wjc wjcVar = new wjc(context, i2, i3, true, new f9b(this, (byte) 0), new mpa(this, (byte) 11), null, yxbVar);
        this.a = wjcVar;
        addView(wjcVar, h3f.c(-1.0f, -1));
        wjcVar.setOnScrollListener(new n8b(this, (byte) 1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.C3;
        wjc wjcVar = this.a;
        if (i == i3) {
            wjcVar.h3.O(true);
            if (wjcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < wjcVar.getChildCount(); i4++) {
                    if (!(wjcVar.getChildAt(i4) instanceof qo4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == rv7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                wjcVar.h3.O(true);
            }
        } else if (i == rv7.e4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            wjcVar.h3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            rv7.f(i2).b(this, rv7.G3);
        } else {
            rv7.f(i2).b(this, rv7.C3);
            if (this.e) {
                rv7.f(i2).b(this, rv7.e4);
            }
        }
        this.a.h3.O(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            rv7.f(i2).n(this, rv7.G3);
            return;
        }
        rv7.f(i2).n(this, rv7.C3);
        if (this.e) {
            rv7.f(i2).n(this, rv7.e4);
        }
    }
}
