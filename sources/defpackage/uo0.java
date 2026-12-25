package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class uo0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public uo0(Object obj, Object obj2, byte b) {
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
                so0 so0Var = (so0) obj;
                if (so0Var != null) {
                    so0Var.d.add((wo0) obj2);
                    return;
                }
                return;
            case 1:
                t3c t3cVar = (t3c) obj2;
                t3cVar.k = co.update(t3cVar.l, (View) obj, t3cVar.k, t3cVar.b);
                return;
            default:
                cbd cbdVar = (cbd) obj2;
                bbd bbdVar = cbdVar.m;
                if (bbdVar != null) {
                    bbdVar.setPaused(!cbdVar.n);
                }
                cbdVar.a.isAttachedToWindow();
                int i = cbdVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        v28.f(i).n(cbdVar.x0, 70);
                    }
                    cbdVar.v0 = -1;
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
                wo0 wo0Var = (wo0) obj2;
                so0 so0Var = (so0) obj;
                if (so0Var != null) {
                    ArrayList arrayList = so0Var.d;
                    arrayList.remove(wo0Var);
                    if (so0Var.e.isEmpty() && arrayList.isEmpty()) {
                        so0Var.n.a();
                    }
                }
                wo0Var.n = null;
                Paint paint = wo0Var.h;
                wo0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                co.release((View) obj, ((t3c) obj2).k);
                return;
            default:
                cbd cbdVar = (cbd) obj2;
                qk2 qk2Var = cbdVar.a;
                cbdVar.o();
                cbdVar.M = false;
                cbdVar.N = 0L;
                cbdVar.s();
                h8b h8bVar = cbdVar.Z;
                if (h8bVar != null) {
                    h8bVar.d();
                    cbdVar.Z = null;
                }
                cbdVar.a0 = 1.0f;
                qk2Var.invalidate();
                if (qk2Var.getParent() instanceof View) {
                    ((View) qk2Var.getParent()).invalidate();
                }
                cbdVar.t();
                mdd mddVar = cbdVar.k;
                WeakHashMap weakHashMap = mddVar.e;
                weakHashMap.remove((qk2) obj);
                if (weakHashMap.isEmpty()) {
                    mddVar.a();
                }
                qk2Var.isAttachedToWindow();
                int i = cbdVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        v28.f(i).n(cbdVar.x0, 70);
                    }
                    cbdVar.v0 = -1;
                }
                bbd bbdVar = cbdVar.m;
                if (bbdVar != null) {
                    bbdVar.setPaused(true);
                }
                cbdVar.l.stop();
                cbdVar.H = false;
                return;
        }
    }
}
