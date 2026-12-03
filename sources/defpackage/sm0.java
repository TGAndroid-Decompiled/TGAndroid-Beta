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
                mqb mqbVar = (mqb) obj2;
                mqbVar.k = om.update(mqbVar.l, (View) obj, mqbVar.k, mqbVar.b);
                return;
            default:
                cvc cvcVar = (cvc) obj2;
                bvc bvcVar = cvcVar.m;
                if (bvcVar != null) {
                    bvcVar.setPaused(!cvcVar.n);
                }
                cvcVar.a.isAttachedToWindow();
                int i = cvcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ds7.f(i).n(cvcVar.x0, 68);
                    }
                    cvcVar.v0 = -1;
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
                om.release((View) obj, ((mqb) obj2).k);
                return;
            default:
                cvc cvcVar = (cvc) obj2;
                em1 em1Var = cvcVar.a;
                cvcVar.f();
                cvcVar.M = false;
                cvcVar.N = 0L;
                cvcVar.k();
                mva mvaVar = cvcVar.Z;
                if (mvaVar != null) {
                    mvaVar.d();
                    cvcVar.Z = null;
                }
                cvcVar.a0 = 1.0f;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                }
                cvcVar.l();
                mxc mxcVar = cvcVar.k;
                WeakHashMap weakHashMap = mxcVar.e;
                weakHashMap.remove((em1) obj);
                if (weakHashMap.isEmpty()) {
                    mxcVar.a();
                }
                em1Var.isAttachedToWindow();
                int i = cvcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ds7.f(i).n(cvcVar.x0, 68);
                    }
                    cvcVar.v0 = -1;
                }
                bvc bvcVar = cvcVar.m;
                if (bvcVar != null) {
                    bvcVar.setPaused(true);
                }
                cvcVar.l.stop();
                cvcVar.H = false;
                return;
        }
    }
}
