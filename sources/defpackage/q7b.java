package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class q7b extends FrameLayout implements nu7 {
    public final whc a;
    public final ewb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final o7b h;
    public qac n;
    public String r;

    public q7b(Context context, boolean z, long j, int i, int i2, int i3, ewb ewbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = ewbVar;
        this.h = new o7b(i2, i, j, z);
        whc whcVar = new whc(context, i2, i3, true, new p7b(this, (byte) 0), new una(this, (byte) 12), null, ewbVar);
        this.a = whcVar;
        addView(whcVar, b1f.c(-1.0f, -1));
        whcVar.setOnScrollListener(new y6b(this, (byte) 1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.C3;
        whc whcVar = this.a;
        if (i == i3) {
            whcVar.h3.O(true);
            if (whcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < whcVar.getChildCount(); i4++) {
                    if (!(whcVar.getChildAt(i4) instanceof ao4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == ru7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                whcVar.h3.O(true);
            }
        } else if (i == ru7.e4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            whcVar.h3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            ru7.f(i2).b(this, ru7.G3);
        } else {
            ru7.f(i2).b(this, ru7.C3);
            if (this.e) {
                ru7.f(i2).b(this, ru7.e4);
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
            ru7.f(i2).n(this, ru7.G3);
            return;
        }
        ru7.f(i2).n(this, ru7.C3);
        if (this.e) {
            ru7.f(i2).n(this, ru7.e4);
        }
    }
}
