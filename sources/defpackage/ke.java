package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class ke implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public ke() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((q00) this.b).c(null);
                return;
            case 1:
                ((na9) this.b).b(view);
                return;
            case 2:
                ((af0) this.b).b.H();
                return;
            case 3:
                so0 so0Var = (so0) this.b;
                ArrayList arrayList = so0Var.c;
                arrayList.clear();
                for (View view2 = so0Var.b; view2 != null; view2 = (View) view2.getParent()) {
                    arrayList.add(0, view2);
                    if (!(view2.getParent() instanceof View)) {
                        return;
                    }
                }
                return;
            case 4:
            case 5:
                return;
            case 6:
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                y42 y42Var = (y42) this.b;
                viewTreeObserver.addOnPreDrawListener(y42Var.d4);
                y42Var.S0(true);
                return;
            case 7:
                ((iu2) this.b).a();
                return;
            case 8:
                v28.e().b((j03) this.b, 269);
                return;
            case 9:
                ((dn7) this.b).run();
                return;
            case 10:
                ((r85) this.b).l.a();
                return;
            case 11:
                ((a06) this.b).b.H();
                return;
            case 12:
                ((sa8) this.b).f.H();
                return;
            case 13:
                pn pnVar = ((wj8) this.b).i;
                if (pnVar != null) {
                    pnVar.a();
                    return;
                }
                return;
            case 14:
                sr9 sr9Var = (sr9) this.b;
                pn pnVar2 = sr9Var.t;
                if (pnVar2 != null) {
                    pnVar2.a();
                }
                pn pnVar3 = sr9Var.u;
                if (pnVar3 != null) {
                    pnVar3.a();
                    return;
                }
                return;
            case 15:
                jt9 jt9Var = (jt9) this.b;
                ht9 ht9Var = jt9Var.g0;
                if (ht9Var != null) {
                    ht9Var.b(jt9Var.c);
                    return;
                }
                return;
            case 16:
                mt9 mt9Var = (mt9) this.b;
                kt9 kt9Var = mt9Var.g0;
                if (kt9Var != null) {
                    kt9Var.b(mt9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                mta mtaVar = (mta) this.b;
                mtaVar.h.a();
                mtaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((zcb) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    xcb xcbVar = (xcb) obj;
                    if (xcbVar.c) {
                        xcbVar.d.H();
                    }
                }
                return;
            default:
                xg8 xg8Var = (xg8) this.b;
                r4d r4dVar = (r4d) xg8Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) xg8Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) xg8Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) xg8Var.d).removeOnPreDrawListener(r4dVar);
                        }
                        xg8Var.d = null;
                    }
                    xg8Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(r4dVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((q00) this.b).b(null);
                return;
            case 1:
                ((na9) this.b).o(view);
                return;
            case 2:
                ((af0) this.b).b.J();
                return;
            case 3:
                ((so0) this.b).c.clear();
                return;
            case 4:
                u51 u51Var = (u51) this.b;
                u51Var.e.removeOnAttachStateChangeListener(this);
                u51Var.c(0L, false);
                return;
            case 5:
                ig1 ig1Var = (ig1) this.b;
                ViewTreeObserver viewTreeObserver = ig1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        ig1Var.R = view.getViewTreeObserver();
                    }
                    ig1Var.R.removeGlobalOnLayoutListener(ig1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                y42 y42Var = (y42) this.b;
                viewTreeObserver2.removeOnPreDrawListener(y42Var.d4);
                y42Var.S0(false);
                return;
            case 7:
                ((iu2) this.b).b();
                return;
            case 8:
                v28.e().n((j03) this.b, 269);
                return;
            case 9:
                return;
            case 10:
                ((r85) this.b).l.b();
                return;
            case 11:
                ((a06) this.b).b.J();
                return;
            case 12:
                ((sa8) this.b).f.J();
                return;
            case 13:
                pn pnVar = ((wj8) this.b).i;
                if (pnVar != null) {
                    pnVar.b();
                    return;
                }
                return;
            case 14:
                sr9 sr9Var = (sr9) this.b;
                pn pnVar2 = sr9Var.t;
                if (pnVar2 != null) {
                    pnVar2.b();
                }
                pn pnVar3 = sr9Var.u;
                if (pnVar3 != null) {
                    pnVar3.a();
                    return;
                }
                return;
            case 15:
                jt9 jt9Var = (jt9) this.b;
                ht9 ht9Var = jt9Var.g0;
                if (ht9Var != null) {
                    ht9Var.o(jt9Var.c);
                    return;
                }
                return;
            case 16:
                mt9 mt9Var = (mt9) this.b;
                kt9 kt9Var = mt9Var.g0;
                if (kt9Var != null) {
                    kt9Var.o(mt9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((bga) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                mta mtaVar = (mta) this.b;
                mtaVar.h.b();
                mtaVar.n.b();
                return;
            case 19:
                f9b f9bVar = (f9b) this.b;
                ViewTreeObserver viewTreeObserver3 = f9bVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        f9bVar.I = view.getViewTreeObserver();
                    }
                    f9bVar.I.removeGlobalOnLayoutListener(f9bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((zcb) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xcb) obj).a();
                }
                return;
            default:
                xg8 xg8Var = (xg8) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) xg8Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) xg8Var.d).removeOnPreDrawListener((r4d) xg8Var.c);
                    }
                    xg8Var.d = null;
                    return;
                }
                return;
        }
    }

    public ke(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
