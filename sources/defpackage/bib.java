package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class bib extends FrameLayout implements r28 {
    public final ptc a;
    public final z6c b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final zhb h;
    public zlc n;
    public String r;

    public bib(Context context, boolean z, long j, int i, int i2, int i3, z6c z6cVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = z6cVar;
        this.h = new zhb(i2, i, j, z);
        ptc ptcVar = new ptc(context, i2, i3, true, new aib(this, (byte) 0), new cka(this, (byte) 16), null, z6cVar);
        this.a = ptcVar;
        addView(ptcVar, eff.c(-1.0f, -1));
        ptcVar.setOnScrollListener(new wbb(this, (byte) 2));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.F3;
        ptc ptcVar = this.a;
        if (i == i3) {
            ptcVar.j3.O(true);
            if (ptcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < ptcVar.getChildCount(); i4++) {
                    if (!(ptcVar.getChildAt(i4) instanceof nt4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == v28.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                ptcVar.j3.O(true);
            }
        } else if (i == v28.i4 && this.n != null && !TextUtils.equals(this.r, c.F(this.c).A())) {
            ptcVar.j3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            v28.f(i2).b(this, v28.J3);
        } else {
            v28.f(i2).b(this, v28.F3);
            if (this.e) {
                v28.f(i2).b(this, v28.i4);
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
            v28.f(i2).n(this, v28.J3);
            return;
        }
        v28.f(i2).n(this, v28.F3);
        if (this.e) {
            v28.f(i2).n(this, v28.i4);
        }
    }
}
