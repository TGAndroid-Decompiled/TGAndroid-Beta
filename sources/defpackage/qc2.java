package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class qc2 extends qe3 {
    public static final h63 V = new h63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final yv1 F;
    public final kf9 G;
    public boolean N;
    public kg9 O;
    public sb2 P;
    public boolean Q;
    public final wie R;
    public ko1 T;
    public vm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public qc2(yv1 yv1Var, kf9 kf9Var, wie wieVar) {
        this.R = wieVar;
        this.F = yv1Var;
        this.G = kf9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(kg9 kg9Var) {
        View view = kg9Var.a;
        if (!(view instanceof od2)) {
            return false;
        }
        od2 od2Var = (od2) view;
        if (od2Var.getAdditionalPaddingHeight() <= 0 || od2Var.getMessageObject() == null || od2Var.getMessageObject().b4()) {
            return false;
        }
        return true;
    }

    @Override
    public final void B(oe3 oe3Var) {
        View view;
        qc2 qc2Var;
        oe3 oe3Var2;
        kg9 kg9Var = oe3Var.a;
        View view2 = null;
        if (kg9Var == null) {
            view = null;
        } else {
            view = kg9Var.a;
        }
        kg9 kg9Var2 = oe3Var.b;
        if (kg9Var2 != null) {
            view2 = kg9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(oe3Var.a);
            duration.translationX(oe3Var.e - oe3Var.c);
            duration.translationY(oe3Var.f - oe3Var.d);
            qc2Var = this;
            oe3Var2 = oe3Var;
            duration.alpha(0.0f).setListener(new nc2(qc2Var, oe3Var2, duration, view, (byte) 0)).start();
        } else {
            qc2Var = this;
            oe3Var2 = oe3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(oe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new nc2(qc2Var, oe3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(kg9 kg9Var, pe3 pe3Var) {
        S(kg9Var, pe3Var, false);
    }

    @Override
    public final boolean J(oe3 oe3Var, kg9 kg9Var) {
        jie jieVar;
        if (y21.a) {
            tg4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(kg9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = kg9Var.a;
        if (this.K.contains(view) && (jieVar = (jie) this.U.run()) != null) {
            jieVar.a(view);
        }
        if (oe3Var.b == kg9Var) {
            oe3Var.b = null;
        } else if (oe3Var.a == kg9Var) {
            oe3Var.a = null;
        } else {
            return false;
        }
        X(view);
        d(kg9Var);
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

    public final void S(final defpackage.kg9 r21, defpackage.pe3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.S(kg9, pe3, boolean):void");
    }

    public final void T() {
        jie jieVar;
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
        if (!this.K.isEmpty() && (jieVar = (jie) this.U.run()) != null) {
            ArrayList arrayList2 = jieVar.c;
            if (!jieVar.e) {
                jieVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    iie iieVar = (iie) obj2;
                    Runnable runnable = iieVar.d;
                    if (runnable != null) {
                        jie.b(runnable);
                        iieVar.d = null;
                    }
                }
                arrayList2.clear();
                hie hieVar = jieVar.a;
                if (hieVar != null) {
                    hieVar.g();
                }
                Runnable runnable2 = jieVar.d;
                if (runnable2 != null) {
                    jieVar.d = null;
                    jie.b(runnable2);
                }
            }
        }
    }

    public final void U(ra7 ra7Var) {
        if (ra7Var == null) {
            return;
        }
        ArrayList arrayList = ra7Var.d;
        qa7 qa7Var = ra7Var.m;
        if (arrayList.size() == 0) {
            qa7Var.i = true;
            return;
        }
        if (qa7Var.b == 0 && qa7Var.d == 0 && qa7Var.a == 0 && qa7Var.c == 0) {
            kf9 kf9Var = this.G;
            int childCount = kf9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = kf9Var.getChildAt(i);
                if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    xa7 messageObject = od2Var.getMessageObject();
                    if (od2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        qa7Var.b = od2Var.getBackgroundDrawableTop() + od2Var.getPaddingTop() + od2Var.getTop();
                        qa7Var.d = od2Var.getBackgroundDrawableBottom() + od2Var.getPaddingTop() + od2Var.getTop();
                        qa7Var.a = od2Var.getBackgroundDrawableLeft() + od2Var.getLeft();
                        qa7Var.c = od2Var.getBackgroundDrawableRight() + od2Var.getLeft();
                        qa7Var.o = od2Var.m2();
                        qa7Var.k = od2Var.W2();
                        qa7Var.l = od2Var.V2();
                        qa7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ra7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof as0;
        kf9 kf9Var = this.G;
        if (z) {
            int measuredHeight = (kf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((as0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof j6f) {
            int measuredHeight2 = (kf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((j6f) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof od2) {
            od2 od2Var = (od2) view;
            od2Var.getTransitionParams().e();
            od2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof om1) {
            nm1 transitionParams = ((om1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void Y(ko1 ko1Var, vm1 vm1Var) {
        this.T = ko1Var;
        this.U = vm1Var;
    }

    public final boolean Z(View view) {
        kg9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(defpackage.kg9 r4, defpackage.b99 r5, defpackage.b99 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.a(kg9, b99, b99):boolean");
    }

    public final boolean a0(View view) {
        kg9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c(kg9 kg9Var, List list) {
        if (!(kg9Var.a instanceof as0) && !super.c(kg9Var, list)) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(kg9 kg9Var) {
        jie jieVar;
        Animator animator = (Animator) this.J.remove(kg9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = kg9Var.a;
        if (this.K.contains(view) && (jieVar = (jie) this.U.run()) != null) {
            jieVar.a(view);
        }
        if (this.A.remove(kg9Var)) {
            view.setVisibility(0);
            d(kg9Var);
        }
        super.f(kg9Var);
        X(view);
    }

    @Override
    public void g() {
        if (y21.a) {
            tg4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ra7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        sb2 sb2Var = this.P;
        if (sb2Var != null) {
            sb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            pe3 pe3Var = (pe3) arrayList2.get(size2);
            X(pe3Var.a.a);
            v(pe3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            kg9 kg9Var = (kg9) arrayList3.get(size3);
            X(kg9Var.a);
            d(kg9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            kg9 kg9Var2 = (kg9) arrayList4.get(size4);
            X(kg9Var2.a);
            u(kg9Var2);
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
                X(pe3Var2.a.a);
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
                kg9 kg9Var3 = (kg9) arrayList9.get(size9);
                X(kg9Var3.a);
                u(kg9Var3);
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
            kg9 kg9Var4 = (kg9) arrayList12.remove(size12);
            kg9Var4.a.setVisibility(0);
            X(kg9Var4.a);
            d(kg9Var4);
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
    public final b99 l(hg9 hg9Var, kg9 kg9Var, int i, List list) {
        b99 l = super.l(hg9Var, kg9Var, i, list);
        View view = kg9Var.a;
        if (view instanceof od2) {
            ?? b99Var = new b99((byte) 4);
            b99Var.b = l.b;
            b99Var.c = l.c;
            vd2 transitionParams = ((od2) view).getTransitionParams();
            b99Var.e = transitionParams.b;
            b99Var.f = transitionParams.c;
            b99Var.g = transitionParams.d;
            b99Var.h = transitionParams.e;
            return b99Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.m():void");
    }

    @Override
    public final void p(kg9 kg9Var) {
        R(kg9Var);
        View view = kg9Var.a;
        view.setAlpha(0.0f);
        if (V(kg9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof od2) {
            ((od2) view).getTransitionParams().i = true;
        }
        this.q.add(kg9Var);
    }

    @Override
    public final boolean q(kg9 kg9Var, kg9 kg9Var2, b99 b99Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (kg9Var == kg9Var2) {
            return r(kg9Var, b99Var, i, i2, i3, i4);
        }
        View view = kg9Var.a;
        if (view instanceof od2) {
            translationX = ((od2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(kg9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof od2) {
            ((od2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = kg9Var2.a;
        R(kg9Var2);
        if (view2 instanceof od2) {
            ((od2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new oe3(kg9Var, kg9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.kg9 r23, defpackage.b99 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.r(kg9, b99, int, int, int, int):boolean");
    }

    @Override
    public final void s(kg9 kg9Var, b99 b99Var) {
        if (y21.a) {
            tg4.b("animate remove");
        }
        super.s(kg9Var, b99Var);
        View view = kg9Var.a;
        if (b99Var != null) {
            int i = b99Var.c;
            int top = view.getTop();
            int left = view.getLeft() - b99Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof od2) {
                od2 od2Var = (od2) view;
                if (left != 0) {
                    od2Var.setAnimationOffsetX(-left);
                }
                if (b99Var instanceof oc2) {
                    oc2 oc2Var = (oc2) b99Var;
                    od2Var.K3(oc2Var.e, oc2Var.f, oc2Var.g, oc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
