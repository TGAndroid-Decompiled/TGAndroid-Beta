package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class e3b extends FrameLayout implements hq7 {
    public final odc a;
    public final trb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final d3b h;
    public i6c n;
    public String r;

    public e3b(Context context, boolean z, long j, int i, int i2, int i3, trb trbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = trbVar;
        this.h = new d3b(i2, i, j, z);
        odc odcVar = new odc(context, i2, i3, true, new wl8(this, (byte) 29), new bna(this, (byte) 10), null, trbVar);
        this.a = odcVar;
        addView(odcVar, rwe.c(-1.0f, -1));
        odcVar.setOnScrollListener(new jc8(this, (byte) 28));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.A3;
        odc odcVar = this.a;
        if (i == i3) {
            odcVar.g3.O(true);
            if (odcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < odcVar.getChildCount(); i4++) {
                    if (!(odcVar.getChildAt(i4) instanceof ul4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == lq7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                odcVar.g3.O(true);
            }
        } else if (i == lq7.c4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            odcVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            lq7.f(i2).b(this, lq7.E3);
        } else {
            lq7.f(i2).b(this, lq7.A3);
            if (this.e) {
                lq7.f(i2).b(this, lq7.c4);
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
            lq7.f(i2).n(this, lq7.E3);
            return;
        }
        lq7.f(i2).n(this, lq7.A3);
        if (this.e) {
            lq7.f(i2).n(this, lq7.c4);
        }
    }
}
