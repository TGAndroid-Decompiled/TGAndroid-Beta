package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class ib2 extends ic3 {
    public static final t43 V = new t43(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final cv1 F;
    public final l99 G;
    public boolean N;
    public na9 O;
    public fa2 P;
    public boolean Q;
    public final kqb R;
    public yo1 T;
    public hl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public ib2(cv1 cv1Var, l99 l99Var, kqb kqbVar) {
        this.R = kqbVar;
        this.F = cv1Var;
        this.G = l99Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(gc3 gc3Var) {
        View view;
        ib2 ib2Var;
        gc3 gc3Var2;
        na9 na9Var = gc3Var.a;
        View view2 = null;
        if (na9Var == null) {
            view = null;
        } else {
            view = na9Var.a;
        }
        na9 na9Var2 = gc3Var.b;
        if (na9Var2 != null) {
            view2 = na9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(gc3Var.a);
            duration.translationX(gc3Var.e - gc3Var.c);
            duration.translationY(gc3Var.f - gc3Var.d);
            ib2Var = this;
            gc3Var2 = gc3Var;
            duration.alpha(0.0f).setListener(new fb2(ib2Var, gc3Var2, duration, view, (byte) 0)).start();
        } else {
            ib2Var = this;
            gc3Var2 = gc3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(gc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new fb2(ib2Var, gc3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(na9 na9Var, hc3 hc3Var) {
        S(na9Var, hc3Var, false);
    }

    @Override
    public final boolean J(gc3 gc3Var, na9 na9Var) {
        xpb xpbVar;
        if (g11.a) {
            yc4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(na9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = na9Var.a;
        if (this.K.contains(view) && (xpbVar = (xpb) this.U.run()) != null) {
            xpbVar.a(view);
        }
        if (gc3Var.b == na9Var) {
            gc3Var.b = null;
        } else if (gc3Var.a == na9Var) {
            gc3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(na9Var);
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

    public final void S(final defpackage.na9 r21, defpackage.hc3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib2.S(na9, hc3, boolean):void");
    }

    public final void T() {
        xpb xpbVar;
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
        if (!this.K.isEmpty() && (xpbVar = (xpb) this.U.run()) != null) {
            ArrayList arrayList2 = xpbVar.c;
            if (!xpbVar.e) {
                xpbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    wpb wpbVar = (wpb) obj2;
                    Runnable runnable = wpbVar.d;
                    if (runnable != null) {
                        xpb.b(runnable);
                        wpbVar.d = null;
                    }
                }
                arrayList2.clear();
                vpb vpbVar = xpbVar.a;
                if (vpbVar != null) {
                    vpbVar.g();
                }
                Runnable runnable2 = xpbVar.d;
                if (runnable2 != null) {
                    xpbVar.d = null;
                    xpb.b(runnable2);
                }
            }
        }
    }

    public final void U(t57 t57Var) {
        if (t57Var == null) {
            return;
        }
        ArrayList arrayList = t57Var.d;
        s57 s57Var = t57Var.m;
        if (arrayList.size() == 0) {
            s57Var.i = true;
            return;
        }
        if (s57Var.b == 0 && s57Var.d == 0 && s57Var.a == 0 && s57Var.c == 0) {
            l99 l99Var = this.G;
            int childCount = l99Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = l99Var.getChildAt(i);
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    y57 messageObject = ec2Var.getMessageObject();
                    if (ec2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        s57Var.b = ec2Var.getBackgroundDrawableTop() + ec2Var.getPaddingTop() + ec2Var.getTop();
                        s57Var.d = ec2Var.getBackgroundDrawableBottom() + ec2Var.getPaddingTop() + ec2Var.getTop();
                        s57Var.a = ec2Var.getBackgroundDrawableLeft() + ec2Var.getLeft();
                        s57Var.c = ec2Var.getBackgroundDrawableRight() + ec2Var.getLeft();
                        s57Var.o = ec2Var.f2();
                        s57Var.k = ec2Var.L2();
                        s57Var.l = ec2Var.K2();
                        s57Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(t57Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof eq0;
        l99 l99Var = this.G;
        if (z) {
            int measuredHeight = (l99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((eq0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof xdc) {
            int measuredHeight2 = (l99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((xdc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            ec2Var.getTransitionParams().e();
            ec2Var.setAnimationOffsetX(0.0f);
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
        na9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        na9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(na9 na9Var, u29 u29Var, u29 u29Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(na9Var, u29Var, u29Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((na9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((na9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((na9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(na9 na9Var) {
        xpb xpbVar;
        Animator animator = (Animator) this.J.remove(na9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = na9Var.a;
        if (this.K.contains(view) && (xpbVar = (xpb) this.U.run()) != null) {
            xpbVar.a(view);
        }
        super.f(na9Var);
        W(view);
    }

    @Override
    public void g() {
        if (g11.a) {
            yc4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t57) obj).m.p = false;
        }
        arrayList.clear();
        T();
        fa2 fa2Var = this.P;
        if (fa2Var != null) {
            fa2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            hc3 hc3Var = (hc3) arrayList2.get(size2);
            W(hc3Var.a.a);
            v(hc3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            na9 na9Var = (na9) arrayList3.get(size3);
            W(na9Var.a);
            d(na9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            na9 na9Var2 = (na9) arrayList4.get(size4);
            W(na9Var2.a);
            u(na9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((gc3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                hc3 hc3Var2 = (hc3) arrayList7.get(size7);
                W(hc3Var2.a.a);
                v(hc3Var2.a);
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
                na9 na9Var3 = (na9) arrayList9.get(size9);
                W(na9Var3.a);
                u(na9Var3);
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
                I((gc3) arrayList11.get(size11));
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
    public final u29 l(ka9 ka9Var, na9 na9Var, int i, List list) {
        u29 l = super.l(ka9Var, na9Var, i, list);
        View view = na9Var.a;
        if (view instanceof ec2) {
            ?? u29Var = new u29((byte) 4);
            u29Var.b = l.b;
            u29Var.c = l.c;
            lc2 transitionParams = ((ec2) view).getTransitionParams();
            u29Var.e = transitionParams.b;
            u29Var.f = transitionParams.c;
            u29Var.g = transitionParams.d;
            u29Var.h = transitionParams.e;
            return u29Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib2.m():void");
    }

    @Override
    public final void p(na9 na9Var) {
        R(na9Var);
        View view = na9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof ec2) {
            ((ec2) view).getTransitionParams().i = true;
        }
        this.q.add(na9Var);
    }

    @Override
    public final boolean q(na9 na9Var, na9 na9Var2, u29 u29Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (na9Var == na9Var2) {
            return r(na9Var, u29Var, i, i2, i3, i4);
        }
        View view = na9Var.a;
        if (view instanceof ec2) {
            translationX = ((ec2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(na9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof ec2) {
            ((ec2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = na9Var2.a;
        R(na9Var2);
        if (view2 instanceof ec2) {
            ((ec2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new gc3(na9Var, na9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.na9 r23, defpackage.u29 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib2.r(na9, u29, int, int, int, int):boolean");
    }

    @Override
    public final void s(na9 na9Var, u29 u29Var) {
        if (g11.a) {
            yc4.b("animate remove");
        }
        super.s(na9Var, u29Var);
        View view = na9Var.a;
        if (u29Var != null) {
            int i = u29Var.c;
            int top = view.getTop();
            int left = view.getLeft() - u29Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof ec2) {
                ec2 ec2Var = (ec2) view;
                if (left != 0) {
                    ec2Var.setAnimationOffsetX(-left);
                }
                if (u29Var instanceof gb2) {
                    gb2 gb2Var = (gb2) u29Var;
                    ec2Var.x3(gb2Var.e, gb2Var.f, gb2Var.g, gb2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
