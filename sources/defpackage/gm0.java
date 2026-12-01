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
                upb upbVar = (upb) obj2;
                upbVar.k = gm.update(upbVar.l, (View) obj, upbVar.k, upbVar.b);
                return;
            default:
                iuc iucVar = (iuc) obj2;
                huc hucVar = iucVar.m;
                if (hucVar != null) {
                    hucVar.setPaused(!iucVar.n);
                }
                iucVar.a.isAttachedToWindow();
                int i = iucVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        or7.f(i).n(iucVar.x0, 68);
                    }
                    iucVar.v0 = -1;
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
                gm.release((View) obj, ((upb) obj2).k);
                return;
            default:
                iuc iucVar = (iuc) obj2;
                rl1 rl1Var = iucVar.a;
                iucVar.f();
                iucVar.M = false;
                iucVar.N = 0L;
                iucVar.k();
                uua uuaVar = iucVar.Z;
                if (uuaVar != null) {
                    uuaVar.d();
                    iucVar.Z = null;
                }
                iucVar.a0 = 1.0f;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                }
                iucVar.l();
                rwc rwcVar = iucVar.k;
                WeakHashMap weakHashMap = rwcVar.e;
                weakHashMap.remove((rl1) obj);
                if (weakHashMap.isEmpty()) {
                    rwcVar.a();
                }
                rl1Var.isAttachedToWindow();
                int i = iucVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        or7.f(i).n(iucVar.x0, 68);
                    }
                    iucVar.v0 = -1;
                }
                huc hucVar = iucVar.m;
                if (hucVar != null) {
                    hucVar.setPaused(true);
                }
                iucVar.l.stop();
                iucVar.H = false;
                return;
        }
    }
}
