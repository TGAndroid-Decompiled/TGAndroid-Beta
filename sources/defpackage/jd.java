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
                ((ez) this.b).c(null);
                return;
            case 1:
                ((z09) this.b).b(view);
                return;
            case 2:
                ((jd0) this.b).b.I();
                return;
            case 3:
                wm0 wm0Var = (wm0) this.b;
                ArrayList arrayList = wm0Var.c;
                arrayList.clear();
                for (View view2 = wm0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                ((mr2) this.b).a();
                return;
            case 8:
                yt7.e().b((px2) this.b, 265);
                return;
            case 9:
                ((af7) this.b).run();
                return;
            case 10:
                ((n15) this.b).l.a();
                return;
            case 11:
                ((as5) this.b).b.I();
                return;
            case 12:
                ((m18) this.b).f.I();
                return;
            case 13:
                hm hmVar = ((qa8) this.b).i;
                if (hmVar != null) {
                    hmVar.a();
                    return;
                }
                return;
            case 14:
                ai9 ai9Var = (ai9) this.b;
                hm hmVar2 = ai9Var.t;
                if (hmVar2 != null) {
                    hmVar2.a();
                }
                hm hmVar3 = ai9Var.u;
                if (hmVar3 != null) {
                    hmVar3.a();
                    return;
                }
                return;
            case 15:
                vj9 vj9Var = (vj9) this.b;
                tj9 tj9Var = vj9Var.d0;
                if (tj9Var != null) {
                    tj9Var.b(vj9Var.c);
                    return;
                }
                return;
            case 16:
                bk9 bk9Var = (bk9) this.b;
                zj9 zj9Var = bk9Var.d0;
                if (zj9Var != null) {
                    zj9Var.b(bk9Var.c);
                    return;
                }
                return;
            case 17:
                ek9 ek9Var = (ek9) this.b;
                ck9 ck9Var = ek9Var.d0;
                if (ck9Var != null) {
                    ck9Var.b(ek9Var.c);
                    return;
                }
                return;
            case 18:
                return;
            case 19:
                tia tiaVar = (tia) this.b;
                tiaVar.h.a();
                tiaVar.n.a();
                return;
            case 20:
                return;
            case 21:
                ArrayList arrayList2 = ((y1b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    w1b w1bVar = (w1b) obj;
                    if (w1bVar.c) {
                        w1bVar.d.I();
                    }
                }
                return;
            default:
                ou9 ou9Var = (ou9) this.b;
                wqc wqcVar = (wqc) ou9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) ou9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) ou9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) ou9Var.d).removeOnPreDrawListener(wqcVar);
                        }
                        ou9Var.d = null;
                    }
                    ou9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(wqcVar);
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
                ((ez) this.b).b(null);
                return;
            case 1:
                ((z09) this.b).o(view);
                return;
            case 2:
                ((jd0) this.b).b.K();
                return;
            case 3:
                ((wm0) this.b).c.clear();
                return;
            case 4:
                z31 z31Var = (z31) this.b;
                z31Var.e.removeOnAttachStateChangeListener(this);
                z31Var.c(0L, false);
                return;
            case 5:
                le1 le1Var = (le1) this.b;
                ViewTreeObserver viewTreeObserver = le1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        le1Var.O = view.getViewTreeObserver();
                    }
                    le1Var.O.removeGlobalOnLayoutListener(le1Var.r);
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
                ((mr2) this.b).b();
                return;
            case 8:
                yt7.e().n((px2) this.b, 265);
                return;
            case 9:
                return;
            case 10:
                ((n15) this.b).l.b();
                return;
            case 11:
                ((as5) this.b).b.K();
                return;
            case 12:
                ((m18) this.b).f.K();
                return;
            case 13:
                hm hmVar = ((qa8) this.b).i;
                if (hmVar != null) {
                    hmVar.b();
                    return;
                }
                return;
            case 14:
                ai9 ai9Var = (ai9) this.b;
                hm hmVar2 = ai9Var.t;
                if (hmVar2 != null) {
                    hmVar2.b();
                }
                hm hmVar3 = ai9Var.u;
                if (hmVar3 != null) {
                    hmVar3.a();
                    return;
                }
                return;
            case 15:
                vj9 vj9Var = (vj9) this.b;
                tj9 tj9Var = vj9Var.d0;
                if (tj9Var != null) {
                    tj9Var.o(vj9Var.c);
                    return;
                }
                return;
            case 16:
                bk9 bk9Var = (bk9) this.b;
                zj9 zj9Var = bk9Var.d0;
                if (zj9Var != null) {
                    zj9Var.o(bk9Var.c);
                    return;
                }
                return;
            case 17:
                ek9 ek9Var = (ek9) this.b;
                ck9 ck9Var = ek9Var.d0;
                if (ck9Var != null) {
                    ck9Var.o(ek9Var.c);
                    return;
                }
                return;
            case 18:
                view.removeCallbacks((Runnable) ((v5a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 19:
                tia tiaVar = (tia) this.b;
                tiaVar.h.b();
                tiaVar.n.b();
                return;
            case 20:
                jya jyaVar = (jya) this.b;
                ViewTreeObserver viewTreeObserver3 = jyaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        jyaVar.F = view.getViewTreeObserver();
                    }
                    jyaVar.F.removeGlobalOnLayoutListener(jyaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 21:
                ArrayList arrayList = ((y1b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((w1b) obj).a();
                }
                return;
            default:
                ou9 ou9Var = (ou9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) ou9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) ou9Var.d).removeOnPreDrawListener((wqc) ou9Var.c);
                    }
                    ou9Var.d = null;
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
