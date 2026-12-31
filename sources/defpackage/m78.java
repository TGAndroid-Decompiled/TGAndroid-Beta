package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class m78 extends wf0 implements js3 {
    public RectF K;
    public RadialProgress2 L;
    public mbd M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public vk7 V;
    public int W;
    public je8 a0;
    public int b0;

    @Override
    public final void G(boolean z) {
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if ((mbdVar2 == null && mbdVar == null) || (mbdVar != null && mbdVar2 != null && mbdVar2.id == mbdVar.id)) {
            if (z) {
                this.L.setIcon(4, false, true);
            } else {
                v(mbdVar2, true, z);
            }
        }
    }

    @Override
    public final void S(String str) {
        this.L.n(true, 1.0f);
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if ((mbdVar2 == null && mbdVar == null) || (mbdVar != null && mbdVar2 != null && mbdVar2.id == mbdVar.id)) {
            v(mbdVar2, false, true);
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
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if (((mbdVar2 == null && mbdVar == null) || (mbdVar != null && mbdVar2 != null && mbdVar2.id == mbdVar.id)) && radialProgress2.i.q != 10) {
            v(mbdVar2, false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m78.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(100.0f), pm.M(100.0f));
    }

    public void setPattern(mbd mbdVar) {
        m78 m78Var;
        this.M = mbdVar;
        if (mbdVar != null) {
            m78Var = this;
            m78Var.h(1, 0L, tq5.d(le4.y(mbdVar.document.thumbs, pm.M(100.0f), false, null, false), mbdVar.document), null, mbdVar, "100_100", null, "png");
        } else {
            m78Var = this;
            m78Var.setImageDrawable(null);
        }
        m78Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (!(obj instanceof mbd)) {
            if (obj instanceof hs6) {
                hs6 hs6Var = (hs6) obj;
                TLRPC.Photo photo = hs6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = le4.y(photo.sizes, this.b0, true, null, false);
                    le4.I(i);
                    M = le4.M(y, null, true, true);
                    str = le4.t(null, y);
                } else {
                    M = sq5.w(hs6Var.C);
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
            mbd mbdVar = (mbd) obj;
            String t = le4.t(null, mbdVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            le4.I(i);
            M = le4.M(mbdVar.document, null, true, true);
            str = t;
        }
        if (M.exists()) {
            ls3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        ls3.q(i).a(str, null, this);
        le4.I(i).V(str);
        Float s = sq5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if ((mbdVar2 == null && mbdVar == null) || (mbdVar != null && mbdVar2 != null && mbdVar2.id == mbdVar.id)) {
            v(mbdVar, false, z);
        } else {
            this.L.setIcon(4, false, z);
        }
        super.invalidate();
    }

    @Override
    public final void m(long j, long j2) {
    }
}
