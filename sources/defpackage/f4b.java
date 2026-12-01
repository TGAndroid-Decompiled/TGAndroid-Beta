package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class f4b extends FrameLayout implements gr7 {
    public final qec a;
    public final vsb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final e4b h;
    public k7c n;
    public String r;

    public f4b(Context context, boolean z, long j, int i, int i2, int i3, vsb vsbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = vsbVar;
        this.h = new e4b(i2, i, j, z);
        qec qecVar = new qec(context, i2, i3, true, new ym8(this, (byte) 29), new zka(this, (byte) 11), null, vsbVar);
        this.a = qecVar;
        addView(qecVar, rxe.c(-1.0f, -1));
        qecVar.setOnScrollListener(new st7(this, (byte) 29));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.A3;
        qec qecVar = this.a;
        if (i == i3) {
            qecVar.g3.O(true);
            if (qecVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < qecVar.getChildCount(); i4++) {
                    if (!(qecVar.getChildAt(i4) instanceof rm4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == kr7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                qecVar.g3.O(true);
            }
        } else if (i == kr7.c4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            qecVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            kr7.f(i2).b(this, kr7.E3);
        } else {
            kr7.f(i2).b(this, kr7.A3);
            if (this.e) {
                kr7.f(i2).b(this, kr7.c4);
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
            kr7.f(i2).n(this, kr7.E3);
            return;
        }
        kr7.f(i2).n(this, kr7.A3);
        if (this.e) {
            kr7.f(i2).n(this, kr7.c4);
        }
    }
}
