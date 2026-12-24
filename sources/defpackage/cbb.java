package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class cbb extends FrameLayout implements tw7 {
    public final pmc a;
    public final k0c b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final abb h;
    public ifc n;
    public String r;

    public cbb(Context context, boolean z, long j, int i, int i2, int i3, k0c k0cVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = k0cVar;
        this.h = new abb(i2, i, j, z);
        pmc pmcVar = new pmc(context, i2, i3, true, new bbb(this, (byte) 0), new eea(this, (byte) 15), null, k0cVar);
        this.a = pmcVar;
        addView(pmcVar, o6f.c(-1.0f, -1));
        pmcVar.setOnScrollListener(new kab(this, (byte) 1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.F3;
        pmc pmcVar = this.a;
        if (i == i3) {
            pmcVar.g3.O(true);
            if (pmcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < pmcVar.getChildCount(); i4++) {
                    if (!(pmcVar.getChildAt(i4) instanceof po4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == xw7.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                pmcVar.g3.O(true);
            }
        } else if (i == xw7.h4 && this.n != null && !TextUtils.equals(this.r, c.F(this.c).A())) {
            pmcVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            xw7.f(i2).b(this, xw7.J3);
        } else {
            xw7.f(i2).b(this, xw7.F3);
            if (this.e) {
                xw7.f(i2).b(this, xw7.h4);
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
            xw7.f(i2).n(this, xw7.J3);
            return;
        }
        xw7.f(i2).n(this, xw7.F3);
        if (this.e) {
            xw7.f(i2).n(this, xw7.h4);
        }
    }
}
