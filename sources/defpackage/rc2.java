package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class rc2 extends re3 {
    public static final i63 V = new i63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final yv1 F;
    public final ch9 G;
    public boolean N;
    public ci9 O;
    public tb2 P;
    public boolean Q;
    public final ule R;
    public lo1 T;
    public wm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public rc2(yv1 yv1Var, ch9 ch9Var, ule uleVar) {
        this.R = uleVar;
        this.F = yv1Var;
        this.G = ch9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(ci9 ci9Var) {
        View view = ci9Var.a;
        if (!(view instanceof pd2)) {
            return false;
        }
        pd2 pd2Var = (pd2) view;
        if (pd2Var.getAdditionalPaddingHeight() <= 0 || pd2Var.getMessageObject() == null || pd2Var.getMessageObject().c4()) {
            return false;
        }
        return true;
    }

    @Override
    public final void B(pe3 pe3Var) {
        View view;
        rc2 rc2Var;
        pe3 pe3Var2;
        ci9 ci9Var = pe3Var.a;
        View view2 = null;
        if (ci9Var == null) {
            view = null;
        } else {
            view = ci9Var.a;
        }
        ci9 ci9Var2 = pe3Var.b;
        if (ci9Var2 != null) {
            view2 = ci9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(pe3Var.a);
            duration.translationX(pe3Var.e - pe3Var.c);
            duration.translationY(pe3Var.f - pe3Var.d);
            rc2Var = this;
            pe3Var2 = pe3Var;
            duration.alpha(0.0f).setListener(new oc2(rc2Var, pe3Var2, duration, view, (byte) 0)).start();
        } else {
            rc2Var = this;
            pe3Var2 = pe3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(pe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new oc2(rc2Var, pe3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(ci9 ci9Var, qe3 qe3Var) {
        S(ci9Var, qe3Var, false);
    }

    @Override
    public final boolean J(pe3 pe3Var, ci9 ci9Var) {
        hle hleVar;
        if (z21.a) {
            ug4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ci9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ci9Var.a;
        if (this.K.contains(view) && (hleVar = (hle) this.U.run()) != null) {
            hleVar.a(view);
        }
        if (pe3Var.b == ci9Var) {
            pe3Var.b = null;
        } else if (pe3Var.a == ci9Var) {
            pe3Var.a = null;
        } else {
            return false;
        }
        X(view);
        d(ci9Var);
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

    public final void S(final defpackage.ci9 r21, defpackage.qe3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.S(ci9, qe3, boolean):void");
    }

    public final void T() {
        hle hleVar;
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
        if (!this.K.isEmpty() && (hleVar = (hle) this.U.run()) != null) {
            ArrayList arrayList2 = hleVar.c;
            if (!hleVar.e) {
                hleVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    gle gleVar = (gle) obj2;
                    Runnable runnable = gleVar.d;
                    if (runnable != null) {
                        hle.b(runnable);
                        gleVar.d = null;
                    }
                }
                arrayList2.clear();
                fle fleVar = hleVar.a;
                if (fleVar != null) {
                    fleVar.g();
                }
                Runnable runnable2 = hleVar.d;
                if (runnable2 != null) {
                    hleVar.d = null;
                    hle.b(runnable2);
                }
            }
        }
    }

    public final void U(xb7 xb7Var) {
        if (xb7Var == null) {
            return;
        }
        ArrayList arrayList = xb7Var.d;
        wb7 wb7Var = xb7Var.m;
        if (arrayList.size() == 0) {
            wb7Var.i = true;
            return;
        }
        if (wb7Var.b == 0 && wb7Var.d == 0 && wb7Var.a == 0 && wb7Var.c == 0) {
            ch9 ch9Var = this.G;
            int childCount = ch9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ch9Var.getChildAt(i);
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    dc7 messageObject = pd2Var.getMessageObject();
                    if (pd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        wb7Var.b = pd2Var.getBackgroundDrawableTop() + pd2Var.getPaddingTop() + pd2Var.getTop();
                        wb7Var.d = pd2Var.getBackgroundDrawableBottom() + pd2Var.getPaddingTop() + pd2Var.getTop();
                        wb7Var.a = pd2Var.getBackgroundDrawableLeft() + pd2Var.getLeft();
                        wb7Var.c = pd2Var.getBackgroundDrawableRight() + pd2Var.getLeft();
                        wb7Var.o = pd2Var.o2();
                        wb7Var.k = pd2Var.Y2();
                        wb7Var.l = pd2Var.X2();
                        wb7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(xb7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof as0;
        ch9 ch9Var = this.G;
        if (z) {
            int measuredHeight = (ch9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((as0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof baf) {
            int measuredHeight2 = (ch9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((baf) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            pd2Var.getTransitionParams().e();
            pd2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof pm1) {
            om1 transitionParams = ((pm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void Y(lo1 lo1Var, wm1 wm1Var) {
        this.T = lo1Var;
        this.U = wm1Var;
    }

    public final boolean Z(View view) {
        ci9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(defpackage.ci9 r4, defpackage.ua9 r5, defpackage.ua9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.a(ci9, ua9, ua9):boolean");
    }

    public final boolean a0(View view) {
        ci9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c(ci9 ci9Var, List list) {
        if (!(ci9Var.a instanceof as0) && !super.c(ci9Var, list)) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(ci9 ci9Var) {
        hle hleVar;
        Animator animator = (Animator) this.J.remove(ci9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ci9Var.a;
        if (this.K.contains(view) && (hleVar = (hle) this.U.run()) != null) {
            hleVar.a(view);
        }
        if (this.A.remove(ci9Var)) {
            view.setVisibility(0);
            d(ci9Var);
        }
        super.f(ci9Var);
        X(view);
    }

    @Override
    public void g() {
        if (z21.a) {
            ug4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xb7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        tb2 tb2Var = this.P;
        if (tb2Var != null) {
            tb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            qe3 qe3Var = (qe3) arrayList2.get(size2);
            X(qe3Var.a.a);
            v(qe3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ci9 ci9Var = (ci9) arrayList3.get(size3);
            X(ci9Var.a);
            d(ci9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ci9 ci9Var2 = (ci9) arrayList4.get(size4);
            X(ci9Var2.a);
            u(ci9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((pe3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                qe3 qe3Var2 = (qe3) arrayList7.get(size7);
                X(qe3Var2.a.a);
                v(qe3Var2.a);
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
                ci9 ci9Var3 = (ci9) arrayList9.get(size9);
                X(ci9Var3.a);
                u(ci9Var3);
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
                I((pe3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            ci9 ci9Var4 = (ci9) arrayList12.remove(size12);
            ci9Var4.a.setVisibility(0);
            X(ci9Var4.a);
            d(ci9Var4);
        }
        E(arrayList12);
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
    public final ua9 l(zh9 zh9Var, ci9 ci9Var, int i, List list) {
        ua9 l = super.l(zh9Var, ci9Var, i, list);
        View view = ci9Var.a;
        if (view instanceof pd2) {
            ?? ua9Var = new ua9((byte) 4);
            ua9Var.b = l.b;
            ua9Var.c = l.c;
            wd2 transitionParams = ((pd2) view).getTransitionParams();
            ua9Var.e = transitionParams.b;
            ua9Var.f = transitionParams.c;
            ua9Var.g = transitionParams.d;
            ua9Var.h = transitionParams.e;
            return ua9Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.m():void");
    }

    @Override
    public final void p(ci9 ci9Var) {
        R(ci9Var);
        View view = ci9Var.a;
        view.setAlpha(0.0f);
        if (V(ci9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof pd2) {
            ((pd2) view).getTransitionParams().i = true;
        }
        this.q.add(ci9Var);
    }

    @Override
    public final boolean q(ci9 ci9Var, ci9 ci9Var2, ua9 ua9Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (ci9Var == ci9Var2) {
            return r(ci9Var, ua9Var, i, i2, i3, i4);
        }
        View view = ci9Var.a;
        if (view instanceof pd2) {
            translationX = ((pd2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ci9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof pd2) {
            ((pd2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ci9Var2.a;
        R(ci9Var2);
        if (view2 instanceof pd2) {
            ((pd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new pe3(ci9Var, ci9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.ci9 r23, defpackage.ua9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.r(ci9, ua9, int, int, int, int):boolean");
    }

    @Override
    public final void s(ci9 ci9Var, ua9 ua9Var) {
        if (z21.a) {
            ug4.b("animate remove");
        }
        super.s(ci9Var, ua9Var);
        View view = ci9Var.a;
        if (ua9Var != null) {
            int i = ua9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - ua9Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof pd2) {
                pd2 pd2Var = (pd2) view;
                if (left != 0) {
                    pd2Var.setAnimationOffsetX(-left);
                }
                if (ua9Var instanceof pc2) {
                    pc2 pc2Var = (pc2) ua9Var;
                    pd2Var.M3(pc2Var.e, pc2Var.f, pc2Var.g, pc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
