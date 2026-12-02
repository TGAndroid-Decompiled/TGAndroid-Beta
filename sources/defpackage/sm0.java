package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class sm0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public sm0(Object obj, Object obj2, byte b) {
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
                qm0 qm0Var = (qm0) obj;
                if (qm0Var != null) {
                    qm0Var.d.add((um0) obj2);
                    return;
                }
                return;
            case 1:
                nqb nqbVar = (nqb) obj2;
                nqbVar.k = om.update(nqbVar.l, (View) obj, nqbVar.k, nqbVar.b);
                return;
            default:
                dvc dvcVar = (dvc) obj2;
                cvc cvcVar = dvcVar.m;
                if (cvcVar != null) {
                    cvcVar.setPaused(!dvcVar.n);
                }
                dvcVar.a.isAttachedToWindow();
                int i = dvcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        es7.f(i).n(dvcVar.x0, 68);
                    }
                    dvcVar.v0 = -1;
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
                um0 um0Var = (um0) obj2;
                qm0 qm0Var = (qm0) obj;
                if (qm0Var != null) {
                    ArrayList arrayList = qm0Var.d;
                    arrayList.remove(um0Var);
                    if (qm0Var.e.isEmpty() && arrayList.isEmpty()) {
                        qm0Var.n.a();
                    }
                }
                um0Var.n = null;
                Paint paint = um0Var.h;
                um0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                om.release((View) obj, ((nqb) obj2).k);
                return;
            default:
                dvc dvcVar = (dvc) obj2;
                em1 em1Var = dvcVar.a;
                dvcVar.f();
                dvcVar.M = false;
                dvcVar.N = 0L;
                dvcVar.k();
                nva nvaVar = dvcVar.Z;
                if (nvaVar != null) {
                    nvaVar.d();
                    dvcVar.Z = null;
                }
                dvcVar.a0 = 1.0f;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                }
                dvcVar.l();
                nxc nxcVar = dvcVar.k;
                WeakHashMap weakHashMap = nxcVar.e;
                weakHashMap.remove((em1) obj);
                if (weakHashMap.isEmpty()) {
                    nxcVar.a();
                }
                em1Var.isAttachedToWindow();
                int i = dvcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        es7.f(i).n(dvcVar.x0, 68);
                    }
                    dvcVar.v0 = -1;
                }
                cvc cvcVar = dvcVar.m;
                if (cvcVar != null) {
                    cvcVar.setPaused(true);
                }
                dvcVar.l.stop();
                dvcVar.H = false;
                return;
        }
    }
}
