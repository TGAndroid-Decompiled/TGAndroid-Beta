package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class c5b extends FrameLayout implements as7 {
    public final qfc a;
    public final stb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final b5b h;
    public i8c n;
    public String r;

    public c5b(Context context, boolean z, long j, int i, int i2, int i3, stb stbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = stbVar;
        this.h = new b5b(i2, i, j, z);
        qfc qfcVar = new qfc(context, i2, i3, true, new rn8(this, (byte) 29), new xoa(this, (byte) 10), null, stbVar);
        this.a = qfcVar;
        addView(qfcVar, sye.c(-1.0f, -1));
        qfcVar.setOnScrollListener(new mu7(this, (byte) 29));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.A3;
        qfc qfcVar = this.a;
        if (i == i3) {
            qfcVar.g3.O(true);
            if (qfcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < qfcVar.getChildCount(); i4++) {
                    if (!(qfcVar.getChildAt(i4) instanceof mn4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == es7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                qfcVar.g3.O(true);
            }
        } else if (i == es7.c4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            qfcVar.g3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            es7.f(i2).b(this, es7.E3);
        } else {
            es7.f(i2).b(this, es7.A3);
            if (this.e) {
                es7.f(i2).b(this, es7.c4);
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
            es7.f(i2).n(this, es7.E3);
            return;
        }
        es7.f(i2).n(this, es7.A3);
        if (this.e) {
            es7.f(i2).n(this, es7.c4);
        }
    }
}
