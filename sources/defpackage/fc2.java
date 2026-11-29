package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class fc2 extends hd3 {
    public static final r53 V = new r53(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final zv1 F;
    public final u99 G;
    public boolean N;
    public xa9 O;
    public cb2 P;
    public boolean Q;
    public final wqb R;
    public wp1 T;
    public fm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public fc2(zv1 zv1Var, u99 u99Var, wqb wqbVar) {
        this.R = wqbVar;
        this.F = zv1Var;
        this.G = u99Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(fd3 fd3Var) {
        View view;
        fc2 fc2Var;
        fd3 fd3Var2;
        xa9 xa9Var = fd3Var.a;
        View view2 = null;
        if (xa9Var == null) {
            view = null;
        } else {
            view = xa9Var.a;
        }
        xa9 xa9Var2 = fd3Var.b;
        if (xa9Var2 != null) {
            view2 = xa9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(fd3Var.a);
            duration.translationX(fd3Var.e - fd3Var.c);
            duration.translationY(fd3Var.f - fd3Var.d);
            fc2Var = this;
            fd3Var2 = fd3Var;
            duration.alpha(0.0f).setListener(new cc2(fc2Var, fd3Var2, duration, view, (byte) 0)).start();
        } else {
            fc2Var = this;
            fd3Var2 = fd3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(fd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new cc2(fc2Var, fd3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(xa9 xa9Var, gd3 gd3Var) {
        S(xa9Var, gd3Var, false);
    }

    @Override
    public final boolean J(fd3 fd3Var, xa9 xa9Var) {
        iqb iqbVar;
        if (f21.a) {
            fd4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(xa9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = xa9Var.a;
        if (this.K.contains(view) && (iqbVar = (iqb) this.U.run()) != null) {
            iqbVar.a(view);
        }
        if (fd3Var.b == xa9Var) {
            fd3Var.b = null;
        } else if (fd3Var.a == xa9Var) {
            fd3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(xa9Var);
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

    public final void S(final defpackage.xa9 r21, defpackage.gd3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.S(xa9, gd3, boolean):void");
    }

    public final void T() {
        iqb iqbVar;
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
        if (!this.K.isEmpty() && (iqbVar = (iqb) this.U.run()) != null) {
            ArrayList arrayList2 = iqbVar.c;
            if (!iqbVar.e) {
                iqbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    hqb hqbVar = (hqb) obj2;
                    Runnable runnable = hqbVar.d;
                    if (runnable != null) {
                        iqb.b(runnable);
                        hqbVar.d = null;
                    }
                }
                arrayList2.clear();
                gqb gqbVar = iqbVar.a;
                if (gqbVar != null) {
                    gqbVar.g();
                }
                Runnable runnable2 = iqbVar.d;
                if (runnable2 != null) {
                    iqbVar.d = null;
                    iqb.b(runnable2);
                }
            }
        }
    }

    public final void U(n67 n67Var) {
        if (n67Var == null) {
            return;
        }
        ArrayList arrayList = n67Var.d;
        m67 m67Var = n67Var.m;
        if (arrayList.size() == 0) {
            m67Var.i = true;
            return;
        }
        if (m67Var.b == 0 && m67Var.d == 0 && m67Var.a == 0 && m67Var.c == 0) {
            u99 u99Var = this.G;
            int childCount = u99Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = u99Var.getChildAt(i);
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    s67 messageObject = bd2Var.getMessageObject();
                    if (bd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        m67Var.b = bd2Var.getBackgroundDrawableTop() + bd2Var.getPaddingTop() + bd2Var.getTop();
                        m67Var.d = bd2Var.getBackgroundDrawableBottom() + bd2Var.getPaddingTop() + bd2Var.getTop();
                        m67Var.a = bd2Var.getBackgroundDrawableLeft() + bd2Var.getLeft();
                        m67Var.c = bd2Var.getBackgroundDrawableRight() + bd2Var.getLeft();
                        m67Var.o = bd2Var.f2();
                        m67Var.k = bd2Var.L2();
                        m67Var.l = bd2Var.K2();
                        m67Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(n67Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof er0;
        u99 u99Var = this.G;
        if (z) {
            int measuredHeight = (u99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((er0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof iec) {
            int measuredHeight2 = (u99Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((iec) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            bd2Var.getTransitionParams().e();
            bd2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof dm1) {
            cm1 transitionParams = ((dm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(wp1 wp1Var, fm1 fm1Var) {
        this.T = wp1Var;
        this.U = fm1Var;
    }

    public final boolean Y(View view) {
        xa9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        xa9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(xa9 xa9Var, b39 b39Var, b39 b39Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(xa9Var, b39Var, b39Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((xa9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((xa9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((xa9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(xa9 xa9Var) {
        iqb iqbVar;
        Animator animator = (Animator) this.J.remove(xa9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = xa9Var.a;
        if (this.K.contains(view) && (iqbVar = (iqb) this.U.run()) != null) {
            iqbVar.a(view);
        }
        super.f(xa9Var);
        W(view);
    }

    @Override
    public void g() {
        if (f21.a) {
            fd4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((n67) obj).m.p = false;
        }
        arrayList.clear();
        T();
        cb2 cb2Var = this.P;
        if (cb2Var != null) {
            cb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            gd3 gd3Var = (gd3) arrayList2.get(size2);
            W(gd3Var.a.a);
            v(gd3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            xa9 xa9Var = (xa9) arrayList3.get(size3);
            W(xa9Var.a);
            d(xa9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            xa9 xa9Var2 = (xa9) arrayList4.get(size4);
            W(xa9Var2.a);
            u(xa9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((fd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                gd3 gd3Var2 = (gd3) arrayList7.get(size7);
                W(gd3Var2.a.a);
                v(gd3Var2.a);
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
                xa9 xa9Var3 = (xa9) arrayList9.get(size9);
                W(xa9Var3.a);
                u(xa9Var3);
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
                I((fd3) arrayList11.get(size11));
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
    public final b39 l(ua9 ua9Var, xa9 xa9Var, int i, List list) {
        b39 l = super.l(ua9Var, xa9Var, i, list);
        View view = xa9Var.a;
        if (view instanceof bd2) {
            ?? b39Var = new b39((byte) 4);
            b39Var.b = l.b;
            b39Var.c = l.c;
            id2 transitionParams = ((bd2) view).getTransitionParams();
            b39Var.e = transitionParams.b;
            b39Var.f = transitionParams.c;
            b39Var.g = transitionParams.d;
            b39Var.h = transitionParams.e;
            return b39Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.m():void");
    }

    @Override
    public final void p(xa9 xa9Var) {
        R(xa9Var);
        View view = xa9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof bd2) {
            ((bd2) view).getTransitionParams().i = true;
        }
        this.q.add(xa9Var);
    }

    @Override
    public final boolean q(xa9 xa9Var, xa9 xa9Var2, b39 b39Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (xa9Var == xa9Var2) {
            return r(xa9Var, b39Var, i, i2, i3, i4);
        }
        View view = xa9Var.a;
        if (view instanceof bd2) {
            translationX = ((bd2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(xa9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof bd2) {
            ((bd2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = xa9Var2.a;
        R(xa9Var2);
        if (view2 instanceof bd2) {
            ((bd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new fd3(xa9Var, xa9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.xa9 r23, defpackage.b39 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.r(xa9, b39, int, int, int, int):boolean");
    }

    @Override
    public final void s(xa9 xa9Var, b39 b39Var) {
        if (f21.a) {
            fd4.b("animate remove");
        }
        super.s(xa9Var, b39Var);
        View view = xa9Var.a;
        if (b39Var != null) {
            int i = b39Var.c;
            int top = view.getTop();
            int left = view.getLeft() - b39Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof bd2) {
                bd2 bd2Var = (bd2) view;
                if (left != 0) {
                    bd2Var.setAnimationOffsetX(-left);
                }
                if (b39Var instanceof dc2) {
                    dc2 dc2Var = (dc2) b39Var;
                    bd2Var.x3(dc2Var.e, dc2Var.f, dc2Var.g, dc2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
