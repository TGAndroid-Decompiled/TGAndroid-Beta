package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class i9b extends FrameLayout implements ax7 {
    public final l8f a;
    public final ule b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final g9b h;
    public q0f n;
    public String r;

    public i9b(Context context, boolean z, long j, int i, int i2, int i3, ule uleVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = uleVar;
        this.h = new g9b(i2, i, j, z);
        l8f l8fVar = new l8f(context, i2, i3, true, new h9b(this, (byte) 0), new w6a(this, (byte) 19), null, uleVar);
        this.a = l8fVar;
        addView(l8fVar, euh.c(-1.0f, -1));
        l8fVar.setOnScrollListener(new aua(this, (byte) 5));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.F3;
        l8f l8fVar = this.a;
        if (i == i3) {
            l8fVar.j3.O(true);
            if (l8fVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < l8fVar.getChildCount(); i4++) {
                    if (!(l8fVar.getChildAt(i4) instanceof lp4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == ex7.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                l8fVar.j3.O(true);
            }
        } else if (i == ex7.i4 && this.n != null && !TextUtils.equals(this.r, c.F(this.c).A())) {
            l8fVar.j3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            ex7.f(i2).b(this, ex7.J3);
        } else {
            ex7.f(i2).b(this, ex7.F3);
            if (this.e) {
                ex7.f(i2).b(this, ex7.i4);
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
            ex7.f(i2).n(this, ex7.J3);
            return;
        }
        ex7.f(i2).n(this, ex7.F3);
        if (this.e) {
            ex7.f(i2).n(this, ex7.i4);
        }
    }
}
