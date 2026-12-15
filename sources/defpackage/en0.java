package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class en0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public en0(Object obj, Object obj2, byte b) {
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
                cn0 cn0Var = (cn0) obj;
                if (cn0Var != null) {
                    cn0Var.d.add((gn0) obj2);
                    return;
                }
                return;
            case 1:
                tub tubVar = (tub) obj2;
                tubVar.k = bn.update(tubVar.l, (View) obj, tubVar.k, tubVar.b);
                return;
            default:
                mzc mzcVar = (mzc) obj2;
                lzc lzcVar = mzcVar.m;
                if (lzcVar != null) {
                    lzcVar.setPaused(!mzcVar.n);
                }
                mzcVar.a.isAttachedToWindow();
                int i = mzcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        rv7.f(i).n(mzcVar.x0, 70);
                    }
                    mzcVar.v0 = -1;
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
                gn0 gn0Var = (gn0) obj2;
                cn0 cn0Var = (cn0) obj;
                if (cn0Var != null) {
                    ArrayList arrayList = cn0Var.d;
                    arrayList.remove(gn0Var);
                    if (cn0Var.e.isEmpty() && arrayList.isEmpty()) {
                        cn0Var.n.a();
                    }
                }
                gn0Var.n = null;
                Paint paint = gn0Var.h;
                gn0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                bn.release((View) obj, ((tub) obj2).k);
                return;
            default:
                mzc mzcVar = (mzc) obj2;
                li2 li2Var = mzcVar.a;
                mzcVar.o();
                mzcVar.M = false;
                mzcVar.N = 0L;
                mzcVar.s();
                mza mzaVar = mzcVar.Z;
                if (mzaVar != null) {
                    mzaVar.d();
                    mzcVar.Z = null;
                }
                mzcVar.a0 = 1.0f;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                }
                mzcVar.t();
                w1d w1dVar = mzcVar.k;
                WeakHashMap weakHashMap = w1dVar.e;
                weakHashMap.remove((li2) obj);
                if (weakHashMap.isEmpty()) {
                    w1dVar.a();
                }
                li2Var.isAttachedToWindow();
                int i = mzcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        rv7.f(i).n(mzcVar.x0, 70);
                    }
                    mzcVar.v0 = -1;
                }
                lzc lzcVar = mzcVar.m;
                if (lzcVar != null) {
                    lzcVar.setPaused(true);
                }
                mzcVar.l.stop();
                mzcVar.H = false;
                return;
        }
    }
}
