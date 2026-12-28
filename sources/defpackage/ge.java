package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class ge implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public ge() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((zz) this.b).c(null);
                return;
            case 1:
                ((o29) this.b).b(view);
                return;
            case 2:
                ((fe0) this.b).b.H();
                return;
            case 3:
                tn0 tn0Var = (tn0) this.b;
                ArrayList arrayList = tn0Var.c;
                arrayList.clear();
                for (View view2 = tn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                v22 v22Var = (v22) this.b;
                viewTreeObserver.addOnPreDrawListener(v22Var.d4);
                v22Var.S0(true);
                return;
            case 7:
                ((nr2) this.b).a();
                return;
            case 8:
                yv7.e().b((jx2) this.b, 269);
                return;
            case 9:
                ((mg7) this.b).run();
                return;
            case 10:
                ((m45) this.b).l.a();
                return;
            case 11:
                ((gu5) this.b).b.H();
                return;
            case 12:
                ((u38) this.b).f.H();
                return;
            case 13:
                an anVar = ((nc8) this.b).i;
                if (anVar != null) {
                    anVar.a();
                    return;
                }
                return;
            case 14:
                ij9 ij9Var = (ij9) this.b;
                an anVar2 = ij9Var.t;
                if (anVar2 != null) {
                    anVar2.a();
                }
                an anVar3 = ij9Var.u;
                if (anVar3 != null) {
                    anVar3.a();
                    return;
                }
                return;
            case 15:
                yk9 yk9Var = (yk9) this.b;
                wk9 wk9Var = yk9Var.g0;
                if (wk9Var != null) {
                    wk9Var.b(yk9Var.c);
                    return;
                }
                return;
            case 16:
                bl9 bl9Var = (bl9) this.b;
                zk9 zk9Var = bl9Var.g0;
                if (zk9Var != null) {
                    zk9Var.b(bl9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                uja ujaVar = (uja) this.b;
                ujaVar.h.a();
                ujaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((o2b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    m2b m2bVar = (m2b) obj;
                    if (m2bVar.c) {
                        m2bVar.d.H();
                    }
                }
                return;
            default:
                wa7 wa7Var = (wa7) this.b;
                wff wffVar = (wff) wa7Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) wa7Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) wa7Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) wa7Var.d).removeOnPreDrawListener(wffVar);
                        }
                        wa7Var.d = null;
                    }
                    wa7Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(wffVar);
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
                ((zz) this.b).b(null);
                return;
            case 1:
                ((o29) this.b).o(view);
                return;
            case 2:
                ((fe0) this.b).b.J();
                return;
            case 3:
                ((tn0) this.b).c.clear();
                return;
            case 4:
                n41 n41Var = (n41) this.b;
                n41Var.e.removeOnAttachStateChangeListener(this);
                n41Var.c(0L, false);
                return;
            case 5:
                ve1 ve1Var = (ve1) this.b;
                ViewTreeObserver viewTreeObserver = ve1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        ve1Var.R = view.getViewTreeObserver();
                    }
                    ve1Var.R.removeGlobalOnLayoutListener(ve1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                v22 v22Var = (v22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(v22Var.d4);
                v22Var.S0(false);
                return;
            case 7:
                ((nr2) this.b).b();
                return;
            case 8:
                yv7.e().n((jx2) this.b, 269);
                return;
            case 9:
                return;
            case 10:
                ((m45) this.b).l.b();
                return;
            case 11:
                ((gu5) this.b).b.J();
                return;
            case 12:
                ((u38) this.b).f.J();
                return;
            case 13:
                an anVar = ((nc8) this.b).i;
                if (anVar != null) {
                    anVar.b();
                    return;
                }
                return;
            case 14:
                ij9 ij9Var = (ij9) this.b;
                an anVar2 = ij9Var.t;
                if (anVar2 != null) {
                    anVar2.b();
                }
                an anVar3 = ij9Var.u;
                if (anVar3 != null) {
                    anVar3.a();
                    return;
                }
                return;
            case 15:
                yk9 yk9Var = (yk9) this.b;
                wk9 wk9Var = yk9Var.g0;
                if (wk9Var != null) {
                    wk9Var.o(yk9Var.c);
                    return;
                }
                return;
            case 16:
                bl9 bl9Var = (bl9) this.b;
                zk9 zk9Var = bl9Var.g0;
                if (zk9Var != null) {
                    zk9Var.o(bl9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((y6a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                uja ujaVar = (uja) this.b;
                ujaVar.h.b();
                ujaVar.n.b();
                return;
            case 19:
                vya vyaVar = (vya) this.b;
                ViewTreeObserver viewTreeObserver3 = vyaVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        vyaVar.I = view.getViewTreeObserver();
                    }
                    vyaVar.I.removeGlobalOnLayoutListener(vyaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((o2b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((m2b) obj).a();
                }
                return;
            default:
                wa7 wa7Var = (wa7) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) wa7Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) wa7Var.d).removeOnPreDrawListener((wff) wa7Var.c);
                    }
                    wa7Var.d = null;
                    return;
                }
                return;
        }
    }

    public ge(Object obj, byte b) {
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
