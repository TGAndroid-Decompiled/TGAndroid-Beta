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
                ((mb9) this.b).b(view);
                return;
            case 2:
                ((af0) this.b).b.H();
                return;
            case 3:
                to0 to0Var = (to0) this.b;
                ArrayList arrayList = to0Var.c;
                arrayList.clear();
                for (View view2 = to0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                a52 a52Var = (a52) this.b;
                viewTreeObserver.addOnPreDrawListener(a52Var.d4);
                a52Var.S0(true);
                return;
            case 7:
                ((ku2) this.b).a();
                return;
            case 8:
                j38.e().b((l03) this.b, 269);
                return;
            case 9:
                ((sn7) this.b).run();
                return;
            case 10:
                ((t85) this.b).l.a();
                return;
            case 11:
                ((e06) this.b).b.H();
                return;
            case 12:
                ((rb8) this.b).f.H();
                return;
            case 13:
                pn pnVar = ((xk8) this.b).i;
                if (pnVar != null) {
                    pnVar.a();
                    return;
                }
                return;
            case 14:
                ss9 ss9Var = (ss9) this.b;
                pn pnVar2 = ss9Var.t;
                if (pnVar2 != null) {
                    pnVar2.a();
                }
                pn pnVar3 = ss9Var.u;
                if (pnVar3 != null) {
                    pnVar3.a();
                    return;
                }
                return;
            case 15:
                ku9 ku9Var = (ku9) this.b;
                iu9 iu9Var = ku9Var.g0;
                if (iu9Var != null) {
                    iu9Var.b(ku9Var.c);
                    return;
                }
                return;
            case 16:
                nu9 nu9Var = (nu9) this.b;
                lu9 lu9Var = nu9Var.g0;
                if (lu9Var != null) {
                    lu9Var.b(nu9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                mua muaVar = (mua) this.b;
                muaVar.h.a();
                muaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((ydb) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    wdb wdbVar = (wdb) obj;
                    if (wdbVar.c) {
                        wdbVar.d.H();
                    }
                }
                return;
            default:
                xh8 xh8Var = (xh8) this.b;
                c6d c6dVar = (c6d) xh8Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) xh8Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) xh8Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) xh8Var.d).removeOnPreDrawListener(c6dVar);
                        }
                        xh8Var.d = null;
                    }
                    xh8Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(c6dVar);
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
                ((mb9) this.b).o(view);
                return;
            case 2:
                ((af0) this.b).b.J();
                return;
            case 3:
                ((to0) this.b).c.clear();
                return;
            case 4:
                w51 w51Var = (w51) this.b;
                w51Var.e.removeOnAttachStateChangeListener(this);
                w51Var.c(0L, false);
                return;
            case 5:
                kg1 kg1Var = (kg1) this.b;
                ViewTreeObserver viewTreeObserver = kg1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        kg1Var.R = view.getViewTreeObserver();
                    }
                    kg1Var.R.removeGlobalOnLayoutListener(kg1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                a52 a52Var = (a52) this.b;
                viewTreeObserver2.removeOnPreDrawListener(a52Var.d4);
                a52Var.S0(false);
                return;
            case 7:
                ((ku2) this.b).b();
                return;
            case 8:
                j38.e().n((l03) this.b, 269);
                return;
            case 9:
                return;
            case 10:
                ((t85) this.b).l.b();
                return;
            case 11:
                ((e06) this.b).b.J();
                return;
            case 12:
                ((rb8) this.b).f.J();
                return;
            case 13:
                pn pnVar = ((xk8) this.b).i;
                if (pnVar != null) {
                    pnVar.b();
                    return;
                }
                return;
            case 14:
                ss9 ss9Var = (ss9) this.b;
                pn pnVar2 = ss9Var.t;
                if (pnVar2 != null) {
                    pnVar2.b();
                }
                pn pnVar3 = ss9Var.u;
                if (pnVar3 != null) {
                    pnVar3.a();
                    return;
                }
                return;
            case 15:
                ku9 ku9Var = (ku9) this.b;
                iu9 iu9Var = ku9Var.g0;
                if (iu9Var != null) {
                    iu9Var.o(ku9Var.c);
                    return;
                }
                return;
            case 16:
                nu9 nu9Var = (nu9) this.b;
                lu9 lu9Var = nu9Var.g0;
                if (lu9Var != null) {
                    lu9Var.o(nu9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((bha) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                mua muaVar = (mua) this.b;
                muaVar.h.b();
                muaVar.n.b();
                return;
            case 19:
                eab eabVar = (eab) this.b;
                ViewTreeObserver viewTreeObserver3 = eabVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        eabVar.I = view.getViewTreeObserver();
                    }
                    eabVar.I.removeGlobalOnLayoutListener(eabVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((ydb) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((wdb) obj).a();
                }
                return;
            default:
                xh8 xh8Var = (xh8) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) xh8Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) xh8Var.d).removeOnPreDrawListener((c6d) xh8Var.c);
                    }
                    xh8Var.d = null;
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
