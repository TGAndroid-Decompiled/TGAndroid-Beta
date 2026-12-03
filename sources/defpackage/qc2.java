package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class qc2 extends zd3 {
    public static final k63 V = new k63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final cw1 F;
    public final mc9 G;
    public boolean N;
    public pd9 O;
    public ob2 P;
    public boolean Q;
    public final stb R;
    public do1 T;
    public mm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public qc2(cw1 cw1Var, mc9 mc9Var, stb stbVar) {
        this.R = stbVar;
        this.F = cw1Var;
        this.G = mc9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(xd3 xd3Var) {
        View view;
        qc2 qc2Var;
        xd3 xd3Var2;
        pd9 pd9Var = xd3Var.a;
        View view2 = null;
        if (pd9Var == null) {
            view = null;
        } else {
            view = pd9Var.a;
        }
        pd9 pd9Var2 = xd3Var.b;
        if (pd9Var2 != null) {
            view2 = pd9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(xd3Var.a);
            duration.translationX(xd3Var.e - xd3Var.c);
            duration.translationY(xd3Var.f - xd3Var.d);
            qc2Var = this;
            xd3Var2 = xd3Var;
            duration.alpha(0.0f).setListener(new nc2(qc2Var, xd3Var2, duration, view, (byte) 0)).start();
        } else {
            qc2Var = this;
            xd3Var2 = xd3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(xd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new nc2(qc2Var, xd3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(pd9 pd9Var, yd3 yd3Var) {
        S(pd9Var, yd3Var, false);
    }

    @Override
    public final boolean J(xd3 xd3Var, pd9 pd9Var) {
        ftb ftbVar;
        if (e21.a) {
            ve4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(pd9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pd9Var.a;
        if (this.K.contains(view) && (ftbVar = (ftb) this.U.run()) != null) {
            ftbVar.a(view);
        }
        if (xd3Var.b == pd9Var) {
            xd3Var.b = null;
        } else if (xd3Var.a == pd9Var) {
            xd3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(pd9Var);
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

    public final void S(final defpackage.pd9 r21, defpackage.yd3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.S(pd9, yd3, boolean):void");
    }

    public final void T() {
        ftb ftbVar;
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
        if (!this.K.isEmpty() && (ftbVar = (ftb) this.U.run()) != null) {
            ArrayList arrayList2 = ftbVar.c;
            if (!ftbVar.e) {
                ftbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    etb etbVar = (etb) obj2;
                    Runnable runnable = etbVar.d;
                    if (runnable != null) {
                        ftb.b(runnable);
                        etbVar.d = null;
                    }
                }
                arrayList2.clear();
                dtb dtbVar = ftbVar.a;
                if (dtbVar != null) {
                    dtbVar.g();
                }
                Runnable runnable2 = ftbVar.d;
                if (runnable2 != null) {
                    ftbVar.d = null;
                    ftb.b(runnable2);
                }
            }
        }
    }

    public final void U(p87 p87Var) {
        if (p87Var == null) {
            return;
        }
        ArrayList arrayList = p87Var.d;
        o87 o87Var = p87Var.m;
        if (arrayList.size() == 0) {
            o87Var.i = true;
            return;
        }
        if (o87Var.b == 0 && o87Var.d == 0 && o87Var.a == 0 && o87Var.c == 0) {
            mc9 mc9Var = this.G;
            int childCount = mc9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    u87 messageObject = md2Var.getMessageObject();
                    if (md2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        o87Var.b = md2Var.getBackgroundDrawableTop() + md2Var.getPaddingTop() + md2Var.getTop();
                        o87Var.d = md2Var.getBackgroundDrawableBottom() + md2Var.getPaddingTop() + md2Var.getTop();
                        o87Var.a = md2Var.getBackgroundDrawableLeft() + md2Var.getLeft();
                        o87Var.c = md2Var.getBackgroundDrawableRight() + md2Var.getLeft();
                        o87Var.o = md2Var.f2();
                        o87Var.k = md2Var.L2();
                        o87Var.l = md2Var.K2();
                        o87Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(p87Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof cr0;
        mc9 mc9Var = this.G;
        if (z) {
            int measuredHeight = (mc9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((cr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof ghc) {
            int measuredHeight2 = (mc9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ghc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof md2) {
            md2 md2Var = (md2) view;
            md2Var.getTransitionParams().e();
            md2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof fm1) {
            em1 transitionParams = ((fm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(do1 do1Var, mm1 mm1Var) {
        this.T = do1Var;
        this.U = mm1Var;
    }

    public final boolean Y(View view) {
        pd9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        pd9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(pd9 pd9Var, w59 w59Var, w59 w59Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(pd9Var, w59Var, w59Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((pd9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((pd9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((pd9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(pd9 pd9Var) {
        ftb ftbVar;
        Animator animator = (Animator) this.J.remove(pd9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pd9Var.a;
        if (this.K.contains(view) && (ftbVar = (ftb) this.U.run()) != null) {
            ftbVar.a(view);
        }
        if (this.A.remove(pd9Var)) {
            view.setVisibility(0);
            d(pd9Var);
        }
        super.f(pd9Var);
        W(view);
    }

    @Override
    public void g() {
        if (e21.a) {
            ve4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p87) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ob2 ob2Var = this.P;
        if (ob2Var != null) {
            ob2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            yd3 yd3Var = (yd3) arrayList2.get(size2);
            W(yd3Var.a.a);
            v(yd3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            pd9 pd9Var = (pd9) arrayList3.get(size3);
            W(pd9Var.a);
            d(pd9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            pd9 pd9Var2 = (pd9) arrayList4.get(size4);
            W(pd9Var2.a);
            u(pd9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((xd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                yd3 yd3Var2 = (yd3) arrayList7.get(size7);
                W(yd3Var2.a.a);
                v(yd3Var2.a);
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
                pd9 pd9Var3 = (pd9) arrayList9.get(size9);
                W(pd9Var3.a);
                u(pd9Var3);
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
                I((xd3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            pd9 pd9Var4 = (pd9) arrayList12.remove(size12);
            pd9Var4.a.setVisibility(0);
            W(pd9Var4.a);
            d(pd9Var4);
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
    public final w59 l(md9 md9Var, pd9 pd9Var, int i, List list) {
        w59 l = super.l(md9Var, pd9Var, i, list);
        View view = pd9Var.a;
        if (view instanceof md2) {
            ?? w59Var = new w59((byte) 4);
            w59Var.b = l.b;
            w59Var.c = l.c;
            td2 transitionParams = ((md2) view).getTransitionParams();
            w59Var.e = transitionParams.b;
            w59Var.f = transitionParams.c;
            w59Var.g = transitionParams.d;
            w59Var.h = transitionParams.e;
            return w59Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.m():void");
    }

    @Override
    public final void p(pd9 pd9Var) {
        R(pd9Var);
        View view = pd9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof md2) {
            ((md2) view).getTransitionParams().i = true;
        }
        this.q.add(pd9Var);
    }

    @Override
    public final boolean q(pd9 pd9Var, pd9 pd9Var2, w59 w59Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (pd9Var == pd9Var2) {
            return r(pd9Var, w59Var, i, i2, i3, i4);
        }
        View view = pd9Var.a;
        if (view instanceof md2) {
            translationX = ((md2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(pd9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof md2) {
            ((md2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = pd9Var2.a;
        R(pd9Var2);
        if (view2 instanceof md2) {
            ((md2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new xd3(pd9Var, pd9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.pd9 r23, defpackage.w59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.r(pd9, w59, int, int, int, int):boolean");
    }

    @Override
    public final void s(pd9 pd9Var, w59 w59Var) {
        if (e21.a) {
            ve4.b("animate remove");
        }
        super.s(pd9Var, w59Var);
        View view = pd9Var.a;
        if (w59Var != null) {
            int i = w59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - w59Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof md2) {
                md2 md2Var = (md2) view;
                if (left != 0) {
                    md2Var.setAnimationOffsetX(-left);
                }
                if (w59Var instanceof oc2) {
                    oc2 oc2Var = (oc2) w59Var;
                    md2Var.x3(oc2Var.e, oc2Var.f, oc2Var.g, oc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
