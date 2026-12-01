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
                spb spbVar = (spb) obj2;
                spbVar.k = gm.update(spbVar.l, (View) obj, spbVar.k, spbVar.b);
                return;
            default:
                guc gucVar = (guc) obj2;
                fuc fucVar = gucVar.m;
                if (fucVar != null) {
                    fucVar.setPaused(!gucVar.n);
                }
                gucVar.a.isAttachedToWindow();
                int i = gucVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        nr7.f(i).n(gucVar.x0, 68);
                    }
                    gucVar.v0 = -1;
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
                gm.release((View) obj, ((spb) obj2).k);
                return;
            default:
                guc gucVar = (guc) obj2;
                rl1 rl1Var = gucVar.a;
                gucVar.f();
                gucVar.M = false;
                gucVar.N = 0L;
                gucVar.k();
                tua tuaVar = gucVar.Z;
                if (tuaVar != null) {
                    tuaVar.d();
                    gucVar.Z = null;
                }
                gucVar.a0 = 1.0f;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                }
                gucVar.l();
                qwc qwcVar = gucVar.k;
                WeakHashMap weakHashMap = qwcVar.e;
                weakHashMap.remove((rl1) obj);
                if (weakHashMap.isEmpty()) {
                    qwcVar.a();
                }
                rl1Var.isAttachedToWindow();
                int i = gucVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        nr7.f(i).n(gucVar.x0, 68);
                    }
                    gucVar.v0 = -1;
                }
                fuc fucVar = gucVar.m;
                if (fucVar != null) {
                    fucVar.setPaused(true);
                }
                gucVar.l.stop();
                gucVar.H = false;
                return;
        }
    }
}
