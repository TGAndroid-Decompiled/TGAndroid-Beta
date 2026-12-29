package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class cc8 extends cg0 implements zt3 {
    public RectF K;
    public RadialProgress2 L;
    public q4d M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public bp7 V;
    public int W;
    public h39 a0;
    public int b0;

    @Override
    public final void H(boolean z) {
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if ((q4dVar2 == null && q4dVar == null) || (q4dVar != null && q4dVar2 != null && q4dVar2.id == q4dVar.id)) {
            if (z) {
                this.L.setIcon(4, false, true);
            } else {
                v(q4dVar2, true, z);
            }
        }
    }

    @Override
    public final void T(String str) {
        this.L.n(true, 1.0f);
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if ((q4dVar2 == null && q4dVar == null) || (q4dVar != null && q4dVar2 != null && q4dVar2.id == q4dVar.id)) {
            v(q4dVar2, false, true);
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
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if (((q4dVar2 == null && q4dVar == null) || (q4dVar != null && q4dVar2 != null && q4dVar2.id == q4dVar.id)) && radialProgress2.i.q != 10) {
            v(q4dVar2, false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(100.0f), nm.M(100.0f));
    }

    public void setPattern(q4d q4dVar) {
        cc8 cc8Var;
        this.M = q4dVar;
        if (q4dVar != null) {
            cc8Var = this;
            cc8Var.h(1, 0L, au5.c(pg4.y(q4dVar.document.thumbs, nm.M(100.0f), false, null, false), q4dVar.document), null, q4dVar, "100_100", null, "png");
        } else {
            cc8Var = this;
            cc8Var.setImageDrawable(null);
        }
        cc8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (!(obj instanceof q4d)) {
            if (obj instanceof fw6) {
                fw6 fw6Var = (fw6) obj;
                TLRPC.Photo photo = fw6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = pg4.y(photo.sizes, this.b0, true, null, false);
                    pg4.I(i);
                    M = pg4.M(y, null, true, true);
                    str = pg4.t(null, y);
                } else {
                    M = zt5.w(fw6Var.C);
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
            q4d q4dVar = (q4d) obj;
            String t = pg4.t(null, q4dVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            pg4.I(i);
            M = pg4.M(q4dVar.document, null, true, true);
            str = t;
        }
        if (M.exists()) {
            bu3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        bu3.q(i).a(str, null, this);
        pg4.I(i).V(str);
        Float s = zt5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if ((q4dVar2 == null && q4dVar == null) || (q4dVar != null && q4dVar2 != null && q4dVar2.id == q4dVar.id)) {
            v(q4dVar, false, z);
        } else {
            this.L.setIcon(4, false, z);
        }
        super.invalidate();
    }

    @Override
    public final void n(long j, long j2) {
    }
}
