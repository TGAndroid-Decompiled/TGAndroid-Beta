package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class ie implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public ie() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((vz) this.b).c(null);
                return;
            case 1:
                ((az8) this.b).b(view);
                return;
            case 2:
                ((ae0) this.b).b.H();
                return;
            case 3:
                nn0 nn0Var = (nn0) this.b;
                ArrayList arrayList = nn0Var.c;
                arrayList.clear();
                for (View view2 = nn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                s12 s12Var = (s12) this.b;
                viewTreeObserver.addOnPreDrawListener(s12Var.d4);
                s12Var.S0(true);
                return;
            case 7:
                ((yp2) this.b).a();
                return;
            case 8:
                ws7.e().b((wv2) this.b, 269);
                return;
            case 9:
                ((fd7) this.b).run();
                return;
            case 10:
                ((u15) this.b).l.a();
                return;
            case 11:
                ((ar5) this.b).b.H();
                return;
            case 12:
                ((d18) this.b).f.H();
                return;
            case 13:
                cn cnVar = ((p98) this.b).i;
                if (cnVar != null) {
                    cnVar.a();
                    return;
                }
                return;
            case 14:
                pf9 pf9Var = (pf9) this.b;
                cn cnVar2 = pf9Var.t;
                if (cnVar2 != null) {
                    cnVar2.a();
                }
                cn cnVar3 = pf9Var.u;
                if (cnVar3 != null) {
                    cnVar3.a();
                    return;
                }
                return;
            case 15:
                eh9 eh9Var = (eh9) this.b;
                ch9 ch9Var = eh9Var.g0;
                if (ch9Var != null) {
                    ch9Var.b(eh9Var.c);
                    return;
                }
                return;
            case 16:
                hh9 hh9Var = (hh9) this.b;
                fh9 fh9Var = hh9Var.g0;
                if (fh9Var != null) {
                    fh9Var.b(hh9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                efa efaVar = (efa) this.b;
                efaVar.h.a();
                efaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((lxa) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    jxa jxaVar = (jxa) obj;
                    if (jxaVar.c) {
                        jxaVar.d.H();
                    }
                }
                return;
            default:
                qqf qqfVar = (qqf) this.b;
                xrf xrfVar = (xrf) qqfVar.c;
                ViewTreeObserver viewTreeObserver2 = ((View) qqfVar.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) qqfVar.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) qqfVar.d).removeOnPreDrawListener(xrfVar);
                        }
                        qqfVar.d = null;
                    }
                    qqfVar.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(xrfVar);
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
                ((vz) this.b).b(null);
                return;
            case 1:
                ((az8) this.b).o(view);
                return;
            case 2:
                ((ae0) this.b).b.J();
                return;
            case 3:
                ((nn0) this.b).c.clear();
                return;
            case 4:
                c41 c41Var = (c41) this.b;
                c41Var.e.removeOnAttachStateChangeListener(this);
                c41Var.c(0L, false);
                return;
            case 5:
                he1 he1Var = (he1) this.b;
                ViewTreeObserver viewTreeObserver = he1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        he1Var.R = view.getViewTreeObserver();
                    }
                    he1Var.R.removeGlobalOnLayoutListener(he1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                s12 s12Var = (s12) this.b;
                viewTreeObserver2.removeOnPreDrawListener(s12Var.d4);
                s12Var.S0(false);
                return;
            case 7:
                ((yp2) this.b).b();
                return;
            case 8:
                ws7.e().n((wv2) this.b, 269);
                return;
            case 9:
                return;
            case 10:
                ((u15) this.b).l.b();
                return;
            case 11:
                ((ar5) this.b).b.J();
                return;
            case 12:
                ((d18) this.b).f.J();
                return;
            case 13:
                cn cnVar = ((p98) this.b).i;
                if (cnVar != null) {
                    cnVar.b();
                    return;
                }
                return;
            case 14:
                pf9 pf9Var = (pf9) this.b;
                cn cnVar2 = pf9Var.t;
                if (cnVar2 != null) {
                    cnVar2.b();
                }
                cn cnVar3 = pf9Var.u;
                if (cnVar3 != null) {
                    cnVar3.a();
                    return;
                }
                return;
            case 15:
                eh9 eh9Var = (eh9) this.b;
                ch9 ch9Var = eh9Var.g0;
                if (ch9Var != null) {
                    ch9Var.o(eh9Var.c);
                    return;
                }
                return;
            case 16:
                hh9 hh9Var = (hh9) this.b;
                fh9 fh9Var = hh9Var.g0;
                if (fh9Var != null) {
                    fh9Var.o(hh9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((t2a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                efa efaVar = (efa) this.b;
                efaVar.h.b();
                efaVar.n.b();
                return;
            case 19:
                yta ytaVar = (yta) this.b;
                ViewTreeObserver viewTreeObserver3 = ytaVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        ytaVar.I = view.getViewTreeObserver();
                    }
                    ytaVar.I.removeGlobalOnLayoutListener(ytaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((lxa) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((jxa) obj).a();
                }
                return;
            default:
                qqf qqfVar = (qqf) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) qqfVar.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) qqfVar.d).removeOnPreDrawListener((xrf) qqfVar.c);
                    }
                    qqfVar.d = null;
                    return;
                }
                return;
        }
    }

    public ie(Object obj, byte b) {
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
