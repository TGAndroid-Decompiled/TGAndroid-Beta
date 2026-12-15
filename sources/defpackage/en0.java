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
                xub xubVar = (xub) obj2;
                xubVar.k = bn.update(xubVar.l, (View) obj, xubVar.k, xubVar.b);
                return;
            default:
                qzc qzcVar = (qzc) obj2;
                pzc pzcVar = qzcVar.m;
                if (pzcVar != null) {
                    pzcVar.setPaused(!qzcVar.n);
                }
                qzcVar.a.isAttachedToWindow();
                int i = qzcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        uv7.f(i).n(qzcVar.x0, 70);
                    }
                    qzcVar.v0 = -1;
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
                bn.release((View) obj, ((xub) obj2).k);
                return;
            default:
                qzc qzcVar = (qzc) obj2;
                li2 li2Var = qzcVar.a;
                qzcVar.o();
                qzcVar.M = false;
                qzcVar.N = 0L;
                qzcVar.s();
                pza pzaVar = qzcVar.Z;
                if (pzaVar != null) {
                    pzaVar.d();
                    qzcVar.Z = null;
                }
                qzcVar.a0 = 1.0f;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                }
                qzcVar.t();
                a2d a2dVar = qzcVar.k;
                WeakHashMap weakHashMap = a2dVar.e;
                weakHashMap.remove((li2) obj);
                if (weakHashMap.isEmpty()) {
                    a2dVar.a();
                }
                li2Var.isAttachedToWindow();
                int i = qzcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        uv7.f(i).n(qzcVar.x0, 70);
                    }
                    qzcVar.v0 = -1;
                }
                pzc pzcVar = qzcVar.m;
                if (pzcVar != null) {
                    pzcVar.setPaused(true);
                }
                qzcVar.l.stop();
                qzcVar.H = false;
                return;
        }
    }
}
