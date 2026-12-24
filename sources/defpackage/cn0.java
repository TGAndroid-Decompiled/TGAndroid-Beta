package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class cn0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cn0(Object obj, Object obj2, byte b) {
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
                an0 an0Var = (an0) obj;
                if (an0Var != null) {
                    an0Var.d.add((en0) obj2);
                    return;
                }
                return;
            case 1:
                dxb dxbVar = (dxb) obj2;
                dxbVar.k = bn.update(dxbVar.l, (View) obj, dxbVar.k, dxbVar.b);
                return;
            default:
                x2d x2dVar = (x2d) obj2;
                w2d w2dVar = x2dVar.m;
                if (w2dVar != null) {
                    w2dVar.setPaused(!x2dVar.n);
                }
                x2dVar.a.isAttachedToWindow();
                int i = x2dVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        xw7.f(i).n(x2dVar.x0, 70);
                    }
                    x2dVar.v0 = -1;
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
                en0 en0Var = (en0) obj2;
                an0 an0Var = (an0) obj;
                if (an0Var != null) {
                    ArrayList arrayList = an0Var.d;
                    arrayList.remove(en0Var);
                    if (an0Var.e.isEmpty() && arrayList.isEmpty()) {
                        an0Var.n.a();
                    }
                }
                en0Var.n = null;
                Paint paint = en0Var.h;
                en0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                bn.release((View) obj, ((dxb) obj2).k);
                return;
            default:
                x2d x2dVar = (x2d) obj2;
                li2 li2Var = x2dVar.a;
                x2dVar.o();
                x2dVar.M = false;
                x2dVar.N = 0L;
                x2dVar.s();
                l1b l1bVar = x2dVar.Z;
                if (l1bVar != null) {
                    l1bVar.d();
                    x2dVar.Z = null;
                }
                x2dVar.a0 = 1.0f;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                }
                x2dVar.t();
                h5d h5dVar = x2dVar.k;
                WeakHashMap weakHashMap = h5dVar.e;
                weakHashMap.remove((li2) obj);
                if (weakHashMap.isEmpty()) {
                    h5dVar.a();
                }
                li2Var.isAttachedToWindow();
                int i = x2dVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        xw7.f(i).n(x2dVar.x0, 70);
                    }
                    x2dVar.v0 = -1;
                }
                w2d w2dVar = x2dVar.m;
                if (w2dVar != null) {
                    w2dVar.setPaused(true);
                }
                x2dVar.l.stop();
                x2dVar.H = false;
                return;
        }
    }
}
