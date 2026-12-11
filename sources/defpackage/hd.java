package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class hd implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public hd() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((iz) this.b).c(null);
                return;
            case 1:
                ((x19) this.b).b(view);
                return;
            case 2:
                ((od0) this.b).b.I();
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
                ((qr2) this.b).a();
                return;
            case 8:
                ru7.e().b((rx2) this.b, 265);
                return;
            case 9:
                ((tf7) this.b).run();
                return;
            case 10:
                ((r25) this.b).l.a();
                return;
            case 11:
                ((dt5) this.b).b.I();
                return;
            case 12:
                ((g28) this.b).f.I();
                return;
            case 13:
                nm nmVar = ((mb8) this.b).i;
                if (nmVar != null) {
                    nmVar.a();
                    return;
                }
                return;
            case 14:
                ui9 ui9Var = (ui9) this.b;
                nm nmVar2 = ui9Var.t;
                if (nmVar2 != null) {
                    nmVar2.a();
                }
                nm nmVar3 = ui9Var.u;
                if (nmVar3 != null) {
                    nmVar3.a();
                    return;
                }
                return;
            case 15:
                nk9 nk9Var = (nk9) this.b;
                lk9 lk9Var = nk9Var.d0;
                if (lk9Var != null) {
                    lk9Var.b(nk9Var.c);
                    return;
                }
                return;
            case 16:
                qk9 qk9Var = (qk9) this.b;
                ok9 ok9Var = qk9Var.d0;
                if (ok9Var != null) {
                    ok9Var.b(qk9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                hja hjaVar = (hja) this.b;
                hjaVar.h.a();
                hjaVar.n.a();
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
                        m2bVar.d.I();
                    }
                }
                return;
            default:
                op9 op9Var = (op9) this.b;
                frc frcVar = (frc) op9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) op9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) op9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) op9Var.d).removeOnPreDrawListener(frcVar);
                        }
                        op9Var.d = null;
                    }
                    op9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(frcVar);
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
                ((iz) this.b).b(null);
                return;
            case 1:
                ((x19) this.b).o(view);
                return;
            case 2:
                ((od0) this.b).b.K();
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
                pe1 pe1Var = (pe1) this.b;
                ViewTreeObserver viewTreeObserver = pe1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        pe1Var.O = view.getViewTreeObserver();
                    }
                    pe1Var.O.removeGlobalOnLayoutListener(pe1Var.r);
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
                ((qr2) this.b).b();
                return;
            case 8:
                ru7.e().n((rx2) this.b, 265);
                return;
            case 9:
                return;
            case 10:
                ((r25) this.b).l.b();
                return;
            case 11:
                ((dt5) this.b).b.K();
                return;
            case 12:
                ((g28) this.b).f.K();
                return;
            case 13:
                nm nmVar = ((mb8) this.b).i;
                if (nmVar != null) {
                    nmVar.b();
                    return;
                }
                return;
            case 14:
                ui9 ui9Var = (ui9) this.b;
                nm nmVar2 = ui9Var.t;
                if (nmVar2 != null) {
                    nmVar2.b();
                }
                nm nmVar3 = ui9Var.u;
                if (nmVar3 != null) {
                    nmVar3.a();
                    return;
                }
                return;
            case 15:
                nk9 nk9Var = (nk9) this.b;
                lk9 lk9Var = nk9Var.d0;
                if (lk9Var != null) {
                    lk9Var.o(nk9Var.c);
                    return;
                }
                return;
            case 16:
                qk9 qk9Var = (qk9) this.b;
                ok9 ok9Var = qk9Var.d0;
                if (ok9Var != null) {
                    ok9Var.o(qk9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((j6a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                hja hjaVar = (hja) this.b;
                hjaVar.h.b();
                hjaVar.n.b();
                return;
            case 19:
                zya zyaVar = (zya) this.b;
                ViewTreeObserver viewTreeObserver3 = zyaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        zyaVar.F = view.getViewTreeObserver();
                    }
                    zyaVar.F.removeGlobalOnLayoutListener(zyaVar.r);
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
                op9 op9Var = (op9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) op9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) op9Var.d).removeOnPreDrawListener((frc) op9Var.c);
                    }
                    op9Var.d = null;
                    return;
                }
                return;
        }
    }

    public hd(Object obj, byte b) {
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
