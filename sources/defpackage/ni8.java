package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class ni8 extends yg0 implements gx3 {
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
    public dv7 V;
    public int W;
    public ebc a0;
    public int b0;

    @Override
    public final void G(boolean z) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(100.0f), cn.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        ni8 ni8Var;
        this.M = tL_wallPaper;
        if (tL_wallPaper != null) {
            ni8Var = this;
            ni8Var.h(1, 0L, xz5.c(ok4.y(tL_wallPaper.document.thumbs, cn.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            ni8Var = this;
            ni8Var.setImageDrawable(null);
        }
        ni8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof e27) {
                e27 e27Var = (e27) obj;
                TLRPC.Photo photo = e27Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = ok4.y(photo.sizes, this.b0, true, null, false);
                    ok4.I(i);
                    M = ok4.M(y, null, true, true);
                    str = ok4.t(null, y);
                } else {
                    M = wz5.w(e27Var.C);
                    str = M.getName();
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
            String t = ok4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            ok4.I(i);
            M = ok4.M(tL_wallPaper.document, null, true, true);
            str = t;
        }
        if (M.exists()) {
            ix3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        ix3.q(i).a(str, null, this);
        ok4.I(i).V(str);
        Float s = wz5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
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
