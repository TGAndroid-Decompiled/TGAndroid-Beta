package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class cc2 extends fd3 {
    public static final q53 V = new q53(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final ov1 F;
    public final ub9 G;
    public boolean N;
    public zc9 O;
    public ab2 P;
    public boolean Q;
    public final atb R;
    public kp1 T;
    public tl1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public cc2(ov1 ov1Var, ub9 ub9Var, atb atbVar) {
        this.R = atbVar;
        this.F = ov1Var;
        this.G = ub9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(dd3 dd3Var) {
        View view;
        cc2 cc2Var;
        dd3 dd3Var2;
        zc9 zc9Var = dd3Var.a;
        View view2 = null;
        if (zc9Var == null) {
            view = null;
        } else {
            view = zc9Var.a;
        }
        zc9 zc9Var2 = dd3Var.b;
        if (zc9Var2 != null) {
            view2 = zc9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(dd3Var.a);
            duration.translationX(dd3Var.e - dd3Var.c);
            duration.translationY(dd3Var.f - dd3Var.d);
            cc2Var = this;
            dd3Var2 = dd3Var;
            duration.alpha(0.0f).setListener(new zb2(cc2Var, dd3Var2, duration, view, (byte) 0)).start();
        } else {
            cc2Var = this;
            dd3Var2 = dd3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(dd3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new zb2(cc2Var, dd3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(zc9 zc9Var, ed3 ed3Var) {
        S(zc9Var, ed3Var, false);
    }

    @Override
    public final boolean J(dd3 dd3Var, zc9 zc9Var) {
        msb msbVar;
        if (r11.a) {
            zd4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(zc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = zc9Var.a;
        if (this.K.contains(view) && (msbVar = (msb) this.U.run()) != null) {
            msbVar.a(view);
        }
        if (dd3Var.b == zc9Var) {
            dd3Var.b = null;
        } else if (dd3Var.a == zc9Var) {
            dd3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(zc9Var);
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

    public final void S(final defpackage.zc9 r21, defpackage.ed3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.S(zc9, ed3, boolean):void");
    }

    public final void T() {
        msb msbVar;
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
        if (!this.K.isEmpty() && (msbVar = (msb) this.U.run()) != null) {
            ArrayList arrayList2 = msbVar.c;
            if (!msbVar.e) {
                msbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    lsb lsbVar = (lsb) obj2;
                    Runnable runnable = lsbVar.d;
                    if (runnable != null) {
                        msb.b(runnable);
                        lsbVar.d = null;
                    }
                }
                arrayList2.clear();
                ksb ksbVar = msbVar.a;
                if (ksbVar != null) {
                    ksbVar.g();
                }
                Runnable runnable2 = msbVar.d;
                if (runnable2 != null) {
                    msbVar.d = null;
                    msb.b(runnable2);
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
            ub9 ub9Var = this.G;
            int childCount = ub9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ub9Var.getChildAt(i);
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    z77 messageObject = yc2Var.getMessageObject();
                    if (yc2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        t77Var.b = yc2Var.getBackgroundDrawableTop() + yc2Var.getPaddingTop() + yc2Var.getTop();
                        t77Var.d = yc2Var.getBackgroundDrawableBottom() + yc2Var.getPaddingTop() + yc2Var.getTop();
                        t77Var.a = yc2Var.getBackgroundDrawableLeft() + yc2Var.getLeft();
                        t77Var.c = yc2Var.getBackgroundDrawableRight() + yc2Var.getLeft();
                        t77Var.o = yc2Var.f2();
                        t77Var.k = yc2Var.L2();
                        t77Var.l = yc2Var.K2();
                        t77Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(u77Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof pq0;
        ub9 ub9Var = this.G;
        if (z) {
            int measuredHeight = (ub9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((pq0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof lgc) {
            int measuredHeight2 = (ub9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((lgc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            yc2Var.getTransitionParams().e();
            yc2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof rl1) {
            ql1 transitionParams = ((rl1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(kp1 kp1Var, tl1 tl1Var) {
        this.T = kp1Var;
        this.U = tl1Var;
    }

    public final boolean Y(View view) {
        zc9 U;
        if (!this.N && (U = this.G.U(view)) != null) {
            if (this.q.contains(U) || this.y.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        zc9 U = this.G.U(view);
        if (U != null) {
            if (this.p.contains(U) || this.A.contains(U)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(zc9 zc9Var, e59 e59Var, e59 e59Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(zc9Var, e59Var, e59Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((zc9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((zc9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((zc9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(zc9 zc9Var) {
        msb msbVar;
        Animator animator = (Animator) this.J.remove(zc9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = zc9Var.a;
        if (this.K.contains(view) && (msbVar = (msb) this.U.run()) != null) {
            msbVar.a(view);
        }
        super.f(zc9Var);
        W(view);
    }

    @Override
    public void g() {
        if (r11.a) {
            zd4.b("end animations");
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
        ab2 ab2Var = this.P;
        if (ab2Var != null) {
            ab2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ed3 ed3Var = (ed3) arrayList2.get(size2);
            W(ed3Var.a.a);
            v(ed3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            zc9 zc9Var = (zc9) arrayList3.get(size3);
            W(zc9Var.a);
            d(zc9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            zc9 zc9Var2 = (zc9) arrayList4.get(size4);
            W(zc9Var2.a);
            u(zc9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((dd3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ed3 ed3Var2 = (ed3) arrayList7.get(size7);
                W(ed3Var2.a.a);
                v(ed3Var2.a);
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
                zc9 zc9Var3 = (zc9) arrayList9.get(size9);
                W(zc9Var3.a);
                u(zc9Var3);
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
                I((dd3) arrayList11.get(size11));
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
    public final e59 l(wc9 wc9Var, zc9 zc9Var, int i, List list) {
        e59 l = super.l(wc9Var, zc9Var, i, list);
        View view = zc9Var.a;
        if (view instanceof yc2) {
            ?? e59Var = new e59((byte) 4);
            e59Var.b = l.b;
            e59Var.c = l.c;
            fd2 transitionParams = ((yc2) view).getTransitionParams();
            e59Var.e = transitionParams.b;
            e59Var.f = transitionParams.c;
            e59Var.g = transitionParams.d;
            e59Var.h = transitionParams.e;
            return e59Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.m():void");
    }

    @Override
    public final void p(zc9 zc9Var) {
        R(zc9Var);
        View view = zc9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof yc2) {
            ((yc2) view).getTransitionParams().i = true;
        }
        this.q.add(zc9Var);
    }

    @Override
    public final boolean q(zc9 zc9Var, zc9 zc9Var2, e59 e59Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (zc9Var == zc9Var2) {
            return r(zc9Var, e59Var, i, i2, i3, i4);
        }
        View view = zc9Var.a;
        if (view instanceof yc2) {
            translationX = ((yc2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(zc9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof yc2) {
            ((yc2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = zc9Var2.a;
        R(zc9Var2);
        if (view2 instanceof yc2) {
            ((yc2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new dd3(zc9Var, zc9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.zc9 r23, defpackage.e59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.r(zc9, e59, int, int, int, int):boolean");
    }

    @Override
    public final void s(zc9 zc9Var, e59 e59Var) {
        if (r11.a) {
            zd4.b("animate remove");
        }
        super.s(zc9Var, e59Var);
        View view = zc9Var.a;
        if (e59Var != null) {
            int i = e59Var.c;
            int top = view.getTop();
            int left = view.getLeft() - e59Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof yc2) {
                yc2 yc2Var = (yc2) view;
                if (left != 0) {
                    yc2Var.setAnimationOffsetX(-left);
                }
                if (e59Var instanceof ac2) {
                    ac2 ac2Var = (ac2) e59Var;
                    yc2Var.x3(ac2Var.e, ac2Var.f, ac2Var.g, ac2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
