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
                enb enbVar = (enb) obj2;
                enbVar.k = gm.update(enbVar.l, (View) obj, enbVar.k, enbVar.b);
                return;
            default:
                trc trcVar = (trc) obj2;
                src srcVar = trcVar.m;
                if (srcVar != null) {
                    srcVar.setPaused(!trcVar.n);
                }
                trcVar.a.isAttachedToWindow();
                int i = trcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ep7.f(i).n(trcVar.x0, 68);
                    }
                    trcVar.v0 = -1;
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
                gm.release((View) obj, ((enb) obj2).k);
                return;
            default:
                trc trcVar = (trc) obj2;
                fl1 fl1Var = trcVar.a;
                trcVar.f();
                trcVar.M = false;
                trcVar.N = 0L;
                trcVar.k();
                hsa hsaVar = trcVar.Z;
                if (hsaVar != null) {
                    hsaVar.d();
                    trcVar.Z = null;
                }
                trcVar.a0 = 1.0f;
                fl1Var.invalidate();
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                }
                trcVar.l();
                cuc cucVar = trcVar.k;
                WeakHashMap weakHashMap = cucVar.e;
                weakHashMap.remove((fl1) obj);
                if (weakHashMap.isEmpty()) {
                    cucVar.a();
                }
                fl1Var.isAttachedToWindow();
                int i = trcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ep7.f(i).n(trcVar.x0, 68);
                    }
                    trcVar.v0 = -1;
                }
                src srcVar = trcVar.m;
                if (srcVar != null) {
                    srcVar.setPaused(true);
                }
                trcVar.l.stop();
                trcVar.H = false;
                return;
        }
    }
}
