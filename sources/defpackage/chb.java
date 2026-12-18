package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class chb extends FrameLayout implements r18 {
    public final qsc a;
    public final f6c b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final ahb h;
    public dlc n;
    public String r;

    public chb(Context context, boolean z, long j, int i, int i2, int i3, f6c f6cVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = f6cVar;
        this.h = new ahb(i2, i, j, z);
        qsc qscVar = new qsc(context, i2, i3, true, new bhb(this, (byte) 0), new uva(this, (byte) 13), null, f6cVar);
        this.a = qscVar;
        addView(qscVar, zdf.c(-1.0f, -1));
        qscVar.setOnScrollListener(new kgb(this, (byte) 1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.C3;
        qsc qscVar = this.a;
        if (i == i3) {
            qscVar.k3.O(true);
            if (qscVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < qscVar.getChildCount(); i4++) {
                    if (!(qscVar.getChildAt(i4) instanceof js4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == v18.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                qscVar.k3.O(true);
            }
        } else if (i == v18.e4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            qscVar.k3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            v18.f(i2).b(this, v18.G3);
        } else {
            v18.f(i2).b(this, v18.C3);
            if (this.e) {
                v18.f(i2).b(this, v18.e4);
            }
        }
        this.a.k3.O(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            v18.f(i2).n(this, v18.G3);
            return;
        }
        v18.f(i2).n(this, v18.C3);
        if (this.e) {
            v18.f(i2).n(this, v18.e4);
        }
    }
}
