package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class q6b extends FrameLayout implements nt7 {
    public final fhc a;
    public final hvb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final n6b h;
    public w9c n;
    public String r;

    public q6b(Context context, boolean z, long j, int i, int i2, int i3, hvb hvbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = hvbVar;
        this.h = new n6b(i2, i, j, z);
        fhc fhcVar = new fhc(context, i2, i3, true, new o6b(this, (byte) 0), new eqa(this, (byte) 10), null, hvbVar);
        this.a = fhcVar;
        addView(fhcVar, j0f.c(-1.0f, -1));
        fhcVar.setOnScrollListener(new p6b(this, (byte) 0));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.C3;
        fhc fhcVar = this.a;
        if (i == i3) {
            fhcVar.g3.O(true);
            if (fhcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < fhcVar.getChildCount(); i4++) {
                    if (!(fhcVar.getChildAt(i4) instanceof vn4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == rt7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                fhcVar.g3.O(true);
            }
        } else if (i == rt7.e4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            fhcVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            rt7.f(i2).b(this, rt7.G3);
        } else {
            rt7.f(i2).b(this, rt7.C3);
            if (this.e) {
                rt7.f(i2).b(this, rt7.e4);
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
            rt7.f(i2).n(this, rt7.G3);
            return;
        }
        rt7.f(i2).n(this, rt7.C3);
        if (this.e) {
            rt7.f(i2).n(this, rt7.e4);
        }
    }
}
