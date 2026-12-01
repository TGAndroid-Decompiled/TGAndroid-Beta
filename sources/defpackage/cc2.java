package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class cc2 extends fd3 {
    public static final q53 V = new q53(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final ov1 F;
    public final tb9 G;
    public boolean N;
    public yc9 O;
    public ab2 P;
    public boolean Q;
    public final ysb R;
    public kp1 T;
    public tl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public cc2(ov1 ov1Var, tb9 tb9Var, ysb ysbVar) {
        this.R = ysbVar;
        this.F = ov1Var;
        this.G = tb9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(dd3 dd3Var) {
        View view;
        cc2 cc2Var;
        dd3 dd3Var2;
        yc9 yc9Var = dd3Var.a;
        View view2 = null;
        if (yc9Var == null) {
            view = null;
        } else {
            view = yc9Var.a;
        }
        yc9 yc9Var2 = dd3Var.b;
        if (yc9Var2 != null) {
            view2 = yc9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(dd3Var.a);
            duration.translationX(dd3Var.e - dd3Var.c);
            duration.translationY(dd3Var.f - dd3Var.d);
            cc2Var = this;
            dd3Var2 = dd3Var;
            duration.alpha(0.0f).setListener(new zb2(cc2Var, dd3Var2, duration, view, (byte) 0)).start();
        } else {
            cc2Var = this;
            dd3Var2 = dd3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(dd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new zb2(cc2Var, dd3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(yc9 yc9Var, ed3 ed3Var) {
        S(yc9Var, ed3Var, false);
    }

    @Override
    public final boolean J(dd3 dd3Var, yc9 yc9Var) {
        ksb ksbVar;
        if (r11.a) {
            ae4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(yc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = yc9Var.a;
        if (this.K.contains(view) && (ksbVar = (ksb) this.U.run()) != null) {
            ksbVar.a(view);
        }
        if (dd3Var.b == yc9Var) {
            dd3Var.b = null;
        } else if (dd3Var.a == yc9Var) {
            dd3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(yc9Var);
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

    public final void S(final defpackage.yc9 r21, defpackage.ed3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.S(yc9, ed3, boolean):void");
    }

    public final void T() {
        ksb ksbVar;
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
        if (!this.K.isEmpty() && (ksbVar = (ksb) this.U.run()) != null) {
            ArrayList arrayList2 = ksbVar.c;
            if (!ksbVar.e) {
                ksbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    jsb jsbVar = (jsb) obj2;
                    Runnable runnable = jsbVar.d;
                    if (runnable != null) {
                        ksb.b(runnable);
                        jsbVar.d = null;
                    }
                }
                arrayList2.clear();
                isb isbVar = ksbVar.a;
                if (isbVar != null) {
                    isbVar.g();
                }
                Runnable runnable2 = ksbVar.d;
                if (runnable2 != null) {
                    ksbVar.d = null;
                    ksb.b(runnable2);
                }
            }
        }
    }

    public final void U(v77 v77Var) {
        if (v77Var == null) {
            return;
        }
        ArrayList arrayList = v77Var.d;
        u77 u77Var = v77Var.m;
        if (arrayList.size() == 0) {
            u77Var.i = true;
            return;
        }
        if (u77Var.b == 0 && u77Var.d == 0 && u77Var.a == 0 && u77Var.c == 0) {
            tb9 tb9Var = this.G;
            int childCount = tb9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = tb9Var.getChildAt(i);
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    a87 messageObject = yc2Var.getMessageObject();
                    if (yc2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        u77Var.b = yc2Var.getBackgroundDrawableTop() + yc2Var.getPaddingTop() + yc2Var.getTop();
                        u77Var.d = yc2Var.getBackgroundDrawableBottom() + yc2Var.getPaddingTop() + yc2Var.getTop();
                        u77Var.a = yc2Var.getBackgroundDrawableLeft() + yc2Var.getLeft();
                        u77Var.c = yc2Var.getBackgroundDrawableRight() + yc2Var.getLeft();
                        u77Var.o = yc2Var.f2();
                        u77Var.k = yc2Var.L2();
                        u77Var.l = yc2Var.K2();
                        u77Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(v77Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof pq0;
        tb9 tb9Var = this.G;
        if (z) {
            int measuredHeight = (tb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((pq0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof jgc) {
            int measuredHeight2 = (tb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((jgc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            yc2Var.getTransitionParams().e();
            yc2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof rl1) {
            ql1 transitionParams = ((rl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(kp1 kp1Var, tl1 tl1Var) {
        this.T = kp1Var;
        this.U = tl1Var;
    }

    public final boolean Y(View view) {
        yc9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        yc9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(yc9 yc9Var, c59 c59Var, c59 c59Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(yc9Var, c59Var, c59Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((yc9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((yc9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((yc9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(yc9 yc9Var) {
        ksb ksbVar;
        Animator animator = (Animator) this.J.remove(yc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = yc9Var.a;
        if (this.K.contains(view) && (ksbVar = (ksb) this.U.run()) != null) {
            ksbVar.a(view);
        }
        super.f(yc9Var);
        W(view);
    }

    @Override
    public void g() {
        if (r11.a) {
            ae4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((v77) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ab2 ab2Var = this.P;
        if (ab2Var != null) {
            ab2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ed3 ed3Var = (ed3) arrayList2.get(size2);
            W(ed3Var.a.a);
            v(ed3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            yc9 yc9Var = (yc9) arrayList3.get(size3);
            W(yc9Var.a);
            d(yc9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            yc9 yc9Var2 = (yc9) arrayList4.get(size4);
            W(yc9Var2.a);
            u(yc9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((dd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ed3 ed3Var2 = (ed3) arrayList7.get(size7);
                W(ed3Var2.a.a);
                v(ed3Var2.a);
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
                yc9 yc9Var3 = (yc9) arrayList9.get(size9);
                W(yc9Var3.a);
                u(yc9Var3);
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
                I((dd3) arrayList11.get(size11));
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
    public final c59 l(vc9 vc9Var, yc9 yc9Var, int i, List list) {
        c59 l = super.l(vc9Var, yc9Var, i, list);
        View view = yc9Var.a;
        if (view instanceof yc2) {
            ?? c59Var = new c59((byte) 4);
            c59Var.b = l.b;
            c59Var.c = l.c;
            fd2 transitionParams = ((yc2) view).getTransitionParams();
            c59Var.e = transitionParams.b;
            c59Var.f = transitionParams.c;
            c59Var.g = transitionParams.d;
            c59Var.h = transitionParams.e;
            return c59Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.m():void");
    }

    @Override
    public final void p(yc9 yc9Var) {
        R(yc9Var);
        View view = yc9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof yc2) {
            ((yc2) view).getTransitionParams().i = true;
        }
        this.q.add(yc9Var);
    }

    @Override
    public final boolean q(yc9 yc9Var, yc9 yc9Var2, c59 c59Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (yc9Var == yc9Var2) {
            return r(yc9Var, c59Var, i, i2, i3, i4);
        }
        View view = yc9Var.a;
        if (view instanceof yc2) {
            translationX = ((yc2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(yc9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof yc2) {
            ((yc2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = yc9Var2.a;
        R(yc9Var2);
        if (view2 instanceof yc2) {
            ((yc2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new dd3(yc9Var, yc9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.yc9 r23, defpackage.c59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.r(yc9, c59, int, int, int, int):boolean");
    }

    @Override
    public final void s(yc9 yc9Var, c59 c59Var) {
        if (r11.a) {
            ae4.b("animate remove");
        }
        super.s(yc9Var, c59Var);
        View view = yc9Var.a;
        if (c59Var != null) {
            int i = c59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - c59Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof yc2) {
                yc2 yc2Var = (yc2) view;
                if (left != 0) {
                    yc2Var.setAnimationOffsetX(-left);
                }
                if (c59Var instanceof ac2) {
                    ac2 ac2Var = (ac2) c59Var;
                    yc2Var.x3(ac2Var.e, ac2Var.f, ac2Var.g, ac2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
