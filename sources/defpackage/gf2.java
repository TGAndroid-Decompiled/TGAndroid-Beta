package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class gf2 extends th3 {
    public static final m93 V = new m93(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final yx1 F;
    public final uo9 G;
    public boolean N;
    public vp9 O;
    public de2 P;
    public boolean Q;
    public final h8c R;
    public bq1 T;
    public mo1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public gf2(yx1 yx1Var, uo9 uo9Var, h8c h8cVar) {
        this.R = h8cVar;
        this.F = yx1Var;
        this.G = uo9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(vp9 vp9Var) {
        View view = vp9Var.a;
        if (!(view instanceof eg2)) {
            return false;
        }
        eg2 eg2Var = (eg2) view;
        if (eg2Var.getAdditionalPaddingHeight() <= 0 || eg2Var.getMessageObject() == null || eg2Var.getMessageObject().a4()) {
            return false;
        }
        return true;
    }

    @Override
    public final void B(rh3 rh3Var) {
        View view;
        gf2 gf2Var;
        rh3 rh3Var2;
        vp9 vp9Var = rh3Var.a;
        View view2 = null;
        if (vp9Var == null) {
            view = null;
        } else {
            view = vp9Var.a;
        }
        vp9 vp9Var2 = rh3Var.b;
        if (vp9Var2 != null) {
            view2 = vp9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(rh3Var.a);
            duration.translationX(rh3Var.e - rh3Var.c);
            duration.translationY(rh3Var.f - rh3Var.d);
            gf2Var = this;
            rh3Var2 = rh3Var;
            duration.alpha(0.0f).setListener(new df2(gf2Var, rh3Var2, duration, view, (byte) 0)).start();
        } else {
            gf2Var = this;
            rh3Var2 = rh3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(rh3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new df2(gf2Var, rh3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(vp9 vp9Var, sh3 sh3Var) {
        S(vp9Var, sh3Var, false);
    }

    @Override
    public final boolean J(rh3 rh3Var, vp9 vp9Var) {
        t7c t7cVar;
        if (g41.a) {
            tk4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(vp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vp9Var.a;
        if (this.K.contains(view) && (t7cVar = (t7c) this.U.run()) != null) {
            t7cVar.a(view);
        }
        if (rh3Var.b == vp9Var) {
            rh3Var.b = null;
        } else if (rh3Var.a == vp9Var) {
            rh3Var.a = null;
        } else {
            return false;
        }
        X(view);
        d(vp9Var);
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

    public final void S(final defpackage.vp9 r21, defpackage.sh3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.S(vp9, sh3, boolean):void");
    }

    public final void T() {
        t7c t7cVar;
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
        if (!this.K.isEmpty() && (t7cVar = (t7c) this.U.run()) != null) {
            ArrayList arrayList2 = t7cVar.c;
            if (!t7cVar.e) {
                t7cVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    s7c s7cVar = (s7c) obj2;
                    Runnable runnable = s7cVar.d;
                    if (runnable != null) {
                        t7c.b(runnable);
                        s7cVar.d = null;
                    }
                }
                arrayList2.clear();
                r7c r7cVar = t7cVar.a;
                if (r7cVar != null) {
                    r7cVar.g();
                }
                Runnable runnable2 = t7cVar.d;
                if (runnable2 != null) {
                    t7cVar.d = null;
                    t7c.b(runnable2);
                }
            }
        }
    }

    public final void U(ai7 ai7Var) {
        if (ai7Var == null) {
            return;
        }
        ArrayList arrayList = ai7Var.d;
        zh7 zh7Var = ai7Var.m;
        if (arrayList.size() == 0) {
            zh7Var.i = true;
            return;
        }
        if (zh7Var.b == 0 && zh7Var.d == 0 && zh7Var.a == 0 && zh7Var.c == 0) {
            uo9 uo9Var = this.G;
            int childCount = uo9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = uo9Var.getChildAt(i);
                if (childAt instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt;
                    fi7 messageObject = eg2Var.getMessageObject();
                    if (eg2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        zh7Var.b = eg2Var.getBackgroundDrawableTop() + eg2Var.getPaddingTop() + eg2Var.getTop();
                        zh7Var.d = eg2Var.getBackgroundDrawableBottom() + eg2Var.getPaddingTop() + eg2Var.getTop();
                        zh7Var.a = eg2Var.getBackgroundDrawableLeft() + eg2Var.getLeft();
                        zh7Var.c = eg2Var.getBackgroundDrawableRight() + eg2Var.getLeft();
                        zh7Var.o = eg2Var.l2();
                        zh7Var.k = eg2Var.V2();
                        zh7Var.l = eg2Var.U2();
                        zh7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ai7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof dt0;
        uo9 uo9Var = this.G;
        if (z) {
            int measuredHeight = (uo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((dt0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof pwc) {
            int measuredHeight2 = (uo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((pwc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            eg2Var.getTransitionParams().e();
            eg2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof fo1) {
            eo1 transitionParams = ((fo1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void Y(bq1 bq1Var, mo1 mo1Var) {
        this.T = bq1Var;
        this.U = mo1Var;
    }

    public final boolean Z(View view) {
        vp9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(defpackage.vp9 r4, defpackage.gi9 r5, defpackage.gi9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.a(vp9, gi9, gi9):boolean");
    }

    public final boolean a0(View view) {
        vp9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f(vp9 vp9Var) {
        t7c t7cVar;
        Animator animator = (Animator) this.J.remove(vp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vp9Var.a;
        if (this.K.contains(view) && (t7cVar = (t7c) this.U.run()) != null) {
            t7cVar.a(view);
        }
        if (this.A.remove(vp9Var)) {
            view.setVisibility(0);
            d(vp9Var);
        }
        super.f(vp9Var);
        X(view);
    }

    @Override
    public void g() {
        if (g41.a) {
            tk4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ai7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        de2 de2Var = this.P;
        if (de2Var != null) {
            de2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            sh3 sh3Var = (sh3) arrayList2.get(size2);
            X(sh3Var.a.a);
            v(sh3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            vp9 vp9Var = (vp9) arrayList3.get(size3);
            X(vp9Var.a);
            d(vp9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            vp9 vp9Var2 = (vp9) arrayList4.get(size4);
            X(vp9Var2.a);
            u(vp9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((rh3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                sh3 sh3Var2 = (sh3) arrayList7.get(size7);
                X(sh3Var2.a.a);
                v(sh3Var2.a);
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
                vp9 vp9Var3 = (vp9) arrayList9.get(size9);
                X(vp9Var3.a);
                u(vp9Var3);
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
                I((rh3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            vp9 vp9Var4 = (vp9) arrayList12.remove(size12);
            vp9Var4.a.setVisibility(0);
            X(vp9Var4.a);
            d(vp9Var4);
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
    public final gi9 l(sp9 sp9Var, vp9 vp9Var, int i, List list) {
        gi9 l = super.l(sp9Var, vp9Var, i, list);
        View view = vp9Var.a;
        if (view instanceof eg2) {
            ?? gi9Var = new gi9((byte) 4);
            gi9Var.b = l.b;
            gi9Var.c = l.c;
            lg2 transitionParams = ((eg2) view).getTransitionParams();
            gi9Var.e = transitionParams.b;
            gi9Var.f = transitionParams.c;
            gi9Var.g = transitionParams.d;
            gi9Var.h = transitionParams.e;
            return gi9Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.m():void");
    }

    @Override
    public final void p(vp9 vp9Var) {
        R(vp9Var);
        View view = vp9Var.a;
        view.setAlpha(0.0f);
        if (V(vp9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof eg2) {
            ((eg2) view).getTransitionParams().i = true;
        }
        this.q.add(vp9Var);
    }

    @Override
    public final boolean q(vp9 vp9Var, vp9 vp9Var2, gi9 gi9Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (vp9Var == vp9Var2) {
            return r(vp9Var, gi9Var, i, i2, i3, i4);
        }
        View view = vp9Var.a;
        if (view instanceof eg2) {
            translationX = ((eg2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(vp9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof eg2) {
            ((eg2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = vp9Var2.a;
        R(vp9Var2);
        if (view2 instanceof eg2) {
            ((eg2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new rh3(vp9Var, vp9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.vp9 r23, defpackage.gi9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.r(vp9, gi9, int, int, int, int):boolean");
    }

    @Override
    public final void s(vp9 vp9Var, gi9 gi9Var) {
        if (g41.a) {
            tk4.b("animate remove");
        }
        super.s(vp9Var, gi9Var);
        View view = vp9Var.a;
        if (gi9Var != null) {
            int i = gi9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - gi9Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof eg2) {
                eg2 eg2Var = (eg2) view;
                if (left != 0) {
                    eg2Var.setAnimationOffsetX(-left);
                }
                if (gi9Var instanceof ef2) {
                    ef2 ef2Var = (ef2) gi9Var;
                    eg2Var.J3(ef2Var.e, ef2Var.f, ef2Var.g, ef2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
