package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class ka8 extends cg0 implements yt3 {
    public RectF K;
    public RadialProgress2 L;
    public w1d M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public wn7 V;
    public int W;
    public q19 a0;
    public int b0;

    @Override
    public final void H(boolean z) {
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if ((w1dVar2 == null && w1dVar == null) || (w1dVar != null && w1dVar2 != null && w1dVar2.id == w1dVar.id)) {
            if (z) {
                this.L.setIcon(4, false, true);
            } else {
                v(w1dVar2, true, z);
            }
        }
    }

    @Override
    public final void T(String str) {
        this.L.n(true, 1.0f);
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if ((w1dVar2 == null && w1dVar == null) || (w1dVar != null && w1dVar2 != null && w1dVar2.id == w1dVar.id)) {
            v(w1dVar2, false, true);
        }
    }

    @Override
    public int getObserverTag() {
        return this.W;
    }

    @Override
    public final void j(long j, long j2) {
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if (((w1dVar2 == null && w1dVar == null) || (w1dVar != null && w1dVar2 != null && w1dVar2.id == w1dVar.id)) && radialProgress2.i.q != 10) {
            v(w1dVar2, false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(100.0f), nm.M(100.0f));
    }

    public void setPattern(w1d w1dVar) {
        ka8 ka8Var;
        this.M = w1dVar;
        if (w1dVar != null) {
            ka8Var = this;
            ka8Var.h(1, 0L, yt5.c(og4.y(w1dVar.document.thumbs, nm.M(100.0f), false, null, false), w1dVar.document), null, w1dVar, "100_100", null, "png");
        } else {
            ka8Var = this;
            ka8Var.setImageDrawable(null);
        }
        ka8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (!(obj instanceof w1d)) {
            if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                TLRPC.Photo photo = yu6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = og4.y(photo.sizes, this.b0, true, null, false);
                    og4.I(i);
                    M = og4.M(y, null, true, true);
                    str = og4.t(null, y);
                } else {
                    M = xt5.w(yu6Var.C);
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
            w1d w1dVar = (w1d) obj;
            String t = og4.t(null, w1dVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            og4.I(i);
            M = og4.M(w1dVar.document, null, true, true);
            str = t;
        }
        if (M.exists()) {
            au3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        au3.q(i).a(str, null, this);
        og4.I(i).V(str);
        Float s = xt5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if ((w1dVar2 == null && w1dVar == null) || (w1dVar != null && w1dVar2 != null && w1dVar2.id == w1dVar.id)) {
            v(w1dVar, false, z);
        } else {
            this.L.setIcon(4, false, z);
        }
        super.invalidate();
    }

    @Override
    public final void n(long j, long j2) {
    }
}
