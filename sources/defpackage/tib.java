package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class tib extends FrameLayout implements a38 {
    public final cee a;
    public final krd b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final rib h;
    public l6e n;
    public String r;

    public tib(Context context, boolean z, long j, int i, int i2, int i3, krd krdVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = krdVar;
        this.h = new rib(i2, i, j, z);
        cee ceeVar = new cee(context, i2, i3, true, new sib(this, (byte) 0), new qha(this, (byte) 18), null, krdVar);
        this.a = ceeVar;
        addView(ceeVar, tzg.c(-1.0f, -1));
        ceeVar.setOnScrollListener(new ncb(this, (byte) 2));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.F3;
        cee ceeVar = this.a;
        if (i == i3) {
            ceeVar.j3.O(true);
            if (ceeVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < ceeVar.getChildCount(); i4++) {
                    if (!(ceeVar.getChildAt(i4) instanceof it4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == e38.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                ceeVar.j3.O(true);
            }
        } else if (i == e38.i4 && this.n != null && !TextUtils.equals(this.r, c.F(this.c).A())) {
            ceeVar.j3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            e38.f(i2).b(this, e38.J3);
        } else {
            e38.f(i2).b(this, e38.F3);
            if (this.e) {
                e38.f(i2).b(this, e38.i4);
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
            e38.f(i2).n(this, e38.J3);
            return;
        }
        e38.f(i2).n(this, e38.F3);
        if (this.e) {
            e38.f(i2).n(this, e38.i4);
        }
    }
}
