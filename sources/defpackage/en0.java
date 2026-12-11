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
                ysb ysbVar = (ysb) obj2;
                ysbVar.k = an.update(ysbVar.l, (View) obj, ysbVar.k, ysbVar.b);
                return;
            default:
                kxc kxcVar = (kxc) obj2;
                jxc jxcVar = kxcVar.m;
                if (jxcVar != null) {
                    jxcVar.setPaused(!kxcVar.n);
                }
                kxcVar.a.isAttachedToWindow();
                int i = kxcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ru7.f(i).n(kxcVar.x0, 70);
                    }
                    kxcVar.v0 = -1;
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
                an.release((View) obj, ((ysb) obj2).k);
                return;
            default:
                kxc kxcVar = (kxc) obj2;
                mm1 mm1Var = kxcVar.a;
                kxcVar.f();
                kxcVar.M = false;
                kxcVar.N = 0L;
                kxcVar.k();
                zxa zxaVar = kxcVar.Z;
                if (zxaVar != null) {
                    zxaVar.d();
                    kxcVar.Z = null;
                }
                kxcVar.a0 = 1.0f;
                mm1Var.invalidate();
                if (mm1Var.getParent() instanceof View) {
                    ((View) mm1Var.getParent()).invalidate();
                }
                kxcVar.l();
                vzc vzcVar = kxcVar.k;
                WeakHashMap weakHashMap = vzcVar.e;
                weakHashMap.remove((mm1) obj);
                if (weakHashMap.isEmpty()) {
                    vzcVar.a();
                }
                mm1Var.isAttachedToWindow();
                int i = kxcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ru7.f(i).n(kxcVar.x0, 70);
                    }
                    kxcVar.v0 = -1;
                }
                jxc jxcVar = kxcVar.m;
                if (jxcVar != null) {
                    jxcVar.setPaused(true);
                }
                kxcVar.l.stop();
                kxcVar.H = false;
                return;
        }
    }
}
