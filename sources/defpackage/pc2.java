package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class pc2 extends yd3 {
    public static final j63 V = new j63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final bw1 F;
    public final lc9 G;
    public boolean N;
    public od9 O;
    public nb2 P;
    public boolean Q;
    public final rtb R;
    public xp1 T;
    public gm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public pc2(bw1 bw1Var, lc9 lc9Var, rtb rtbVar) {
        this.R = rtbVar;
        this.F = bw1Var;
        this.G = lc9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(wd3 wd3Var) {
        View view;
        pc2 pc2Var;
        wd3 wd3Var2;
        od9 od9Var = wd3Var.a;
        View view2 = null;
        if (od9Var == null) {
            view = null;
        } else {
            view = od9Var.a;
        }
        od9 od9Var2 = wd3Var.b;
        if (od9Var2 != null) {
            view2 = od9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(wd3Var.a);
            duration.translationX(wd3Var.e - wd3Var.c);
            duration.translationY(wd3Var.f - wd3Var.d);
            pc2Var = this;
            wd3Var2 = wd3Var;
            duration.alpha(0.0f).setListener(new mc2(pc2Var, wd3Var2, duration, view, (byte) 0)).start();
        } else {
            pc2Var = this;
            wd3Var2 = wd3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(wd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new mc2(pc2Var, wd3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(od9 od9Var, xd3 xd3Var) {
        S(od9Var, xd3Var, false);
    }

    @Override
    public final boolean J(wd3 wd3Var, od9 od9Var) {
        etb etbVar;
        if (d21.a) {
            ue4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(od9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = od9Var.a;
        if (this.K.contains(view) && (etbVar = (etb) this.U.run()) != null) {
            etbVar.a(view);
        }
        if (wd3Var.b == od9Var) {
            wd3Var.b = null;
        } else if (wd3Var.a == od9Var) {
            wd3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(od9Var);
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

    public final void S(final defpackage.od9 r21, defpackage.xd3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc2.S(od9, xd3, boolean):void");
    }

    public final void T() {
        etb etbVar;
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
        if (!this.K.isEmpty() && (etbVar = (etb) this.U.run()) != null) {
            ArrayList arrayList2 = etbVar.c;
            if (!etbVar.e) {
                etbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    dtb dtbVar = (dtb) obj2;
                    Runnable runnable = dtbVar.d;
                    if (runnable != null) {
                        etb.b(runnable);
                        dtbVar.d = null;
                    }
                }
                arrayList2.clear();
                ctb ctbVar = etbVar.a;
                if (ctbVar != null) {
                    ctbVar.g();
                }
                Runnable runnable2 = etbVar.d;
                if (runnable2 != null) {
                    etbVar.d = null;
                    etb.b(runnable2);
                }
            }
        }
    }

    public final void U(n87 n87Var) {
        if (n87Var == null) {
            return;
        }
        ArrayList arrayList = n87Var.d;
        m87 m87Var = n87Var.m;
        if (arrayList.size() == 0) {
            m87Var.i = true;
            return;
        }
        if (m87Var.b == 0 && m87Var.d == 0 && m87Var.a == 0 && m87Var.c == 0) {
            lc9 lc9Var = this.G;
            int childCount = lc9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = lc9Var.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    s87 messageObject = ld2Var.getMessageObject();
                    if (ld2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        m87Var.b = ld2Var.getBackgroundDrawableTop() + ld2Var.getPaddingTop() + ld2Var.getTop();
                        m87Var.d = ld2Var.getBackgroundDrawableBottom() + ld2Var.getPaddingTop() + ld2Var.getTop();
                        m87Var.a = ld2Var.getBackgroundDrawableLeft() + ld2Var.getLeft();
                        m87Var.c = ld2Var.getBackgroundDrawableRight() + ld2Var.getLeft();
                        m87Var.o = ld2Var.f2();
                        m87Var.k = ld2Var.L2();
                        m87Var.l = ld2Var.K2();
                        m87Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(n87Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof br0;
        lc9 lc9Var = this.G;
        if (z) {
            int measuredHeight = (lc9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((br0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof fhc) {
            int measuredHeight2 = (lc9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((fhc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.getTransitionParams().e();
            ld2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof em1) {
            dm1 transitionParams = ((em1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(xp1 xp1Var, gm1 gm1Var) {
        this.T = xp1Var;
        this.U = gm1Var;
    }

    public final boolean Y(View view) {
        od9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        od9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(od9 od9Var, v59 v59Var, v59 v59Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(od9Var, v59Var, v59Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((od9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((od9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((od9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(od9 od9Var) {
        etb etbVar;
        Animator animator = (Animator) this.J.remove(od9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = od9Var.a;
        if (this.K.contains(view) && (etbVar = (etb) this.U.run()) != null) {
            etbVar.a(view);
        }
        if (this.A.remove(od9Var)) {
            view.setVisibility(0);
            d(od9Var);
        }
        super.f(od9Var);
        W(view);
    }

    @Override
    public void g() {
        if (d21.a) {
            ue4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((n87) obj).m.p = false;
        }
        arrayList.clear();
        T();
        nb2 nb2Var = this.P;
        if (nb2Var != null) {
            nb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            xd3 xd3Var = (xd3) arrayList2.get(size2);
            W(xd3Var.a.a);
            v(xd3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            od9 od9Var = (od9) arrayList3.get(size3);
            W(od9Var.a);
            d(od9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            od9 od9Var2 = (od9) arrayList4.get(size4);
            W(od9Var2.a);
            u(od9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((wd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                xd3 xd3Var2 = (xd3) arrayList7.get(size7);
                W(xd3Var2.a.a);
                v(xd3Var2.a);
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
                od9 od9Var3 = (od9) arrayList9.get(size9);
                W(od9Var3.a);
                u(od9Var3);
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
                I((wd3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            od9 od9Var4 = (od9) arrayList12.remove(size12);
            od9Var4.a.setVisibility(0);
            W(od9Var4.a);
            d(od9Var4);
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
    public final v59 l(ld9 ld9Var, od9 od9Var, int i, List list) {
        v59 l = super.l(ld9Var, od9Var, i, list);
        View view = od9Var.a;
        if (view instanceof ld2) {
            ?? v59Var = new v59((byte) 4);
            v59Var.b = l.b;
            v59Var.c = l.c;
            sd2 transitionParams = ((ld2) view).getTransitionParams();
            v59Var.e = transitionParams.b;
            v59Var.f = transitionParams.c;
            v59Var.g = transitionParams.d;
            v59Var.h = transitionParams.e;
            return v59Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc2.m():void");
    }

    @Override
    public final void p(od9 od9Var) {
        R(od9Var);
        View view = od9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof ld2) {
            ((ld2) view).getTransitionParams().i = true;
        }
        this.q.add(od9Var);
    }

    @Override
    public final boolean q(od9 od9Var, od9 od9Var2, v59 v59Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (od9Var == od9Var2) {
            return r(od9Var, v59Var, i, i2, i3, i4);
        }
        View view = od9Var.a;
        if (view instanceof ld2) {
            translationX = ((ld2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(od9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof ld2) {
            ((ld2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = od9Var2.a;
        R(od9Var2);
        if (view2 instanceof ld2) {
            ((ld2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new wd3(od9Var, od9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.od9 r23, defpackage.v59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc2.r(od9, v59, int, int, int, int):boolean");
    }

    @Override
    public final void s(od9 od9Var, v59 v59Var) {
        if (d21.a) {
            ue4.b("animate remove");
        }
        super.s(od9Var, v59Var);
        View view = od9Var.a;
        if (v59Var != null) {
            int i = v59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - v59Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof ld2) {
                ld2 ld2Var = (ld2) view;
                if (left != 0) {
                    ld2Var.setAnimationOffsetX(-left);
                }
                if (v59Var instanceof nc2) {
                    nc2 nc2Var = (nc2) v59Var;
                    ld2Var.x3(nc2Var.e, nc2Var.f, nc2Var.g, nc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
