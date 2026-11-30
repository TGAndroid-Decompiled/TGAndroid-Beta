package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class jb2 extends lc3 {
    public static final v43 V = new v43(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final cv1 F;
    public final ra9 G;
    public boolean N;
    public ub9 O;
    public ga2 P;
    public boolean Q;
    public final trb R;
    public yo1 T;
    public hl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public jb2(cv1 cv1Var, ra9 ra9Var, trb trbVar) {
        this.R = trbVar;
        this.F = cv1Var;
        this.G = ra9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(jc3 jc3Var) {
        View view;
        jb2 jb2Var;
        jc3 jc3Var2;
        ub9 ub9Var = jc3Var.a;
        View view2 = null;
        if (ub9Var == null) {
            view = null;
        } else {
            view = ub9Var.a;
        }
        ub9 ub9Var2 = jc3Var.b;
        if (ub9Var2 != null) {
            view2 = ub9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(jc3Var.a);
            duration.translationX(jc3Var.e - jc3Var.c);
            duration.translationY(jc3Var.f - jc3Var.d);
            jb2Var = this;
            jc3Var2 = jc3Var;
            duration.alpha(0.0f).setListener(new gb2(jb2Var, jc3Var2, duration, view, (byte) 0)).start();
        } else {
            jb2Var = this;
            jc3Var2 = jc3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(jc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new gb2(jb2Var, jc3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(ub9 ub9Var, kc3 kc3Var) {
        S(ub9Var, kc3Var, false);
    }

    @Override
    public final boolean J(jc3 jc3Var, ub9 ub9Var) {
        frb frbVar;
        if (g11.a) {
            ed4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ub9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ub9Var.a;
        if (this.K.contains(view) && (frbVar = (frb) this.U.run()) != null) {
            frbVar.a(view);
        }
        if (jc3Var.b == ub9Var) {
            jc3Var.b = null;
        } else if (jc3Var.a == ub9Var) {
            jc3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(ub9Var);
        return true;
    }

    @Override
    public final long L() {
        return 0L;
    }

    @Override
    public void N() {
        this.G.setClipChildren(true);
        while (true) {
            ArrayList arrayList = this.L;
            if (!arrayList.isEmpty()) {
                ((Runnable) arrayList.remove(0)).run();
            } else {
                T();
                return;
            }
        }
    }

    public final void S(final defpackage.ub9 r21, defpackage.kc3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.S(ub9, kc3, boolean):void");
    }

    public final void T() {
        frb frbVar;
        HashMap hashMap = this.J;
        ArrayList arrayList = new ArrayList(hashMap.values());
        hashMap.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Animator animator = (Animator) obj;
            if (animator != null) {
                animator.cancel();
            }
        }
        if (!this.K.isEmpty() && (frbVar = (frb) this.U.run()) != null) {
            ArrayList arrayList2 = frbVar.c;
            if (!frbVar.e) {
                frbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    erb erbVar = (erb) obj2;
                    Runnable runnable = erbVar.d;
                    if (runnable != null) {
                        frb.b(runnable);
                        erbVar.d = null;
                    }
                }
                arrayList2.clear();
                drb drbVar = frbVar.a;
                if (drbVar != null) {
                    drbVar.g();
                }
                Runnable runnable2 = frbVar.d;
                if (runnable2 != null) {
                    frbVar.d = null;
                    frb.b(runnable2);
                }
            }
        }
    }

    public final void U(v67 v67Var) {
        if (v67Var == null) {
            return;
        }
        ArrayList arrayList = v67Var.d;
        u67 u67Var = v67Var.m;
        if (arrayList.size() == 0) {
            u67Var.i = true;
            return;
        }
        if (u67Var.b == 0 && u67Var.d == 0 && u67Var.a == 0 && u67Var.c == 0) {
            ra9 ra9Var = this.G;
            int childCount = ra9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ra9Var.getChildAt(i);
                if (childAt instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt;
                    a77 messageObject = fc2Var.getMessageObject();
                    if (fc2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        u67Var.b = fc2Var.getBackgroundDrawableTop() + fc2Var.getPaddingTop() + fc2Var.getTop();
                        u67Var.d = fc2Var.getBackgroundDrawableBottom() + fc2Var.getPaddingTop() + fc2Var.getTop();
                        u67Var.a = fc2Var.getBackgroundDrawableLeft() + fc2Var.getLeft();
                        u67Var.c = fc2Var.getBackgroundDrawableRight() + fc2Var.getLeft();
                        u67Var.o = fc2Var.f2();
                        u67Var.k = fc2Var.L2();
                        u67Var.l = fc2Var.K2();
                        u67Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(v67Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof eq0;
        ra9 ra9Var = this.G;
        if (z) {
            int measuredHeight = (ra9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((eq0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof efc) {
            int measuredHeight2 = (ra9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((efc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            fc2Var.getTransitionParams().e();
            fc2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof fl1) {
            el1 transitionParams = ((fl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(yo1 yo1Var, hl1 hl1Var) {
        this.T = yo1Var;
        this.U = hl1Var;
    }

    public final boolean Y(View view) {
        ub9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        ub9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(ub9 ub9Var, a49 a49Var, a49 a49Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(ub9Var, a49Var, a49Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((ub9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((ub9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((ub9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(ub9 ub9Var) {
        frb frbVar;
        Animator animator = (Animator) this.J.remove(ub9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ub9Var.a;
        if (this.K.contains(view) && (frbVar = (frb) this.U.run()) != null) {
            frbVar.a(view);
        }
        super.f(ub9Var);
        W(view);
    }

    @Override
    public void g() {
        if (g11.a) {
            ed4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((v67) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ga2 ga2Var = this.P;
        if (ga2Var != null) {
            ga2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            kc3 kc3Var = (kc3) arrayList2.get(size2);
            W(kc3Var.a.a);
            v(kc3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ub9 ub9Var = (ub9) arrayList3.get(size3);
            W(ub9Var.a);
            d(ub9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ub9 ub9Var2 = (ub9) arrayList4.get(size4);
            W(ub9Var2.a);
            u(ub9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((jc3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                kc3 kc3Var2 = (kc3) arrayList7.get(size7);
                W(kc3Var2.a.a);
                v(kc3Var2.a);
                arrayList7.remove(size7);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(arrayList7);
                }
            }
        }
        ArrayList arrayList8 = this.t;
        for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
            ArrayList arrayList9 = (ArrayList) arrayList8.get(size8);
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ub9 ub9Var3 = (ub9) arrayList9.get(size9);
                W(ub9Var3.a);
                u(ub9Var3);
                arrayList9.remove(size9);
                if (arrayList9.isEmpty()) {
                    arrayList8.remove(arrayList9);
                }
            }
        }
        ArrayList arrayList10 = this.v;
        for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
            ArrayList arrayList11 = (ArrayList) arrayList10.get(size10);
            for (int size11 = arrayList11.size() - 1; size11 >= 0; size11--) {
                I((jc3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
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
    public final long i() {
        return 250L;
    }

    @Override
    public final long j() {
        return 250L;
    }

    @Override
    public final a49 l(rb9 rb9Var, ub9 ub9Var, int i, List list) {
        a49 l = super.l(rb9Var, ub9Var, i, list);
        View view = ub9Var.a;
        if (view instanceof fc2) {
            ?? a49Var = new a49((byte) 4);
            a49Var.b = l.b;
            a49Var.c = l.c;
            mc2 transitionParams = ((fc2) view).getTransitionParams();
            a49Var.e = transitionParams.b;
            a49Var.f = transitionParams.c;
            a49Var.g = transitionParams.d;
            a49Var.h = transitionParams.e;
            return a49Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.m():void");
    }

    @Override
    public final void p(ub9 ub9Var) {
        R(ub9Var);
        View view = ub9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof fc2) {
            ((fc2) view).getTransitionParams().i = true;
        }
        this.q.add(ub9Var);
    }

    @Override
    public final boolean q(ub9 ub9Var, ub9 ub9Var2, a49 a49Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (ub9Var == ub9Var2) {
            return r(ub9Var, a49Var, i, i2, i3, i4);
        }
        View view = ub9Var.a;
        if (view instanceof fc2) {
            translationX = ((fc2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ub9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof fc2) {
            ((fc2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ub9Var2.a;
        R(ub9Var2);
        if (view2 instanceof fc2) {
            ((fc2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new jc3(ub9Var, ub9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.ub9 r23, defpackage.a49 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.r(ub9, a49, int, int, int, int):boolean");
    }

    @Override
    public final void s(ub9 ub9Var, a49 a49Var) {
        if (g11.a) {
            ed4.b("animate remove");
        }
        super.s(ub9Var, a49Var);
        View view = ub9Var.a;
        if (a49Var != null) {
            int i = a49Var.c;
            int top = view.getTop();
            int left = view.getLeft() - a49Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof fc2) {
                fc2 fc2Var = (fc2) view;
                if (left != 0) {
                    fc2Var.setAnimationOffsetX(-left);
                }
                if (a49Var instanceof hb2) {
                    hb2 hb2Var = (hb2) a49Var;
                    fc2Var.x3(hb2Var.e, hb2Var.f, hb2Var.g, hb2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
