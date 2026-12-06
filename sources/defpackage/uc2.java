package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class uc2 extends ee3 {
    public static final n63 V = new n63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final gw1 F;
    public final ce9 G;
    public boolean N;
    public ef9 O;
    public sb2 P;
    public boolean Q;
    public final nvb R;
    public ho1 T;
    public sm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public uc2(gw1 gw1Var, ce9 ce9Var, nvb nvbVar) {
        this.R = nvbVar;
        this.F = gw1Var;
        this.G = ce9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(ce3 ce3Var) {
        View view;
        uc2 uc2Var;
        ce3 ce3Var2;
        ef9 ef9Var = ce3Var.a;
        View view2 = null;
        if (ef9Var == null) {
            view = null;
        } else {
            view = ef9Var.a;
        }
        ef9 ef9Var2 = ce3Var.b;
        if (ef9Var2 != null) {
            view2 = ef9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(ce3Var.a);
            duration.translationX(ce3Var.e - ce3Var.c);
            duration.translationY(ce3Var.f - ce3Var.d);
            uc2Var = this;
            ce3Var2 = ce3Var;
            duration.alpha(0.0f).setListener(new rc2(uc2Var, ce3Var2, duration, view, (byte) 0)).start();
        } else {
            uc2Var = this;
            ce3Var2 = ce3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(ce3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new rc2(uc2Var, ce3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(ef9 ef9Var, de3 de3Var) {
        S(ef9Var, de3Var, false);
    }

    @Override
    public final boolean J(ce3 ce3Var, ef9 ef9Var) {
        avb avbVar;
        if (j21.a) {
            if4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ef9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ef9Var.a;
        if (this.K.contains(view) && (avbVar = (avb) this.U.run()) != null) {
            avbVar.a(view);
        }
        if (ce3Var.b == ef9Var) {
            ce3Var.b = null;
        } else if (ce3Var.a == ef9Var) {
            ce3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(ef9Var);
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

    public final void S(final defpackage.ef9 r21, defpackage.de3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc2.S(ef9, de3, boolean):void");
    }

    public final void T() {
        avb avbVar;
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
        if (!this.K.isEmpty() && (avbVar = (avb) this.U.run()) != null) {
            ArrayList arrayList2 = avbVar.c;
            if (!avbVar.e) {
                avbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    zub zubVar = (zub) obj2;
                    Runnable runnable = zubVar.d;
                    if (runnable != null) {
                        avb.b(runnable);
                        zubVar.d = null;
                    }
                }
                arrayList2.clear();
                yub yubVar = avbVar.a;
                if (yubVar != null) {
                    yubVar.g();
                }
                Runnable runnable2 = avbVar.d;
                if (runnable2 != null) {
                    avbVar.d = null;
                    avb.b(runnable2);
                }
            }
        }
    }

    public final void U(f97 f97Var) {
        if (f97Var == null) {
            return;
        }
        ArrayList arrayList = f97Var.d;
        e97 e97Var = f97Var.m;
        if (arrayList.size() == 0) {
            e97Var.i = true;
            return;
        }
        if (e97Var.b == 0 && e97Var.d == 0 && e97Var.a == 0 && e97Var.c == 0) {
            ce9 ce9Var = this.G;
            int childCount = ce9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ce9Var.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    k97 messageObject = qd2Var.getMessageObject();
                    if (qd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        e97Var.b = qd2Var.getBackgroundDrawableTop() + qd2Var.getPaddingTop() + qd2Var.getTop();
                        e97Var.d = qd2Var.getBackgroundDrawableBottom() + qd2Var.getPaddingTop() + qd2Var.getTop();
                        e97Var.a = qd2Var.getBackgroundDrawableLeft() + qd2Var.getLeft();
                        e97Var.c = qd2Var.getBackgroundDrawableRight() + qd2Var.getLeft();
                        e97Var.o = qd2Var.e2();
                        e97Var.k = qd2Var.J2();
                        e97Var.l = qd2Var.I2();
                        e97Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(f97Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof hr0;
        ce9 ce9Var = this.G;
        if (z) {
            int measuredHeight = (ce9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((hr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof cjc) {
            int measuredHeight2 = (ce9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((cjc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            qd2Var.getTransitionParams().e();
            qd2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof km1) {
            jm1 transitionParams = ((km1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(ho1 ho1Var, sm1 sm1Var) {
        this.T = ho1Var;
        this.U = sm1Var;
    }

    public final boolean Y(View view) {
        ef9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        ef9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(ef9 ef9Var, n79 n79Var, n79 n79Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(ef9Var, n79Var, n79Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((ef9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((ef9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((ef9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(ef9 ef9Var) {
        avb avbVar;
        Animator animator = (Animator) this.J.remove(ef9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ef9Var.a;
        if (this.K.contains(view) && (avbVar = (avb) this.U.run()) != null) {
            avbVar.a(view);
        }
        if (this.A.remove(ef9Var)) {
            view.setVisibility(0);
            d(ef9Var);
        }
        super.f(ef9Var);
        W(view);
    }

    @Override
    public void g() {
        if (j21.a) {
            if4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((f97) obj).m.p = false;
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
            de3 de3Var = (de3) arrayList2.get(size2);
            W(de3Var.a.a);
            v(de3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ef9 ef9Var = (ef9) arrayList3.get(size3);
            W(ef9Var.a);
            d(ef9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ef9 ef9Var2 = (ef9) arrayList4.get(size4);
            W(ef9Var2.a);
            u(ef9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((ce3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                de3 de3Var2 = (de3) arrayList7.get(size7);
                W(de3Var2.a.a);
                v(de3Var2.a);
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
                ef9 ef9Var3 = (ef9) arrayList9.get(size9);
                W(ef9Var3.a);
                u(ef9Var3);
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
                I((ce3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            ef9 ef9Var4 = (ef9) arrayList12.remove(size12);
            ef9Var4.a.setVisibility(0);
            W(ef9Var4.a);
            d(ef9Var4);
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
    public final n79 l(bf9 bf9Var, ef9 ef9Var, int i, List list) {
        n79 l = super.l(bf9Var, ef9Var, i, list);
        View view = ef9Var.a;
        if (view instanceof qd2) {
            ?? n79Var = new n79((byte) 4);
            n79Var.b = l.b;
            n79Var.c = l.c;
            xd2 transitionParams = ((qd2) view).getTransitionParams();
            n79Var.e = transitionParams.b;
            n79Var.f = transitionParams.c;
            n79Var.g = transitionParams.d;
            n79Var.h = transitionParams.e;
            return n79Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc2.m():void");
    }

    @Override
    public final void p(ef9 ef9Var) {
        R(ef9Var);
        View view = ef9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof qd2) {
            ((qd2) view).getTransitionParams().i = true;
        }
        this.q.add(ef9Var);
    }

    @Override
    public final boolean q(ef9 ef9Var, ef9 ef9Var2, n79 n79Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (ef9Var == ef9Var2) {
            return r(ef9Var, n79Var, i, i2, i3, i4);
        }
        View view = ef9Var.a;
        if (view instanceof qd2) {
            translationX = ((qd2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ef9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof qd2) {
            ((qd2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ef9Var2.a;
        R(ef9Var2);
        if (view2 instanceof qd2) {
            ((qd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new ce3(ef9Var, ef9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.ef9 r23, defpackage.n79 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc2.r(ef9, n79, int, int, int, int):boolean");
    }

    @Override
    public final void s(ef9 ef9Var, n79 n79Var) {
        if (j21.a) {
            if4.b("animate remove");
        }
        super.s(ef9Var, n79Var);
        View view = ef9Var.a;
        if (n79Var != null) {
            int i = n79Var.c;
            int top = view.getTop();
            int left = view.getLeft() - n79Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof qd2) {
                qd2 qd2Var = (qd2) view;
                if (left != 0) {
                    qd2Var.setAnimationOffsetX(-left);
                }
                if (n79Var instanceof sc2) {
                    sc2 sc2Var = (sc2) n79Var;
                    qd2Var.u3(sc2Var.e, sc2Var.f, sc2Var.g, sc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
