package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class p7b extends FrameLayout implements uv7 {
    public final t4f a;
    public final wie b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final n7b h;
    public nxe n;
    public String r;

    public p7b(Context context, boolean z, long j, int i, int i2, int i3, wie wieVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = wieVar;
        this.h = new n7b(i2, i, j, z);
        t4f t4fVar = new t4f(context, i2, i3, true, new o7b(this, (byte) 0), new saa(this, (byte) 16), null, wieVar);
        this.a = t4fVar;
        addView(t4fVar, nqh.c(-1.0f, -1));
        t4fVar.setOnScrollListener(new hsa(this, (byte) 5));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.F3;
        t4f t4fVar = this.a;
        if (i == i3) {
            t4fVar.j3.O(true);
            if (t4fVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < t4fVar.getChildCount(); i4++) {
                    if (!(t4fVar.getChildAt(i4) instanceof kp4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == yv7.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                t4fVar.j3.O(true);
            }
        } else if (i == yv7.i4 && this.n != null && !TextUtils.equals(this.r, c.F(this.c).A())) {
            t4fVar.j3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            yv7.f(i2).b(this, yv7.J3);
        } else {
            yv7.f(i2).b(this, yv7.F3);
            if (this.e) {
                yv7.f(i2).b(this, yv7.i4);
            }
        }
        this.a.j3.O(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            yv7.f(i2).n(this, yv7.J3);
            return;
        }
        yv7.f(i2).n(this, yv7.F3);
        if (this.e) {
            yv7.f(i2).n(this, yv7.i4);
        }
    }
}
