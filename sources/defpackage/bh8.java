package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class bh8 extends xf0 implements zv3 {
    public RectF K;
    public RadialProgress2 L;
    public TLRPC.TL_wallPaper M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public rt7 V;
    public int W;
    public c9c a0;
    public int b0;

    @Override
    public final void F(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if ((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) {
            if (z) {
                this.L.setIcon(4, false, true);
            } else {
                v(tL_wallPaper2, true, z);
            }
        }
    }

    @Override
    public final void S(String str) {
        this.L.n(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if ((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) {
            v(tL_wallPaper2, false, true);
        }
    }

    @Override
    public int getObserverTag() {
        return this.W;
    }

    @Override
    public final void i(long j, long j2) {
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if (((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) && radialProgress2.i.q != 10) {
            v(tL_wallPaper2, false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(100.0f), cm.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        bh8 bh8Var;
        this.M = tL_wallPaper;
        if (tL_wallPaper != null) {
            bh8Var = this;
            bh8Var.h(1, 0L, qy5.c(kj4.x(tL_wallPaper.document.thumbs, cm.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            bh8Var = this;
            bh8Var.setImageDrawable(null);
        }
        bh8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof t07) {
                t07 t07Var = (t07) obj;
                TLRPC.Photo photo = t07Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize x = kj4.x(photo.sizes, this.b0, true, null, false);
                    kj4.H(i);
                    L = kj4.L(x, null, true, true);
                    str = kj4.s(null, x);
                } else {
                    L = py5.w(t07Var.C);
                    str = L.getName();
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
        } else {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = kj4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            kj4.H(i);
            L = kj4.L(tL_wallPaper.document, null, true, true);
            str = s;
        }
        if (L.exists()) {
            bw3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        bw3.q(i).a(str, null, this);
        kj4.H(i).U(str);
        Float s2 = py5.z().s(str);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if ((tL_wallPaper2 == null && tL_wallPaper == null) || (tL_wallPaper != null && tL_wallPaper2 != null && tL_wallPaper2.id == tL_wallPaper.id)) {
            v(tL_wallPaper, false, z);
        } else {
            this.L.setIcon(4, false, z);
        }
        super.invalidate();
    }

    @Override
    public final void n(long j, long j2) {
    }
}
