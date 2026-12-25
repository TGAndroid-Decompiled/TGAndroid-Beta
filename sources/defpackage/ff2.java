package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class ff2 extends rh3 {
    public static final k93 V = new k93(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final wx1 F;
    public final un9 G;
    public boolean N;
    public vo9 O;
    public ce2 P;
    public boolean Q;
    public final z6c R;
    public zp1 T;
    public ko1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public ff2(wx1 wx1Var, un9 un9Var, z6c z6cVar) {
        this.R = z6cVar;
        this.F = wx1Var;
        this.G = un9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(vo9 vo9Var) {
        View view = vo9Var.a;
        if (!(view instanceof dg2)) {
            return false;
        }
        dg2 dg2Var = (dg2) view;
        if (dg2Var.getAdditionalPaddingHeight() <= 0 || dg2Var.getMessageObject() == null || dg2Var.getMessageObject().a4()) {
            return false;
        }
        return true;
    }

    @Override
    public final void B(ph3 ph3Var) {
        View view;
        ff2 ff2Var;
        ph3 ph3Var2;
        vo9 vo9Var = ph3Var.a;
        View view2 = null;
        if (vo9Var == null) {
            view = null;
        } else {
            view = vo9Var.a;
        }
        vo9 vo9Var2 = ph3Var.b;
        if (vo9Var2 != null) {
            view2 = vo9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(ph3Var.a);
            duration.translationX(ph3Var.e - ph3Var.c);
            duration.translationY(ph3Var.f - ph3Var.d);
            ff2Var = this;
            ph3Var2 = ph3Var;
            duration.alpha(0.0f).setListener(new cf2(ff2Var, ph3Var2, duration, view, (byte) 0)).start();
        } else {
            ff2Var = this;
            ph3Var2 = ph3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(ph3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new cf2(ff2Var, ph3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(vo9 vo9Var, qh3 qh3Var) {
        S(vo9Var, qh3Var, false);
    }

    @Override
    public final boolean J(ph3 ph3Var, vo9 vo9Var) {
        m6c m6cVar;
        if (e41.a) {
            rk4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(vo9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vo9Var.a;
        if (this.K.contains(view) && (m6cVar = (m6c) this.U.run()) != null) {
            m6cVar.a(view);
        }
        if (ph3Var.b == vo9Var) {
            ph3Var.b = null;
        } else if (ph3Var.a == vo9Var) {
            ph3Var.a = null;
        } else {
            return false;
        }
        X(view);
        d(vo9Var);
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

    public final void S(final defpackage.vo9 r21, defpackage.qh3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff2.S(vo9, qh3, boolean):void");
    }

    public final void T() {
        m6c m6cVar;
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
        if (!this.K.isEmpty() && (m6cVar = (m6c) this.U.run()) != null) {
            ArrayList arrayList2 = m6cVar.c;
            if (!m6cVar.e) {
                m6cVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    l6c l6cVar = (l6c) obj2;
                    Runnable runnable = l6cVar.d;
                    if (runnable != null) {
                        m6c.b(runnable);
                        l6cVar.d = null;
                    }
                }
                arrayList2.clear();
                k6c k6cVar = m6cVar.a;
                if (k6cVar != null) {
                    k6cVar.g();
                }
                Runnable runnable2 = m6cVar.d;
                if (runnable2 != null) {
                    m6cVar.d = null;
                    m6c.b(runnable2);
                }
            }
        }
    }

    public final void U(lh7 lh7Var) {
        if (lh7Var == null) {
            return;
        }
        ArrayList arrayList = lh7Var.d;
        kh7 kh7Var = lh7Var.m;
        if (arrayList.size() == 0) {
            kh7Var.i = true;
            return;
        }
        if (kh7Var.b == 0 && kh7Var.d == 0 && kh7Var.a == 0 && kh7Var.c == 0) {
            un9 un9Var = this.G;
            int childCount = un9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = un9Var.getChildAt(i);
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    qh7 messageObject = dg2Var.getMessageObject();
                    if (dg2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        kh7Var.b = dg2Var.getBackgroundDrawableTop() + dg2Var.getPaddingTop() + dg2Var.getTop();
                        kh7Var.d = dg2Var.getBackgroundDrawableBottom() + dg2Var.getPaddingTop() + dg2Var.getTop();
                        kh7Var.a = dg2Var.getBackgroundDrawableLeft() + dg2Var.getLeft();
                        kh7Var.c = dg2Var.getBackgroundDrawableRight() + dg2Var.getLeft();
                        kh7Var.o = dg2Var.l2();
                        kh7Var.k = dg2Var.V2();
                        kh7Var.l = dg2Var.U2();
                        kh7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(lh7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof ct0;
        un9 un9Var = this.G;
        if (z) {
            int measuredHeight = (un9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ct0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof gvc) {
            int measuredHeight2 = (un9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((gvc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            dg2Var.getTransitionParams().e();
            dg2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof do1) {
            co1 transitionParams = ((do1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void Y(zp1 zp1Var, ko1 ko1Var) {
        this.T = zp1Var;
        this.U = ko1Var;
    }

    public final boolean Z(View view) {
        vo9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(defpackage.vo9 r4, defpackage.gh9 r5, defpackage.gh9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff2.a(vo9, gh9, gh9):boolean");
    }

    public final boolean a0(View view) {
        vo9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f(vo9 vo9Var) {
        m6c m6cVar;
        Animator animator = (Animator) this.J.remove(vo9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = vo9Var.a;
        if (this.K.contains(view) && (m6cVar = (m6c) this.U.run()) != null) {
            m6cVar.a(view);
        }
        if (this.A.remove(vo9Var)) {
            view.setVisibility(0);
            d(vo9Var);
        }
        super.f(vo9Var);
        X(view);
    }

    @Override
    public void g() {
        if (e41.a) {
            rk4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lh7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ce2 ce2Var = this.P;
        if (ce2Var != null) {
            ce2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            qh3 qh3Var = (qh3) arrayList2.get(size2);
            X(qh3Var.a.a);
            v(qh3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            vo9 vo9Var = (vo9) arrayList3.get(size3);
            X(vo9Var.a);
            d(vo9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            vo9 vo9Var2 = (vo9) arrayList4.get(size4);
            X(vo9Var2.a);
            u(vo9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((ph3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                qh3 qh3Var2 = (qh3) arrayList7.get(size7);
                X(qh3Var2.a.a);
                v(qh3Var2.a);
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
                vo9 vo9Var3 = (vo9) arrayList9.get(size9);
                X(vo9Var3.a);
                u(vo9Var3);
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
                I((ph3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            vo9 vo9Var4 = (vo9) arrayList12.remove(size12);
            vo9Var4.a.setVisibility(0);
            X(vo9Var4.a);
            d(vo9Var4);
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
    public final gh9 l(so9 so9Var, vo9 vo9Var, int i, List list) {
        gh9 l = super.l(so9Var, vo9Var, i, list);
        View view = vo9Var.a;
        if (view instanceof dg2) {
            ?? gh9Var = new gh9((byte) 4);
            gh9Var.b = l.b;
            gh9Var.c = l.c;
            kg2 transitionParams = ((dg2) view).getTransitionParams();
            gh9Var.e = transitionParams.b;
            gh9Var.f = transitionParams.c;
            gh9Var.g = transitionParams.d;
            gh9Var.h = transitionParams.e;
            return gh9Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff2.m():void");
    }

    @Override
    public final void p(vo9 vo9Var) {
        R(vo9Var);
        View view = vo9Var.a;
        view.setAlpha(0.0f);
        if (V(vo9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof dg2) {
            ((dg2) view).getTransitionParams().i = true;
        }
        this.q.add(vo9Var);
    }

    @Override
    public final boolean q(vo9 vo9Var, vo9 vo9Var2, gh9 gh9Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (vo9Var == vo9Var2) {
            return r(vo9Var, gh9Var, i, i2, i3, i4);
        }
        View view = vo9Var.a;
        if (view instanceof dg2) {
            translationX = ((dg2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(vo9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof dg2) {
            ((dg2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = vo9Var2.a;
        R(vo9Var2);
        if (view2 instanceof dg2) {
            ((dg2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new ph3(vo9Var, vo9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.vo9 r23, defpackage.gh9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff2.r(vo9, gh9, int, int, int, int):boolean");
    }

    @Override
    public final void s(vo9 vo9Var, gh9 gh9Var) {
        if (e41.a) {
            rk4.b("animate remove");
        }
        super.s(vo9Var, gh9Var);
        View view = vo9Var.a;
        if (gh9Var != null) {
            int i = gh9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - gh9Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof dg2) {
                dg2 dg2Var = (dg2) view;
                if (left != 0) {
                    dg2Var.setAnimationOffsetX(-left);
                }
                if (gh9Var instanceof df2) {
                    df2 df2Var = (df2) gh9Var;
                    dg2Var.J3(df2Var.e, df2Var.f, df2Var.g, df2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
