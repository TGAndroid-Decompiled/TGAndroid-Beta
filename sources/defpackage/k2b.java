package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class k2b extends FrameLayout implements ss7 {
    public final pgf a;
    public final wue b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final i2b h;
    public a9f n;
    public String r;

    public k2b(Context context, boolean z, long j, int i, int i2, int i3, wue wueVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = wueVar;
        this.h = new i2b(i2, i, j, z);
        pgf pgfVar = new pgf(context, i2, i3, true, new j2b(this, (byte) 0), new uv9(this, (byte) 22), null, wueVar);
        this.a = pgfVar;
        addView(pgfVar, g2i.c(-1.0f, -1));
        pgfVar.setOnScrollListener(new pma(this, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.F3;
        pgf pgfVar = this.a;
        if (i == i3) {
            pgfVar.j3.O(true);
            if (pgfVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < pgfVar.getChildCount(); i4++) {
                    if (!(pgfVar.getChildAt(i4) instanceof zm4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == ws7.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                pgfVar.j3.O(true);
            }
        } else if (i == ws7.i4 && this.n != null && !TextUtils.equals(this.r, c.F(this.c).A())) {
            pgfVar.j3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            ws7.f(i2).b(this, ws7.J3);
        } else {
            ws7.f(i2).b(this, ws7.F3);
            if (this.e) {
                ws7.f(i2).b(this, ws7.i4);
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
            ws7.f(i2).n(this, ws7.J3);
            return;
        }
        ws7.f(i2).n(this, ws7.F3);
        if (this.e) {
            ws7.f(i2).n(this, ws7.i4);
        }
    }
}
