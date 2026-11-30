package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class vl0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public vl0(Object obj, Object obj2, byte b) {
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
                tl0 tl0Var = (tl0) obj;
                if (tl0Var != null) {
                    tl0Var.d.add((xl0) obj2);
                    return;
                }
                return;
            case 1:
                mob mobVar = (mob) obj2;
                mobVar.k = hm.update(mobVar.l, (View) obj, mobVar.k, mobVar.b);
                return;
            default:
                dtc dtcVar = (dtc) obj2;
                ctc ctcVar = dtcVar.m;
                if (ctcVar != null) {
                    ctcVar.setPaused(!dtcVar.n);
                }
                dtcVar.a.isAttachedToWindow();
                int i = dtcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        lq7.f(i).n(dtcVar.x0, 68);
                    }
                    dtcVar.v0 = -1;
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
                xl0 xl0Var = (xl0) obj2;
                tl0 tl0Var = (tl0) obj;
                if (tl0Var != null) {
                    ArrayList arrayList = tl0Var.d;
                    arrayList.remove(xl0Var);
                    if (tl0Var.e.isEmpty() && arrayList.isEmpty()) {
                        tl0Var.n.a();
                    }
                }
                xl0Var.n = null;
                Paint paint = xl0Var.h;
                xl0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                hm.release((View) obj, ((mob) obj2).k);
                return;
            default:
                dtc dtcVar = (dtc) obj2;
                fl1 fl1Var = dtcVar.a;
                dtcVar.f();
                dtcVar.M = false;
                dtcVar.N = 0L;
                dtcVar.k();
                pta ptaVar = dtcVar.Z;
                if (ptaVar != null) {
                    ptaVar.d();
                    dtcVar.Z = null;
                }
                dtcVar.a0 = 1.0f;
                fl1Var.invalidate();
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                }
                dtcVar.l();
                nvc nvcVar = dtcVar.k;
                WeakHashMap weakHashMap = nvcVar.e;
                weakHashMap.remove((fl1) obj);
                if (weakHashMap.isEmpty()) {
                    nvcVar.a();
                }
                fl1Var.isAttachedToWindow();
                int i = dtcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        lq7.f(i).n(dtcVar.x0, 68);
                    }
                    dtcVar.v0 = -1;
                }
                ctc ctcVar = dtcVar.m;
                if (ctcVar != null) {
                    ctcVar.setPaused(true);
                }
                dtcVar.l.stop();
                dtcVar.H = false;
                return;
        }
    }
}
