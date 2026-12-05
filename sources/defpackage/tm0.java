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
                asb asbVar = (asb) obj2;
                asbVar.k = pm.update(asbVar.l, (View) obj, asbVar.k, asbVar.b);
                return;
            default:
                twc twcVar = (twc) obj2;
                swc swcVar = twcVar.m;
                if (swcVar != null) {
                    swcVar.setPaused(!twcVar.n);
                }
                twcVar.a.isAttachedToWindow();
                int i = twcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        rt7.f(i).n(twcVar.x0, 70);
                    }
                    twcVar.v0 = -1;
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
                pm.release((View) obj, ((asb) obj2).k);
                return;
            default:
                twc twcVar = (twc) obj2;
                em1 em1Var = twcVar.a;
                twcVar.f();
                twcVar.M = false;
                twcVar.N = 0L;
                twcVar.k();
                axa axaVar = twcVar.Z;
                if (axaVar != null) {
                    axaVar.d();
                    twcVar.Z = null;
                }
                twcVar.a0 = 1.0f;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                }
                twcVar.l();
                ezc ezcVar = twcVar.k;
                WeakHashMap weakHashMap = ezcVar.e;
                weakHashMap.remove((em1) obj);
                if (weakHashMap.isEmpty()) {
                    ezcVar.a();
                }
                em1Var.isAttachedToWindow();
                int i = twcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        rt7.f(i).n(twcVar.x0, 70);
                    }
                    twcVar.v0 = -1;
                }
                swc swcVar = twcVar.m;
                if (swcVar != null) {
                    swcVar.setPaused(true);
                }
                twcVar.l.stop();
                twcVar.H = false;
                return;
        }
    }
}
