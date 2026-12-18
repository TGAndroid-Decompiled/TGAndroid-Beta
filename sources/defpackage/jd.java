package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class jd implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public jd() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((oz) this.b).c(null);
                return;
            case 1:
                ((y99) this.b).b(view);
                return;
            case 2:
                ((ae0) this.b).b.H();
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
                d42 d42Var = (d42) this.b;
                viewTreeObserver.addOnPreDrawListener(d42Var.d4);
                d42Var.S0(true);
                return;
            case 7:
                ((ht2) this.b).a();
                return;
            case 8:
                v18.e().b((iz2) this.b, 265);
                return;
            case 9:
                ((lm7) this.b).run();
                return;
            case 10:
                ((l75) this.b).l.a();
                return;
            case 11:
                ((xy5) this.b).b.H();
                return;
            case 12:
                ((ca8) this.b).f.H();
                return;
            case 13:
                pm pmVar = ((kj8) this.b).i;
                if (pmVar != null) {
                    pmVar.a();
                    return;
                }
                return;
            case 14:
                ar9 ar9Var = (ar9) this.b;
                pm pmVar2 = ar9Var.t;
                if (pmVar2 != null) {
                    pmVar2.a();
                }
                pm pmVar3 = ar9Var.u;
                if (pmVar3 != null) {
                    pmVar3.a();
                    return;
                }
                return;
            case 15:
                ts9 ts9Var = (ts9) this.b;
                rs9 rs9Var = ts9Var.g0;
                if (rs9Var != null) {
                    rs9Var.b(ts9Var.c);
                    return;
                }
                return;
            case 16:
                ws9 ws9Var = (ws9) this.b;
                us9 us9Var = ws9Var.g0;
                if (us9Var != null) {
                    us9Var.b(ws9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                vsa vsaVar = (vsa) this.b;
                vsaVar.h.a();
                vsaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((bcb) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    zbb zbbVar = (zbb) obj;
                    if (zbbVar.c) {
                        zbbVar.d.H();
                    }
                }
                return;
            default:
                e29 e29Var = (e29) this.b;
                s3d s3dVar = (s3d) e29Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) e29Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) e29Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) e29Var.d).removeOnPreDrawListener(s3dVar);
                        }
                        e29Var.d = null;
                    }
                    e29Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(s3dVar);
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
                ((oz) this.b).b(null);
                return;
            case 1:
                ((y99) this.b).o(view);
                return;
            case 2:
                ((ae0) this.b).b.J();
                return;
            case 3:
                ((tn0) this.b).c.clear();
                return;
            case 4:
                w41 w41Var = (w41) this.b;
                w41Var.e.removeOnAttachStateChangeListener(this);
                w41Var.c(0L, false);
                return;
            case 5:
                kf1 kf1Var = (kf1) this.b;
                ViewTreeObserver viewTreeObserver = kf1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        kf1Var.R = view.getViewTreeObserver();
                    }
                    kf1Var.R.removeGlobalOnLayoutListener(kf1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                d42 d42Var = (d42) this.b;
                viewTreeObserver2.removeOnPreDrawListener(d42Var.d4);
                d42Var.S0(false);
                return;
            case 7:
                ((ht2) this.b).b();
                return;
            case 8:
                v18.e().n((iz2) this.b, 265);
                return;
            case 9:
                return;
            case 10:
                ((l75) this.b).l.b();
                return;
            case 11:
                ((xy5) this.b).b.J();
                return;
            case 12:
                ((ca8) this.b).f.J();
                return;
            case 13:
                pm pmVar = ((kj8) this.b).i;
                if (pmVar != null) {
                    pmVar.b();
                    return;
                }
                return;
            case 14:
                ar9 ar9Var = (ar9) this.b;
                pm pmVar2 = ar9Var.t;
                if (pmVar2 != null) {
                    pmVar2.b();
                }
                pm pmVar3 = ar9Var.u;
                if (pmVar3 != null) {
                    pmVar3.a();
                    return;
                }
                return;
            case 15:
                ts9 ts9Var = (ts9) this.b;
                rs9 rs9Var = ts9Var.g0;
                if (rs9Var != null) {
                    rs9Var.o(ts9Var.c);
                    return;
                }
                return;
            case 16:
                ws9 ws9Var = (ws9) this.b;
                us9 us9Var = ws9Var.g0;
                if (us9Var != null) {
                    us9Var.o(ws9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((kfa) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                vsa vsaVar = (vsa) this.b;
                vsaVar.h.b();
                vsaVar.n.b();
                return;
            case 19:
                i8b i8bVar = (i8b) this.b;
                ViewTreeObserver viewTreeObserver3 = i8bVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        i8bVar.I = view.getViewTreeObserver();
                    }
                    i8bVar.I.removeGlobalOnLayoutListener(i8bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((bcb) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((zbb) obj).a();
                }
                return;
            default:
                e29 e29Var = (e29) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) e29Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) e29Var.d).removeOnPreDrawListener((s3d) e29Var.c);
                    }
                    e29Var.d = null;
                    return;
                }
                return;
        }
    }

    public jd(Object obj, byte b) {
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
