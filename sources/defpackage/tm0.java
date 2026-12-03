package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class tm0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public tm0(Object obj, Object obj2, byte b) {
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
                rm0 rm0Var = (rm0) obj;
                if (rm0Var != null) {
                    rm0Var.d.add((vm0) obj2);
                    return;
                }
                return;
            case 1:
                nqb nqbVar = (nqb) obj2;
                nqbVar.k = pm.update(nqbVar.l, (View) obj, nqbVar.k, nqbVar.b);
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
                vm0 vm0Var = (vm0) obj2;
                rm0 rm0Var = (rm0) obj;
                if (rm0Var != null) {
                    ArrayList arrayList = rm0Var.d;
                    arrayList.remove(vm0Var);
                    if (rm0Var.e.isEmpty() && arrayList.isEmpty()) {
                        rm0Var.n.a();
                    }
                }
                vm0Var.n = null;
                Paint paint = vm0Var.h;
                vm0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                pm.release((View) obj, ((nqb) obj2).k);
                return;
            default:
                dvc dvcVar = (dvc) obj2;
                fm1 fm1Var = dvcVar.a;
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
                fm1Var.invalidate();
                if (fm1Var.getParent() instanceof View) {
                    ((View) fm1Var.getParent()).invalidate();
                }
                dvcVar.l();
                nxc nxcVar = dvcVar.k;
                WeakHashMap weakHashMap = nxcVar.e;
                weakHashMap.remove((fm1) obj);
                if (weakHashMap.isEmpty()) {
                    nxcVar.a();
                }
                fm1Var.isAttachedToWindow();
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
