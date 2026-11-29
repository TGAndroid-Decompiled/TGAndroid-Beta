package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class vm0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public vm0(Object obj, Object obj2, byte b) {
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
                tm0 tm0Var = (tm0) obj;
                if (tm0Var != null) {
                    tm0Var.d.add((xm0) obj2);
                    return;
                }
                return;
            case 1:
                qnb qnbVar = (qnb) obj2;
                qnbVar.k = hn.update(qnbVar.l, (View) obj, qnbVar.k, qnbVar.b);
                return;
            default:
                dsc dscVar = (dsc) obj2;
                csc cscVar = dscVar.m;
                if (cscVar != null) {
                    cscVar.setPaused(!dscVar.n);
                }
                dscVar.a.isAttachedToWindow();
                int i = dscVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        op7.f(i).n(dscVar.x0, 68);
                    }
                    dscVar.v0 = -1;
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
                xm0 xm0Var = (xm0) obj2;
                tm0 tm0Var = (tm0) obj;
                if (tm0Var != null) {
                    ArrayList arrayList = tm0Var.d;
                    arrayList.remove(xm0Var);
                    if (tm0Var.e.isEmpty() && arrayList.isEmpty()) {
                        tm0Var.n.a();
                    }
                }
                xm0Var.n = null;
                Paint paint = xm0Var.h;
                xm0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                hn.release((View) obj, ((qnb) obj2).k);
                return;
            default:
                dsc dscVar = (dsc) obj2;
                dm1 dm1Var = dscVar.a;
                dscVar.f();
                dscVar.M = false;
                dscVar.N = 0L;
                dscVar.k();
                qsa qsaVar = dscVar.Z;
                if (qsaVar != null) {
                    qsaVar.d();
                    dscVar.Z = null;
                }
                dscVar.a0 = 1.0f;
                dm1Var.invalidate();
                if (dm1Var.getParent() instanceof View) {
                    ((View) dm1Var.getParent()).invalidate();
                }
                dscVar.l();
                muc mucVar = dscVar.k;
                WeakHashMap weakHashMap = mucVar.e;
                weakHashMap.remove((dm1) obj);
                if (weakHashMap.isEmpty()) {
                    mucVar.a();
                }
                dm1Var.isAttachedToWindow();
                int i = dscVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        op7.f(i).n(dscVar.x0, 68);
                    }
                    dscVar.v0 = -1;
                }
                csc cscVar = dscVar.m;
                if (cscVar != null) {
                    cscVar.setPaused(true);
                }
                dscVar.l.stop();
                dscVar.H = false;
                return;
        }
    }
}
