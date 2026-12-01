package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class gm0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public gm0(Object obj, Object obj2, byte b) {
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
                em0 em0Var = (em0) obj;
                if (em0Var != null) {
                    em0Var.d.add((im0) obj2);
                    return;
                }
                return;
            case 1:
                ppb ppbVar = (ppb) obj2;
                ppbVar.k = gm.update(ppbVar.l, (View) obj, ppbVar.k, ppbVar.b);
                return;
            default:
                duc ducVar = (duc) obj2;
                cuc cucVar = ducVar.m;
                if (cucVar != null) {
                    cucVar.setPaused(!ducVar.n);
                }
                ducVar.a.isAttachedToWindow();
                int i = ducVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        kr7.f(i).n(ducVar.x0, 68);
                    }
                    ducVar.v0 = -1;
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
                im0 im0Var = (im0) obj2;
                em0 em0Var = (em0) obj;
                if (em0Var != null) {
                    ArrayList arrayList = em0Var.d;
                    arrayList.remove(im0Var);
                    if (em0Var.e.isEmpty() && arrayList.isEmpty()) {
                        em0Var.n.a();
                    }
                }
                im0Var.n = null;
                Paint paint = im0Var.h;
                im0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                gm.release((View) obj, ((ppb) obj2).k);
                return;
            default:
                duc ducVar = (duc) obj2;
                rl1 rl1Var = ducVar.a;
                ducVar.f();
                ducVar.M = false;
                ducVar.N = 0L;
                ducVar.k();
                qua quaVar = ducVar.Z;
                if (quaVar != null) {
                    quaVar.d();
                    ducVar.Z = null;
                }
                ducVar.a0 = 1.0f;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                }
                ducVar.l();
                nwc nwcVar = ducVar.k;
                WeakHashMap weakHashMap = nwcVar.e;
                weakHashMap.remove((rl1) obj);
                if (weakHashMap.isEmpty()) {
                    nwcVar.a();
                }
                rl1Var.isAttachedToWindow();
                int i = ducVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        kr7.f(i).n(ducVar.x0, 68);
                    }
                    ducVar.v0 = -1;
                }
                cuc cucVar = ducVar.m;
                if (cucVar != null) {
                    cucVar.setPaused(true);
                }
                ducVar.l.stop();
                ducVar.H = false;
                return;
        }
    }
}
