package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class ro0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ro0(Object obj, Object obj2, byte b) {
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
                po0 po0Var = (po0) obj;
                if (po0Var != null) {
                    po0Var.d.add((to0) obj2);
                    return;
                }
                return;
            case 1:
                eod eodVar = (eod) obj2;
                eodVar.k = ao.update(eodVar.l, (View) obj, eodVar.k, eodVar.b);
                return;
            default:
                tve tveVar = (tve) obj2;
                sve sveVar = tveVar.m;
                if (sveVar != null) {
                    sveVar.setPaused(!tveVar.n);
                }
                tveVar.a.isAttachedToWindow();
                int i = tveVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        e38.f(i).n(tveVar.x0, 70);
                    }
                    tveVar.v0 = -1;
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
                to0 to0Var = (to0) obj2;
                po0 po0Var = (po0) obj;
                if (po0Var != null) {
                    ArrayList arrayList = po0Var.d;
                    arrayList.remove(to0Var);
                    if (po0Var.e.isEmpty() && arrayList.isEmpty()) {
                        po0Var.n.a();
                    }
                }
                to0Var.n = null;
                Paint paint = to0Var.h;
                to0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                ao.release((View) obj, ((eod) obj2).k);
                return;
            default:
                tve tveVar = (tve) obj2;
                jk2 jk2Var = tveVar.a;
                tveVar.o();
                tveVar.M = false;
                tveVar.N = 0L;
                tveVar.s();
                z8b z8bVar = tveVar.Z;
                if (z8bVar != null) {
                    z8bVar.d();
                    tveVar.Z = null;
                }
                tveVar.a0 = 1.0f;
                jk2Var.invalidate();
                if (jk2Var.getParent() instanceof View) {
                    ((View) jk2Var.getParent()).invalidate();
                }
                tveVar.t();
                eye eyeVar = tveVar.k;
                WeakHashMap weakHashMap = eyeVar.e;
                weakHashMap.remove((jk2) obj);
                if (weakHashMap.isEmpty()) {
                    eyeVar.a();
                }
                jk2Var.isAttachedToWindow();
                int i = tveVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        e38.f(i).n(tveVar.x0, 70);
                    }
                    tveVar.v0 = -1;
                }
                sve sveVar = tveVar.m;
                if (sveVar != null) {
                    sveVar.setPaused(true);
                }
                tveVar.l.stop();
                tveVar.H = false;
                return;
        }
    }
}
