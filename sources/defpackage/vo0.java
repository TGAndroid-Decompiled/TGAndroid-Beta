package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class vo0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public vo0(Object obj, Object obj2, byte b) {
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
                to0 to0Var = (to0) obj;
                if (to0Var != null) {
                    to0Var.d.add((xo0) obj2);
                    return;
                }
                return;
            case 1:
                z4c z4cVar = (z4c) obj2;
                z4cVar.k = co.update(z4cVar.l, (View) obj, z4cVar.k, z4cVar.b);
                return;
            default:
                mcd mcdVar = (mcd) obj2;
                lcd lcdVar = mcdVar.m;
                if (lcdVar != null) {
                    lcdVar.setPaused(!mcdVar.n);
                }
                mcdVar.a.isAttachedToWindow();
                int i = mcdVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        j38.f(i).n(mcdVar.x0, 70);
                    }
                    mcdVar.v0 = -1;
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
                xo0 xo0Var = (xo0) obj2;
                to0 to0Var = (to0) obj;
                if (to0Var != null) {
                    ArrayList arrayList = to0Var.d;
                    arrayList.remove(xo0Var);
                    if (to0Var.e.isEmpty() && arrayList.isEmpty()) {
                        to0Var.n.a();
                    }
                }
                xo0Var.n = null;
                Paint paint = xo0Var.h;
                xo0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                co.release((View) obj, ((z4c) obj2).k);
                return;
            default:
                mcd mcdVar = (mcd) obj2;
                sk2 sk2Var = mcdVar.a;
                mcdVar.o();
                mcdVar.M = false;
                mcdVar.N = 0L;
                mcdVar.s();
                g9b g9bVar = mcdVar.Z;
                if (g9bVar != null) {
                    g9bVar.d();
                    mcdVar.Z = null;
                }
                mcdVar.a0 = 1.0f;
                sk2Var.invalidate();
                if (sk2Var.getParent() instanceof View) {
                    ((View) sk2Var.getParent()).invalidate();
                }
                mcdVar.t();
                xed xedVar = mcdVar.k;
                WeakHashMap weakHashMap = xedVar.e;
                weakHashMap.remove((sk2) obj);
                if (weakHashMap.isEmpty()) {
                    xedVar.a();
                }
                sk2Var.isAttachedToWindow();
                int i = mcdVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        j38.f(i).n(mcdVar.x0, 70);
                    }
                    mcdVar.v0 = -1;
                }
                lcd lcdVar = mcdVar.m;
                if (lcdVar != null) {
                    lcdVar.setPaused(true);
                }
                mcdVar.l.stop();
                mcdVar.H = false;
                return;
        }
    }
}
