package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
public class ic3 extends ooa {
    public static TimeInterpolator E;
    public t43 o;
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public final ArrayList B = new ArrayList();
    public boolean C = true;
    public byte D = 0;

    static {
        boolean z = g11.a;
    }

    public float A(View view) {
        return 0.0f;
    }

    public void B(final gc3 gc3Var) {
        View view;
        final ic3 ic3Var;
        final gc3 gc3Var2;
        na9 na9Var = gc3Var.a;
        View view2 = null;
        if (na9Var == null) {
            view = null;
        } else {
            view = na9Var.a;
        }
        na9 na9Var2 = gc3Var.b;
        if (na9Var2 != null) {
            view2 = na9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator startDelay = view.animate().setDuration(this.g).setStartDelay(0L);
            arrayList.add(gc3Var.a);
            startDelay.translationX(gc3Var.e - gc3Var.c);
            startDelay.translationY(gc3Var.f - gc3Var.d);
            startDelay.alpha(0.0f);
            if (A(view) > 0.0f) {
                startDelay.scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
            }
            startDelay.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final ic3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    gc3 gc3Var3 = gc3Var;
                    ic3 ic3Var2 = this.b;
                    switch (b) {
                        case 0:
                            na9 na9Var3 = gc3Var3.a;
                            ic3Var2.O();
                            return;
                        default:
                            na9 na9Var4 = gc3Var3.b;
                            ic3Var2.O();
                            return;
                    }
                }
            });
            ic3Var = this;
            gc3Var2 = gc3Var;
            startDelay.setStartDelay(0L).setInterpolator(this.k).setListener(new fc3(ic3Var, gc3Var2, startDelay, view, (byte) 0)).start();
        } else {
            ic3Var = this;
            gc3Var2 = gc3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(gc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(ic3Var.f).setStartDelay(ic3Var.i() - ic3Var.f).setInterpolator(ic3Var.k).alpha(1.0f);
            if (ic3Var.A(view3) > 0.0f) {
                animate.scaleX(1.0f).scaleY(1.0f);
            }
            animate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(ic3Var) {
                public final ic3 b;

                {
                    this.b = ic3Var;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    gc3 gc3Var3 = gc3Var2;
                    ic3 ic3Var2 = this.b;
                    switch (b) {
                        case 0:
                            na9 na9Var3 = gc3Var3.a;
                            ic3Var2.O();
                            return;
                        default:
                            na9 na9Var4 = gc3Var3.b;
                            ic3Var2.O();
                            return;
                    }
                }
            });
            animate.setListener(new fc3(ic3Var, gc3Var2, animate, view3, (byte) 1)).start();
        }
    }

    public void C(na9 na9Var, hc3 hc3Var) {
        int i = hc3Var.b;
        int i2 = hc3Var.c;
        int i3 = hc3Var.d;
        int i4 = hc3Var.e;
        View view = na9Var.a;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.z.add(na9Var);
        animate.setUpdateListener(new kk(this, na9Var, (byte) 11));
        t43 t43Var = this.o;
        if (t43Var != null) {
            animate.setInterpolator(t43Var);
        } else {
            animate.setInterpolator(this.i);
        }
        animate.setDuration(j()).setStartDelay(0L).setListener(new ec3(this, na9Var, i5, view, i6, animate, (byte) 0)).start();
    }

    public void D(na9 na9Var) {
        View view = na9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(na9Var);
        if (this.l > 0) {
            view.bringToFront();
        }
        animate.setDuration(this.d).setStartDelay(this.l).setInterpolator(this.j).alpha(0.0f).scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
        animate.setUpdateListener(new ac3(this, na9Var, (byte) 0));
        animate.setListener(new dc3(this, na9Var, animate, view)).start();
    }

    public final void E(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((na9) arrayList.get(size)).a.animate().cancel();
        }
    }

    public final void G() {
        if (!k()) {
            e();
            N();
            this.w.clear();
            this.x.clear();
        }
    }

    public final void H(ArrayList arrayList, na9 na9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gc3 gc3Var = (gc3) arrayList.get(size);
            if (J(gc3Var, na9Var) && gc3Var.a == null && gc3Var.b == null) {
                arrayList.remove(gc3Var);
            }
        }
    }

    public final void I(gc3 gc3Var) {
        na9 na9Var = gc3Var.a;
        if (na9Var != null) {
            J(gc3Var, na9Var);
        }
        na9 na9Var2 = gc3Var.b;
        if (na9Var2 != null) {
            J(gc3Var, na9Var2);
        }
    }

    public boolean J(gc3 gc3Var, na9 na9Var) {
        if (gc3Var.b == na9Var) {
            gc3Var.b = null;
        } else if (gc3Var.a == na9Var) {
            gc3Var.a = null;
        } else {
            return false;
        }
        View view = na9Var.a;
        view.setAlpha(1.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(na9Var);
        return true;
    }

    public long K(long j, long j2, long j3) {
        return Math.max(j2, j3) + j;
    }

    public long L() {
        return this.d;
    }

    public final void R(na9 na9Var) {
        if (E == null) {
            E = new ValueAnimator().getInterpolator();
        }
        na9Var.a.animate().setInterpolator(E);
        f(na9Var);
    }

    @Override
    public final boolean c(na9 na9Var, List list) {
        if (list.isEmpty() && !t(na9Var)) {
            return false;
        }
        return true;
    }

    @Override
    public void f(na9 na9Var) {
        View view = na9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((hc3) arrayList.get(size)).a == na9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(na9Var);
                arrayList.remove(size);
            }
        }
        H(this.s, na9Var);
        if (this.p.remove(na9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            d(na9Var);
        }
        if (this.q.remove(na9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            u(na9Var);
        }
        ArrayList arrayList2 = this.v;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            H(arrayList3, na9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.u;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((hc3) arrayList5.get(size4)).a == na9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(na9Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.t;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(na9Var)) {
                view.setAlpha(1.0f);
                if (A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                u(na9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        if (!this.A.remove(na9Var)) {
            if (!this.y.remove(na9Var)) {
                if (!this.B.remove(na9Var)) {
                    if (!this.z.remove(na9Var)) {
                        G();
                        return;
                    }
                    boolean z = g11.a;
                    wtb.i("after animation is cancelled, item should not be in mMoveAnimations list");
                    return;
                }
                boolean z2 = g11.a;
                wtb.i("after animation is cancelled, item should not be in mChangeAnimations list");
                return;
            }
            boolean z3 = g11.a;
            wtb.i("after animation is cancelled, item should not be in mAddAnimations list");
            return;
        }
        boolean z4 = g11.a;
        wtb.i("after animation is cancelled, item should not be in mRemoveAnimations list");
    }

    @Override
    public void g() {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            hc3 hc3Var = (hc3) arrayList.get(size);
            View view = hc3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(hc3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.p;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            d((na9) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.q;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            na9 na9Var = (na9) arrayList3.get(size3);
            View view2 = na9Var.a;
            view2.setAlpha(1.0f);
            if (A(view2) > 0.0f) {
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
            }
            u(na9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.s;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            I((gc3) arrayList4.get(size4));
        }
        arrayList4.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList5 = this.u;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                hc3 hc3Var2 = (hc3) arrayList6.get(size6);
                View view3 = hc3Var2.a.a;
                view3.setTranslationY(0.0f);
                view3.setTranslationX(0.0f);
                v(hc3Var2.a);
                arrayList6.remove(size6);
                if (arrayList6.isEmpty()) {
                    arrayList5.remove(arrayList6);
                }
            }
        }
        ArrayList arrayList7 = this.t;
        for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
            ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
            for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                na9 na9Var2 = (na9) arrayList8.get(size8);
                View view4 = na9Var2.a;
                view4.setAlpha(1.0f);
                if (A(view4) > 0.0f) {
                    view4.setScaleX(1.0f);
                    view4.setScaleY(1.0f);
                }
                u(na9Var2);
                arrayList8.remove(size8);
                if (arrayList8.isEmpty()) {
                    arrayList7.remove(arrayList8);
                }
            }
        }
        ArrayList arrayList9 = this.v;
        for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
            ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
            for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                I((gc3) arrayList10.get(size10));
                if (arrayList10.isEmpty()) {
                    arrayList9.remove(arrayList10);
                }
            }
        }
        E(this.A);
        E(this.z);
        E(this.y);
        E(this.B);
        e();
    }

    @Override
    public final boolean k() {
        if (this.q.isEmpty() && this.s.isEmpty() && this.r.isEmpty() && this.p.isEmpty() && this.z.isEmpty() && this.A.isEmpty() && this.y.isEmpty() && this.B.isEmpty() && this.u.isEmpty() && this.t.isEmpty() && this.v.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public void m() {
        long j;
        long j2;
        ArrayList arrayList = this.p;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.r;
        boolean isEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.s;
        boolean isEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.q;
        boolean isEmpty4 = arrayList4.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                D((na9) obj);
            }
            arrayList.clear();
            if (!isEmpty2) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(arrayList2);
                this.u.add(arrayList5);
                arrayList2.clear();
                cc3 cc3Var = new cc3(this, arrayList5, (byte) 0);
                if (this.C && !isEmpty) {
                    View view = ((hc3) arrayList5.get(0)).a.a;
                    long L = L();
                    WeakHashMap weakHashMap = zjc.a;
                    view.postOnAnimationDelayed(cc3Var, L);
                } else {
                    cc3Var.run();
                }
            }
            if (!isEmpty3) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList3);
                this.v.add(arrayList6);
                arrayList3.clear();
                ut4 ut4Var = new ut4(this, arrayList6, false, (byte) 6);
                if (this.C && !isEmpty) {
                    View view2 = ((gc3) arrayList6.get(0)).a.a;
                    long j3 = this.d;
                    WeakHashMap weakHashMap2 = zjc.a;
                    view2.postOnAnimationDelayed(ut4Var, j3);
                } else {
                    ut4Var.run();
                }
            }
            if (!isEmpty4) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.t.add(arrayList7);
                arrayList4.clear();
                cc3 cc3Var2 = new cc3(this, arrayList7, (byte) 1);
                if (this.C && (!isEmpty || !isEmpty2 || !isEmpty3)) {
                    long j4 = 0;
                    if (!isEmpty) {
                        j = this.d;
                    } else {
                        j = 0;
                    }
                    if (!isEmpty2) {
                        j2 = j();
                    } else {
                        j2 = 0;
                    }
                    if (!isEmpty3) {
                        j4 = i();
                    }
                    long K = K(j, j2, j4);
                    View view3 = ((na9) arrayList7.get(0)).a;
                    WeakHashMap weakHashMap3 = zjc.a;
                    view3.postOnAnimationDelayed(cc3Var2, K);
                    return;
                }
                cc3Var2.run();
            }
        }
    }

    @Override
    public void p(na9 na9Var) {
        R(na9Var);
        View view = na9Var.a;
        view.setAlpha(0.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f - A(view));
            view.setScaleY(1.0f - A(view));
        }
        this.q.add(na9Var);
        F();
    }

    @Override
    public boolean q(na9 na9Var, na9 na9Var2, u29 u29Var, int i, int i2, int i3, int i4) {
        if (na9Var == na9Var2) {
            return r(na9Var, u29Var, i, i2, i3, i4);
        }
        View view = na9Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(na9Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = na9Var2.a;
        R(na9Var2);
        view2.setTranslationX(-((int) ((i3 - i) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i2) - translationY)));
        view2.setAlpha(0.0f);
        if (A(view2) > 0.0f) {
            view2.setScaleX(1.0f - A(view2));
            view2.setScaleY(1.0f - A(view2));
        }
        this.s.add(new gc3(na9Var, na9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public boolean r(na9 na9Var, u29 u29Var, int i, int i2, int i3, int i4) {
        View view = na9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) na9Var.a.getTranslationY());
        R(na9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(na9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new hc3(na9Var, translationX, translationY, i3, i4));
        F();
        return true;
    }

    @Override
    public void s(na9 na9Var, u29 u29Var) {
        R(na9Var);
        this.p.add(na9Var);
        F();
    }

    public void F() {
    }

    public void M() {
    }

    public void N() {
    }

    public void O() {
    }

    public void Q() {
    }

    public void P(na9 na9Var) {
    }

    public void z(na9 na9Var) {
    }
}
