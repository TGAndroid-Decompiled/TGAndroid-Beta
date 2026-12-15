package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class en0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public en0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                cn0 cn0Var = (cn0) obj;
                if (cn0Var != null) {
                    cn0Var.d.add((gn0) obj2);
                    return;
                }
                return;
            case 1:
                vub vubVar = (vub) obj2;
                vubVar.k = bn.update(vubVar.l, (View) obj, vubVar.k, vubVar.b);
                return;
            default:
                ozc ozcVar = (ozc) obj2;
                nzc nzcVar = ozcVar.m;
                if (nzcVar != null) {
                    nzcVar.setPaused(!ozcVar.n);
                }
                ozcVar.a.isAttachedToWindow();
                int i = ozcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        sv7.f(i).n(ozcVar.x0, 70);
                    }
                    ozcVar.v0 = -1;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gn0 gn0Var = (gn0) obj2;
                cn0 cn0Var = (cn0) obj;
                if (cn0Var != null) {
                    ArrayList arrayList = cn0Var.d;
                    arrayList.remove(gn0Var);
                    if (cn0Var.e.isEmpty() && arrayList.isEmpty()) {
                        cn0Var.n.a();
                    }
                }
                gn0Var.n = null;
                Paint paint = gn0Var.h;
                gn0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                bn.release((View) obj, ((vub) obj2).k);
                return;
            default:
                ozc ozcVar = (ozc) obj2;
                li2 li2Var = ozcVar.a;
                ozcVar.o();
                ozcVar.M = false;
                ozcVar.N = 0L;
                ozcVar.s();
                nza nzaVar = ozcVar.Z;
                if (nzaVar != null) {
                    nzaVar.d();
                    ozcVar.Z = null;
                }
                ozcVar.a0 = 1.0f;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                }
                ozcVar.t();
                y1d y1dVar = ozcVar.k;
                WeakHashMap weakHashMap = y1dVar.e;
                weakHashMap.remove((li2) obj);
                if (weakHashMap.isEmpty()) {
                    y1dVar.a();
                }
                li2Var.isAttachedToWindow();
                int i = ozcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        sv7.f(i).n(ozcVar.x0, 70);
                    }
                    ozcVar.v0 = -1;
                }
                nzc nzcVar = ozcVar.m;
                if (nzcVar != null) {
                    nzcVar.setPaused(true);
                }
                ozcVar.l.stop();
                ozcVar.H = false;
                return;
        }
    }
}
