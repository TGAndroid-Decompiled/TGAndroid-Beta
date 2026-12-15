package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class id implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public id() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((jz) this.b).c(null);
                return;
            case 1:
                ((d39) this.b).b(view);
                return;
            case 2:
                ((pd0) this.b).b.I();
                return;
            case 3:
                cn0 cn0Var = (cn0) this.b;
                ArrayList arrayList = cn0Var.c;
                arrayList.clear();
                for (View view2 = cn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                b32 b32Var = (b32) this.b;
                viewTreeObserver.addOnPreDrawListener(b32Var.a4);
                b32Var.S0(true);
                return;
            case 7:
                ((cs2) this.b).a();
                return;
            case 8:
                rv7.e().b((dy2) this.b, 265);
                return;
            case 9:
                ((tg7) this.b).run();
                return;
            case 10:
                ((g35) this.b).l.a();
                return;
            case 11:
                ((au5) this.b).b.I();
                return;
            case 12:
                ((m38) this.b).f.I();
                return;
            case 13:
                om omVar = ((rc8) this.b).i;
                if (omVar != null) {
                    omVar.a();
                    return;
                }
                return;
            case 14:
                zj9 zj9Var = (zj9) this.b;
                om omVar2 = zj9Var.t;
                if (omVar2 != null) {
                    omVar2.a();
                }
                om omVar3 = zj9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                sl9 sl9Var = (sl9) this.b;
                ql9 ql9Var = sl9Var.d0;
                if (ql9Var != null) {
                    ql9Var.b(sl9Var.c);
                    return;
                }
                return;
            case 16:
                vl9 vl9Var = (vl9) this.b;
                tl9 tl9Var = vl9Var.d0;
                if (tl9Var != null) {
                    tl9Var.b(vl9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                uka ukaVar = (uka) this.b;
                ukaVar.h.a();
                ukaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((d4b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    b4b b4bVar = (b4b) obj;
                    if (b4bVar.c) {
                        b4bVar.d.I();
                    }
                }
                return;
            default:
                bn9 bn9Var = (bn9) this.b;
                gtc gtcVar = (gtc) bn9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) bn9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) bn9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) bn9Var.d).removeOnPreDrawListener(gtcVar);
                        }
                        bn9Var.d = null;
                    }
                    bn9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(gtcVar);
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
                ((jz) this.b).b(null);
                return;
            case 1:
                ((d39) this.b).o(view);
                return;
            case 2:
                ((pd0) this.b).b.K();
                return;
            case 3:
                ((cn0) this.b).c.clear();
                return;
            case 4:
                e41 e41Var = (e41) this.b;
                e41Var.e.removeOnAttachStateChangeListener(this);
                e41Var.c(0L, false);
                return;
            case 5:
                te1 te1Var = (te1) this.b;
                ViewTreeObserver viewTreeObserver = te1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        te1Var.O = view.getViewTreeObserver();
                    }
                    te1Var.O.removeGlobalOnLayoutListener(te1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                b32 b32Var = (b32) this.b;
                viewTreeObserver2.removeOnPreDrawListener(b32Var.a4);
                b32Var.S0(false);
                return;
            case 7:
                ((cs2) this.b).b();
                return;
            case 8:
                rv7.e().n((dy2) this.b, 265);
                return;
            case 9:
                return;
            case 10:
                ((g35) this.b).l.b();
                return;
            case 11:
                ((au5) this.b).b.K();
                return;
            case 12:
                ((m38) this.b).f.K();
                return;
            case 13:
                om omVar = ((rc8) this.b).i;
                if (omVar != null) {
                    omVar.b();
                    return;
                }
                return;
            case 14:
                zj9 zj9Var = (zj9) this.b;
                om omVar2 = zj9Var.t;
                if (omVar2 != null) {
                    omVar2.b();
                }
                om omVar3 = zj9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                sl9 sl9Var = (sl9) this.b;
                ql9 ql9Var = sl9Var.d0;
                if (ql9Var != null) {
                    ql9Var.o(sl9Var.c);
                    return;
                }
                return;
            case 16:
                vl9 vl9Var = (vl9) this.b;
                tl9 tl9Var = vl9Var.d0;
                if (tl9Var != null) {
                    tl9Var.o(vl9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((q7a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                uka ukaVar = (uka) this.b;
                ukaVar.h.b();
                ukaVar.n.b();
                return;
            case 19:
                m0b m0bVar = (m0b) this.b;
                ViewTreeObserver viewTreeObserver3 = m0bVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        m0bVar.F = view.getViewTreeObserver();
                    }
                    m0bVar.F.removeGlobalOnLayoutListener(m0bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((d4b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((b4b) obj).a();
                }
                return;
            default:
                bn9 bn9Var = (bn9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) bn9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) bn9Var.d).removeOnPreDrawListener((gtc) bn9Var.c);
                    }
                    bn9Var.d = null;
                    return;
                }
                return;
        }
    }

    public id(Object obj, byte b) {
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
