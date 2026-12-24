package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class bd2 extends qe3 {
    public static final a73 V = new a73(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final zv1 F;
    public final bi9 G;
    public boolean N;
    public cj9 O;
    public yb2 P;
    public boolean Q;
    public final k0c R;
    public eo1 T;
    public pm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public bd2(zv1 zv1Var, bi9 bi9Var, k0c k0cVar) {
        this.R = k0cVar;
        this.F = zv1Var;
        this.G = bi9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(oe3 oe3Var) {
        View view;
        bd2 bd2Var;
        oe3 oe3Var2;
        cj9 cj9Var = oe3Var.a;
        View view2 = null;
        if (cj9Var == null) {
            view = null;
        } else {
            view = cj9Var.a;
        }
        cj9 cj9Var2 = oe3Var.b;
        if (cj9Var2 != null) {
            view2 = cj9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(oe3Var.a);
            duration.translationX(oe3Var.e - oe3Var.c);
            duration.translationY(oe3Var.f - oe3Var.d);
            bd2Var = this;
            oe3Var2 = oe3Var;
            duration.alpha(0.0f).setListener(new yc2(bd2Var, oe3Var2, duration, view, (byte) 0)).start();
        } else {
            bd2Var = this;
            oe3Var2 = oe3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(oe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new yc2(bd2Var, oe3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(cj9 cj9Var, pe3 pe3Var) {
        S(cj9Var, pe3Var, false);
    }

    @Override
    public final boolean J(oe3 oe3Var, cj9 cj9Var) {
        wzb wzbVar;
        if (l21.a) {
            zf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(cj9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = cj9Var.a;
        if (this.K.contains(view) && (wzbVar = (wzb) this.U.run()) != null) {
            wzbVar.a(view);
        }
        if (oe3Var.b == cj9Var) {
            oe3Var.b = null;
        } else if (oe3Var.a == cj9Var) {
            oe3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(cj9Var);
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

    public final void S(final defpackage.cj9 r21, defpackage.pe3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.S(cj9, pe3, boolean):void");
    }

    public final void T() {
        wzb wzbVar;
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
        if (!this.K.isEmpty() && (wzbVar = (wzb) this.U.run()) != null) {
            ArrayList arrayList2 = wzbVar.c;
            if (!wzbVar.e) {
                wzbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    vzb vzbVar = (vzb) obj2;
                    Runnable runnable = vzbVar.d;
                    if (runnable != null) {
                        wzb.b(runnable);
                        vzbVar.d = null;
                    }
                }
                arrayList2.clear();
                uzb uzbVar = wzbVar.a;
                if (uzbVar != null) {
                    uzbVar.g();
                }
                Runnable runnable2 = wzbVar.d;
                if (runnable2 != null) {
                    wzbVar.d = null;
                    wzb.b(runnable2);
                }
            }
        }
    }

    public final void U(ac7 ac7Var) {
        if (ac7Var == null) {
            return;
        }
        ArrayList arrayList = ac7Var.d;
        zb7 zb7Var = ac7Var.m;
        if (arrayList.size() == 0) {
            zb7Var.i = true;
            return;
        }
        if (zb7Var.b == 0 && zb7Var.d == 0 && zb7Var.a == 0 && zb7Var.c == 0) {
            bi9 bi9Var = this.G;
            int childCount = bi9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = bi9Var.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (yd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        zb7Var.b = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        zb7Var.d = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        zb7Var.a = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                        zb7Var.c = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                        zb7Var.o = yd2Var.l2();
                        zb7Var.k = yd2Var.V2();
                        zb7Var.l = yd2Var.U2();
                        zb7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ac7Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof lr0;
        bi9 bi9Var = this.G;
        if (z) {
            int measuredHeight = (bi9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((lr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof hoc) {
            int measuredHeight2 = (bi9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((hoc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getTransitionParams().e();
            yd2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof im1) {
            hm1 transitionParams = ((im1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(eo1 eo1Var, pm1 pm1Var) {
        this.T = eo1Var;
        this.U = pm1Var;
    }

    public final boolean Y(View view) {
        cj9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        cj9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(cj9 cj9Var, mb9 mb9Var, mb9 mb9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(cj9Var, mb9Var, mb9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((cj9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((cj9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((cj9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(cj9 cj9Var) {
        wzb wzbVar;
        Animator animator = (Animator) this.J.remove(cj9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = cj9Var.a;
        if (this.K.contains(view) && (wzbVar = (wzb) this.U.run()) != null) {
            wzbVar.a(view);
        }
        if (this.A.remove(cj9Var)) {
            view.setVisibility(0);
            d(cj9Var);
        }
        super.f(cj9Var);
        W(view);
    }

    @Override
    public void g() {
        if (l21.a) {
            zf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ac7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        yb2 yb2Var = this.P;
        if (yb2Var != null) {
            yb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            pe3 pe3Var = (pe3) arrayList2.get(size2);
            W(pe3Var.a.a);
            v(pe3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            cj9 cj9Var = (cj9) arrayList3.get(size3);
            W(cj9Var.a);
            d(cj9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            cj9 cj9Var2 = (cj9) arrayList4.get(size4);
            W(cj9Var2.a);
            u(cj9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((oe3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                pe3 pe3Var2 = (pe3) arrayList7.get(size7);
                W(pe3Var2.a.a);
                v(pe3Var2.a);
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
                cj9 cj9Var3 = (cj9) arrayList9.get(size9);
                W(cj9Var3.a);
                u(cj9Var3);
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
                I((oe3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            cj9 cj9Var4 = (cj9) arrayList12.remove(size12);
            cj9Var4.a.setVisibility(0);
            W(cj9Var4.a);
            d(cj9Var4);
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
    public final mb9 l(zi9 zi9Var, cj9 cj9Var, int i, List list) {
        mb9 l = super.l(zi9Var, cj9Var, i, list);
        View view = cj9Var.a;
        if (view instanceof yd2) {
            ?? mb9Var = new mb9((byte) 4);
            mb9Var.b = l.b;
            mb9Var.c = l.c;
            fe2 transitionParams = ((yd2) view).getTransitionParams();
            mb9Var.e = transitionParams.b;
            mb9Var.f = transitionParams.c;
            mb9Var.g = transitionParams.d;
            mb9Var.h = transitionParams.e;
            return mb9Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.m():void");
    }

    @Override
    public final void p(cj9 cj9Var) {
        R(cj9Var);
        View view = cj9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof yd2) {
            ((yd2) view).getTransitionParams().i = true;
        }
        this.q.add(cj9Var);
    }

    @Override
    public final boolean q(cj9 cj9Var, cj9 cj9Var2, mb9 mb9Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (cj9Var == cj9Var2) {
            return r(cj9Var, mb9Var, i, i2, i3, i4);
        }
        View view = cj9Var.a;
        if (view instanceof yd2) {
            translationX = ((yd2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(cj9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof yd2) {
            ((yd2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = cj9Var2.a;
        R(cj9Var2);
        if (view2 instanceof yd2) {
            ((yd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new oe3(cj9Var, cj9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.cj9 r23, defpackage.mb9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.r(cj9, mb9, int, int, int, int):boolean");
    }

    @Override
    public final void s(cj9 cj9Var, mb9 mb9Var) {
        if (l21.a) {
            zf4.b("animate remove");
        }
        super.s(cj9Var, mb9Var);
        View view = cj9Var.a;
        if (mb9Var != null) {
            int i = mb9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - mb9Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof yd2) {
                yd2 yd2Var = (yd2) view;
                if (left != 0) {
                    yd2Var.setAnimationOffsetX(-left);
                }
                if (mb9Var instanceof zc2) {
                    zc2 zc2Var = (zc2) mb9Var;
                    yd2Var.I3(zc2Var.e, zc2Var.f, zc2Var.g, zc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
