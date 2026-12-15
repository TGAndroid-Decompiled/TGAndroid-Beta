package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class cd2 extends ve3 {
    public static final f73 V = new f73(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final gw1 F;
    public final ag9 G;
    public boolean N;
    public bh9 O;
    public zb2 P;
    public boolean Q;
    public final rxb R;
    public io1 T;
    public tm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public cd2(gw1 gw1Var, ag9 ag9Var, rxb rxbVar) {
        this.R = rxbVar;
        this.F = gw1Var;
        this.G = ag9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(te3 te3Var) {
        View view;
        cd2 cd2Var;
        te3 te3Var2;
        bh9 bh9Var = te3Var.a;
        View view2 = null;
        if (bh9Var == null) {
            view = null;
        } else {
            view = bh9Var.a;
        }
        bh9 bh9Var2 = te3Var.b;
        if (bh9Var2 != null) {
            view2 = bh9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(te3Var.a);
            duration.translationX(te3Var.e - te3Var.c);
            duration.translationY(te3Var.f - te3Var.d);
            cd2Var = this;
            te3Var2 = te3Var;
            duration.alpha(0.0f).setListener(new zc2(cd2Var, te3Var2, duration, view, (byte) 0)).start();
        } else {
            cd2Var = this;
            te3Var2 = te3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(te3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new zc2(cd2Var, te3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(bh9 bh9Var, ue3 ue3Var) {
        S(bh9Var, ue3Var, false);
    }

    @Override
    public final boolean J(te3 te3Var, bh9 bh9Var) {
        exb exbVar;
        if (o21.a) {
            zf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(bh9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = bh9Var.a;
        if (this.K.contains(view) && (exbVar = (exb) this.U.run()) != null) {
            exbVar.a(view);
        }
        if (te3Var.b == bh9Var) {
            te3Var.b = null;
        } else if (te3Var.a == bh9Var) {
            te3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(bh9Var);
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

    public final void S(final defpackage.bh9 r21, defpackage.ue3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.S(bh9, ue3, boolean):void");
    }

    public final void T() {
        exb exbVar;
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
        if (!this.K.isEmpty() && (exbVar = (exb) this.U.run()) != null) {
            ArrayList arrayList2 = exbVar.c;
            if (!exbVar.e) {
                exbVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    dxb dxbVar = (dxb) obj2;
                    Runnable runnable = dxbVar.d;
                    if (runnable != null) {
                        exb.b(runnable);
                        dxbVar.d = null;
                    }
                }
                arrayList2.clear();
                cxb cxbVar = exbVar.a;
                if (cxbVar != null) {
                    cxbVar.g();
                }
                Runnable runnable2 = exbVar.d;
                if (runnable2 != null) {
                    exbVar.d = null;
                    exb.b(runnable2);
                }
            }
        }
    }

    public final void U(sa7 sa7Var) {
        if (sa7Var == null) {
            return;
        }
        ArrayList arrayList = sa7Var.d;
        ra7 ra7Var = sa7Var.m;
        if (arrayList.size() == 0) {
            ra7Var.i = true;
            return;
        }
        if (ra7Var.b == 0 && ra7Var.d == 0 && ra7Var.a == 0 && ra7Var.c == 0) {
            ag9 ag9Var = this.G;
            int childCount = ag9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ag9Var.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    xa7 messageObject = yd2Var.getMessageObject();
                    if (yd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        ra7Var.b = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        ra7Var.d = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                        ra7Var.a = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                        ra7Var.c = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                        ra7Var.o = yd2Var.f2();
                        ra7Var.k = yd2Var.L2();
                        ra7Var.l = yd2Var.K2();
                        ra7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(sa7Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof nr0;
        ag9 ag9Var = this.G;
        if (z) {
            int measuredHeight = (ag9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((nr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof flc) {
            int measuredHeight2 = (ag9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((flc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getTransitionParams().e();
            yd2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof lm1) {
            km1 transitionParams = ((lm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(io1 io1Var, tm1 tm1Var) {
        this.T = io1Var;
        this.U = tm1Var;
    }

    public final boolean Y(View view) {
        bh9 V2;
        if (!this.N && (V2 = this.G.V(view)) != null) {
            if (this.q.contains(V2) || this.y.contains(V2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        bh9 V2 = this.G.V(view);
        if (V2 != null) {
            if (this.p.contains(V2) || this.A.contains(V2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(bh9 bh9Var, l99 l99Var, l99 l99Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(bh9Var, l99Var, l99Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((bh9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((bh9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((bh9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(bh9 bh9Var) {
        exb exbVar;
        Animator animator = (Animator) this.J.remove(bh9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = bh9Var.a;
        if (this.K.contains(view) && (exbVar = (exb) this.U.run()) != null) {
            exbVar.a(view);
        }
        if (this.A.remove(bh9Var)) {
            view.setVisibility(0);
            d(bh9Var);
        }
        super.f(bh9Var);
        W(view);
    }

    @Override
    public void g() {
        if (o21.a) {
            zf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sa7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        zb2 zb2Var = this.P;
        if (zb2Var != null) {
            zb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ue3 ue3Var = (ue3) arrayList2.get(size2);
            W(ue3Var.a.a);
            v(ue3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            bh9 bh9Var = (bh9) arrayList3.get(size3);
            W(bh9Var.a);
            d(bh9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            bh9 bh9Var2 = (bh9) arrayList4.get(size4);
            W(bh9Var2.a);
            u(bh9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((te3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ue3 ue3Var2 = (ue3) arrayList7.get(size7);
                W(ue3Var2.a.a);
                v(ue3Var2.a);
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
                bh9 bh9Var3 = (bh9) arrayList9.get(size9);
                W(bh9Var3.a);
                u(bh9Var3);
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
                I((te3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            bh9 bh9Var4 = (bh9) arrayList12.remove(size12);
            bh9Var4.a.setVisibility(0);
            W(bh9Var4.a);
            d(bh9Var4);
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
    public final l99 l(yg9 yg9Var, bh9 bh9Var, int i, List list) {
        l99 l = super.l(yg9Var, bh9Var, i, list);
        View view = bh9Var.a;
        if (view instanceof yd2) {
            ?? l99Var = new l99((byte) 4);
            l99Var.b = l.b;
            l99Var.c = l.c;
            fe2 transitionParams = ((yd2) view).getTransitionParams();
            l99Var.e = transitionParams.b;
            l99Var.f = transitionParams.c;
            l99Var.g = transitionParams.d;
            l99Var.h = transitionParams.e;
            return l99Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.m():void");
    }

    @Override
    public final void p(bh9 bh9Var) {
        R(bh9Var);
        View view = bh9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof yd2) {
            ((yd2) view).getTransitionParams().i = true;
        }
        this.q.add(bh9Var);
    }

    @Override
    public final boolean q(bh9 bh9Var, bh9 bh9Var2, l99 l99Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (bh9Var == bh9Var2) {
            return r(bh9Var, l99Var, i, i2, i3, i4);
        }
        View view = bh9Var.a;
        if (view instanceof yd2) {
            translationX = ((yd2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(bh9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof yd2) {
            ((yd2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = bh9Var2.a;
        R(bh9Var2);
        if (view2 instanceof yd2) {
            ((yd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new te3(bh9Var, bh9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.bh9 r23, defpackage.l99 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.r(bh9, l99, int, int, int, int):boolean");
    }

    @Override
    public final void s(bh9 bh9Var, l99 l99Var) {
        if (o21.a) {
            zf4.b("animate remove");
        }
        super.s(bh9Var, l99Var);
        View view = bh9Var.a;
        if (l99Var != null) {
            int i = l99Var.c;
            int top = view.getTop();
            int left = view.getLeft() - l99Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof yd2) {
                yd2 yd2Var = (yd2) view;
                if (left != 0) {
                    yd2Var.setAnimationOffsetX(-left);
                }
                if (l99Var instanceof ad2) {
                    ad2 ad2Var = (ad2) l99Var;
                    yd2Var.y3(ad2Var.e, ad2Var.f, ad2Var.g, ad2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
