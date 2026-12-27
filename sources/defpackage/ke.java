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
                ((o00) this.b).c(null);
                return;
            case 1:
                ((ib9) this.b).b(view);
                return;
            case 2:
                ((ye0) this.b).b.H();
                return;
            case 3:
                po0 po0Var = (po0) this.b;
                ArrayList arrayList = po0Var.c;
                arrayList.clear();
                for (View view2 = po0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                t42 t42Var = (t42) this.b;
                viewTreeObserver.addOnPreDrawListener(t42Var.d4);
                t42Var.S0(true);
                return;
            case 7:
                ((cu2) this.b).a();
                return;
            case 8:
                e38.e().b((d03) this.b, 269);
                return;
            case 9:
                ((un7) this.b).run();
                return;
            case 10:
                ((o85) this.b).l.a();
                return;
            case 11:
                ((wz5) this.b).b.H();
                return;
            case 12:
                ((nb8) this.b).f.H();
                return;
            case 13:
                nn nnVar = ((sk8) this.b).i;
                if (nnVar != null) {
                    nnVar.a();
                    return;
                }
                return;
            case 14:
                ms9 ms9Var = (ms9) this.b;
                nn nnVar2 = ms9Var.t;
                if (nnVar2 != null) {
                    nnVar2.a();
                }
                nn nnVar3 = ms9Var.u;
                if (nnVar3 != null) {
                    nnVar3.a();
                    return;
                }
                return;
            case 15:
                du9 du9Var = (du9) this.b;
                bu9 bu9Var = du9Var.g0;
                if (bu9Var != null) {
                    bu9Var.b(du9Var.c);
                    return;
                }
                return;
            case 16:
                gu9 gu9Var = (gu9) this.b;
                eu9 eu9Var = gu9Var.g0;
                if (eu9Var != null) {
                    eu9Var.b(gu9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                eua euaVar = (eua) this.b;
                euaVar.h.a();
                euaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((sdb) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    qdb qdbVar = (qdb) obj;
                    if (qdbVar.c) {
                        qdbVar.d.H();
                    }
                }
                return;
            default:
                sh8 sh8Var = (sh8) this.b;
                ipe ipeVar = (ipe) sh8Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) sh8Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) sh8Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) sh8Var.d).removeOnPreDrawListener(ipeVar);
                        }
                        sh8Var.d = null;
                    }
                    sh8Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(ipeVar);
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
                ((o00) this.b).b(null);
                return;
            case 1:
                ((ib9) this.b).o(view);
                return;
            case 2:
                ((ye0) this.b).b.J();
                return;
            case 3:
                ((po0) this.b).c.clear();
                return;
            case 4:
                q51 q51Var = (q51) this.b;
                q51Var.e.removeOnAttachStateChangeListener(this);
                q51Var.c(0L, false);
                return;
            case 5:
                eg1 eg1Var = (eg1) this.b;
                ViewTreeObserver viewTreeObserver = eg1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        eg1Var.R = view.getViewTreeObserver();
                    }
                    eg1Var.R.removeGlobalOnLayoutListener(eg1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                t42 t42Var = (t42) this.b;
                viewTreeObserver2.removeOnPreDrawListener(t42Var.d4);
                t42Var.S0(false);
                return;
            case 7:
                ((cu2) this.b).b();
                return;
            case 8:
                e38.e().n((d03) this.b, 269);
                return;
            case 9:
                return;
            case 10:
                ((o85) this.b).l.b();
                return;
            case 11:
                ((wz5) this.b).b.J();
                return;
            case 12:
                ((nb8) this.b).f.J();
                return;
            case 13:
                nn nnVar = ((sk8) this.b).i;
                if (nnVar != null) {
                    nnVar.b();
                    return;
                }
                return;
            case 14:
                ms9 ms9Var = (ms9) this.b;
                nn nnVar2 = ms9Var.t;
                if (nnVar2 != null) {
                    nnVar2.b();
                }
                nn nnVar3 = ms9Var.u;
                if (nnVar3 != null) {
                    nnVar3.a();
                    return;
                }
                return;
            case 15:
                du9 du9Var = (du9) this.b;
                bu9 bu9Var = du9Var.g0;
                if (bu9Var != null) {
                    bu9Var.o(du9Var.c);
                    return;
                }
                return;
            case 16:
                gu9 gu9Var = (gu9) this.b;
                eu9 eu9Var = gu9Var.g0;
                if (eu9Var != null) {
                    eu9Var.o(gu9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((tga) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                eua euaVar = (eua) this.b;
                euaVar.h.b();
                euaVar.n.b();
                return;
            case 19:
                x9b x9bVar = (x9b) this.b;
                ViewTreeObserver viewTreeObserver3 = x9bVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        x9bVar.I = view.getViewTreeObserver();
                    }
                    x9bVar.I.removeGlobalOnLayoutListener(x9bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((sdb) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qdb) obj).a();
                }
                return;
            default:
                sh8 sh8Var = (sh8) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) sh8Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) sh8Var.d).removeOnPreDrawListener((ipe) sh8Var.c);
                    }
                    sh8Var.d = null;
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
