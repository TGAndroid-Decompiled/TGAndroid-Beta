package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class e2b extends FrameLayout implements kp7 {
    public final scc a;
    public final wqb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final d2b h;
    public l5c n;
    public String r;

    public e2b(Context context, boolean z, long j, int i, int i2, int i3, wqb wqbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = wqbVar;
        this.h = new d2b(i2, i, j, z);
        scc sccVar = new scc(context, i2, i3, true, new tl8(this, (byte) 28), new eha(this, (byte) 13), null, wqbVar);
        this.a = sccVar;
        addView(sccVar, dve.c(-1.0f, -1));
        sccVar.setOnScrollListener(new ur7(this, (byte) 28));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.A3;
        scc sccVar = this.a;
        if (i == i3) {
            sccVar.g3.O(true);
            if (sccVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < sccVar.getChildCount(); i4++) {
                    if (!(sccVar.getChildAt(i4) instanceof xl4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == op7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                sccVar.g3.O(true);
            }
        } else if (i == op7.d4 && this.n != null && !TextUtils.equals(this.r, c.C(this.c).x())) {
            sccVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            op7.f(i2).b(this, op7.E3);
        } else {
            op7.f(i2).b(this, op7.A3);
            if (this.e) {
                op7.f(i2).b(this, op7.d4);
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
            op7.f(i2).n(this, op7.E3);
            return;
        }
        op7.f(i2).n(this, op7.A3);
        if (this.e) {
            op7.f(i2).n(this, op7.d4);
        }
    }
}
