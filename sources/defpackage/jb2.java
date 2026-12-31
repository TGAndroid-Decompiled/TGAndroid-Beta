package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class jb2 extends ad3 {
    public static final t43 V = new t43(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final wu1 F;
    public final rb9 G;
    public boolean N;
    public rc9 O;
    public la2 P;
    public boolean Q;
    public final wue R;
    public qn1 T;
    public dm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public jb2(wu1 wu1Var, rb9 rb9Var, wue wueVar) {
        this.R = wueVar;
        this.F = wu1Var;
        this.G = rb9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(rc9 rc9Var) {
        View view = rc9Var.a;
        if (!(view instanceof hc2)) {
            return false;
        }
        hc2 hc2Var = (hc2) view;
        if (hc2Var.getAdditionalPaddingHeight() <= 0 || hc2Var.getMessageObject() == null || hc2Var.getMessageObject().c4()) {
            return false;
        }
        return true;
    }

    @Override
    public final void B(yc3 yc3Var) {
        View view;
        jb2 jb2Var;
        yc3 yc3Var2;
        rc9 rc9Var = yc3Var.a;
        View view2 = null;
        if (rc9Var == null) {
            view = null;
        } else {
            view = rc9Var.a;
        }
        rc9 rc9Var2 = yc3Var.b;
        if (rc9Var2 != null) {
            view2 = rc9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(yc3Var.a);
            duration.translationX(yc3Var.e - yc3Var.c);
            duration.translationY(yc3Var.f - yc3Var.d);
            jb2Var = this;
            yc3Var2 = yc3Var;
            duration.alpha(0.0f).setListener(new gb2(jb2Var, yc3Var2, duration, view, (byte) 0)).start();
        } else {
            jb2Var = this;
            yc3Var2 = yc3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(yc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new gb2(jb2Var, yc3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(rc9 rc9Var, zc3 zc3Var) {
        S(rc9Var, zc3Var, false);
    }

    @Override
    public final boolean J(yc3 yc3Var, rc9 rc9Var) {
        jue jueVar;
        if (n21.a) {
            qe4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(rc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = rc9Var.a;
        if (this.K.contains(view) && (jueVar = (jue) this.U.run()) != null) {
            jueVar.a(view);
        }
        if (yc3Var.b == rc9Var) {
            yc3Var.b = null;
        } else if (yc3Var.a == rc9Var) {
            yc3Var.a = null;
        } else {
            return false;
        }
        X(view);
        d(rc9Var);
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

    public final void S(final defpackage.rc9 r21, defpackage.zc3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.S(rc9, zc3, boolean):void");
    }

    public final void T() {
        jue jueVar;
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
        if (!this.K.isEmpty() && (jueVar = (jue) this.U.run()) != null) {
            ArrayList arrayList2 = jueVar.c;
            if (!jueVar.e) {
                jueVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    iue iueVar = (iue) obj2;
                    Runnable runnable = iueVar.d;
                    if (runnable != null) {
                        jue.b(runnable);
                        iueVar.d = null;
                    }
                }
                arrayList2.clear();
                hue hueVar = jueVar.a;
                if (hueVar != null) {
                    hueVar.g();
                }
                Runnable runnable2 = jueVar.d;
                if (runnable2 != null) {
                    jueVar.d = null;
                    jue.b(runnable2);
                }
            }
        }
    }

    public final void U(u77 u77Var) {
        if (u77Var == null) {
            return;
        }
        ArrayList arrayList = u77Var.d;
        t77 t77Var = u77Var.m;
        if (arrayList.size() == 0) {
            t77Var.i = true;
            return;
        }
        if (t77Var.b == 0 && t77Var.d == 0 && t77Var.a == 0 && t77Var.c == 0) {
            rb9 rb9Var = this.G;
            int childCount = rb9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = rb9Var.getChildAt(i);
                if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    z77 messageObject = hc2Var.getMessageObject();
                    if (hc2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        t77Var.b = hc2Var.getBackgroundDrawableTop() + hc2Var.getPaddingTop() + hc2Var.getTop();
                        t77Var.d = hc2Var.getBackgroundDrawableBottom() + hc2Var.getPaddingTop() + hc2Var.getTop();
                        t77Var.a = hc2Var.getBackgroundDrawableLeft() + hc2Var.getLeft();
                        t77Var.c = hc2Var.getBackgroundDrawableRight() + hc2Var.getLeft();
                        t77Var.o = hc2Var.o2();
                        t77Var.k = hc2Var.Y2();
                        t77Var.l = hc2Var.X2();
                        t77Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(u77Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof sr0;
        rb9 rb9Var = this.G;
        if (z) {
            int measuredHeight = (rb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((sr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof gif) {
            int measuredHeight2 = (rb9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((gif) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            hc2Var.getTransitionParams().e();
            hc2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof wl1) {
            vl1 transitionParams = ((wl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void Y(qn1 qn1Var, dm1 dm1Var) {
        this.T = qn1Var;
        this.U = dm1Var;
    }

    public final boolean Z(View view) {
        rc9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(defpackage.rc9 r4, defpackage.n59 r5, defpackage.n59 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.a(rc9, n59, n59):boolean");
    }

    public final boolean a0(View view) {
        rc9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c(rc9 rc9Var, List list) {
        if (!(rc9Var.a instanceof sr0) && !super.c(rc9Var, list)) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(rc9 rc9Var) {
        jue jueVar;
        Animator animator = (Animator) this.J.remove(rc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = rc9Var.a;
        if (this.K.contains(view) && (jueVar = (jue) this.U.run()) != null) {
            jueVar.a(view);
        }
        if (this.A.remove(rc9Var)) {
            view.setVisibility(0);
            d(rc9Var);
        }
        super.f(rc9Var);
        X(view);
    }

    @Override
    public void g() {
        if (n21.a) {
            qe4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((u77) obj).m.p = false;
        }
        arrayList.clear();
        T();
        la2 la2Var = this.P;
        if (la2Var != null) {
            la2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            zc3 zc3Var = (zc3) arrayList2.get(size2);
            X(zc3Var.a.a);
            v(zc3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            rc9 rc9Var = (rc9) arrayList3.get(size3);
            X(rc9Var.a);
            d(rc9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            rc9 rc9Var2 = (rc9) arrayList4.get(size4);
            X(rc9Var2.a);
            u(rc9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((yc3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                zc3 zc3Var2 = (zc3) arrayList7.get(size7);
                X(zc3Var2.a.a);
                v(zc3Var2.a);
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
                rc9 rc9Var3 = (rc9) arrayList9.get(size9);
                X(rc9Var3.a);
                u(rc9Var3);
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
                I((yc3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            rc9 rc9Var4 = (rc9) arrayList12.remove(size12);
            rc9Var4.a.setVisibility(0);
            X(rc9Var4.a);
            d(rc9Var4);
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
    public final n59 l(oc9 oc9Var, rc9 rc9Var, int i, List list) {
        n59 l = super.l(oc9Var, rc9Var, i, list);
        View view = rc9Var.a;
        if (view instanceof hc2) {
            ?? n59Var = new n59((byte) 4);
            n59Var.b = l.b;
            n59Var.c = l.c;
            nc2 transitionParams = ((hc2) view).getTransitionParams();
            n59Var.e = transitionParams.b;
            n59Var.f = transitionParams.c;
            n59Var.g = transitionParams.d;
            n59Var.h = transitionParams.e;
            return n59Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.m():void");
    }

    @Override
    public final void p(rc9 rc9Var) {
        R(rc9Var);
        View view = rc9Var.a;
        view.setAlpha(0.0f);
        if (V(rc9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof hc2) {
            ((hc2) view).getTransitionParams().i = true;
        }
        this.q.add(rc9Var);
    }

    @Override
    public final boolean q(rc9 rc9Var, rc9 rc9Var2, n59 n59Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (rc9Var == rc9Var2) {
            return r(rc9Var, n59Var, i, i2, i3, i4);
        }
        View view = rc9Var.a;
        if (view instanceof hc2) {
            translationX = ((hc2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(rc9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof hc2) {
            ((hc2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = rc9Var2.a;
        R(rc9Var2);
        if (view2 instanceof hc2) {
            ((hc2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new yc3(rc9Var, rc9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.rc9 r23, defpackage.n59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.r(rc9, n59, int, int, int, int):boolean");
    }

    @Override
    public final void s(rc9 rc9Var, n59 n59Var) {
        if (n21.a) {
            qe4.b("animate remove");
        }
        super.s(rc9Var, n59Var);
        View view = rc9Var.a;
        if (n59Var != null) {
            int i = n59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - n59Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof hc2) {
                hc2 hc2Var = (hc2) view;
                if (left != 0) {
                    hc2Var.setAnimationOffsetX(-left);
                }
                if (n59Var instanceof hb2) {
                    hb2 hb2Var = (hb2) n59Var;
                    hc2Var.M3(hb2Var.e, hb2Var.f, hb2Var.g, hb2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
