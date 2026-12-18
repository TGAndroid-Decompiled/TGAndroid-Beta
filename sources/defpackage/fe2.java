package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class fe2 extends pg3 {
    public static final i83 V = new i83(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final zw1 F;
    public final bn9 G;
    public boolean N;
    public co9 O;
    public cd2 P;
    public boolean Q;
    public final f6c R;
    public dp1 T;
    public on1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public fe2(zw1 zw1Var, bn9 bn9Var, f6c f6cVar) {
        this.R = f6cVar;
        this.F = zw1Var;
        this.G = bn9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override
    public final void B(ng3 ng3Var) {
        View view;
        fe2 fe2Var;
        ng3 ng3Var2;
        co9 co9Var = ng3Var.a;
        View view2 = null;
        if (co9Var == null) {
            view = null;
        } else {
            view = co9Var.a;
        }
        co9 co9Var2 = ng3Var.b;
        if (co9Var2 != null) {
            view2 = co9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(ng3Var.a);
            duration.translationX(ng3Var.e - ng3Var.c);
            duration.translationY(ng3Var.f - ng3Var.d);
            fe2Var = this;
            ng3Var2 = ng3Var;
            duration.alpha(0.0f).setListener(new ce2(fe2Var, ng3Var2, duration, view, (byte) 0)).start();
        } else {
            fe2Var = this;
            ng3Var2 = ng3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(ng3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new ce2(fe2Var, ng3Var2, animate, view3, (byte) 1)).start();
        }
    }

    @Override
    public final void C(co9 co9Var, og3 og3Var) {
        S(co9Var, og3Var, false);
    }

    @Override
    public final boolean J(ng3 ng3Var, co9 co9Var) {
        r5c r5cVar;
        if (g31.a) {
            pj4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(co9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = co9Var.a;
        if (this.K.contains(view) && (r5cVar = (r5c) this.U.run()) != null) {
            r5cVar.a(view);
        }
        if (ng3Var.b == co9Var) {
            ng3Var.b = null;
        } else if (ng3Var.a == co9Var) {
            ng3Var.a = null;
        } else {
            return false;
        }
        W(view);
        d(co9Var);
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

    public final void S(final defpackage.co9 r21, defpackage.og3 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe2.S(co9, og3, boolean):void");
    }

    public final void T() {
        r5c r5cVar;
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
        if (!this.K.isEmpty() && (r5cVar = (r5c) this.U.run()) != null) {
            ArrayList arrayList2 = r5cVar.c;
            if (!r5cVar.e) {
                r5cVar.e = true;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    q5c q5cVar = (q5c) obj2;
                    Runnable runnable = q5cVar.d;
                    if (runnable != null) {
                        r5c.b(runnable);
                        q5cVar.d = null;
                    }
                }
                arrayList2.clear();
                p5c p5cVar = r5cVar.a;
                if (p5cVar != null) {
                    p5cVar.g();
                }
                Runnable runnable2 = r5cVar.d;
                if (runnable2 != null) {
                    r5cVar.d = null;
                    r5c.b(runnable2);
                }
            }
        }
    }

    public final void U(pg7 pg7Var) {
        if (pg7Var == null) {
            return;
        }
        ArrayList arrayList = pg7Var.d;
        og7 og7Var = pg7Var.m;
        if (arrayList.size() == 0) {
            og7Var.i = true;
            return;
        }
        if (og7Var.b == 0 && og7Var.d == 0 && og7Var.a == 0 && og7Var.c == 0) {
            bn9 bn9Var = this.G;
            int childCount = bn9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = bn9Var.getChildAt(i);
                if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    ug7 messageObject = bf2Var.getMessageObject();
                    if (bf2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        og7Var.b = bf2Var.getBackgroundDrawableTop() + bf2Var.getPaddingTop() + bf2Var.getTop();
                        og7Var.d = bf2Var.getBackgroundDrawableBottom() + bf2Var.getPaddingTop() + bf2Var.getTop();
                        og7Var.a = bf2Var.getBackgroundDrawableLeft() + bf2Var.getLeft();
                        og7Var.c = bf2Var.getBackgroundDrawableRight() + bf2Var.getLeft();
                        og7Var.o = bf2Var.h2();
                        og7Var.k = bf2Var.N2();
                        og7Var.l = bf2Var.M2();
                        og7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(pg7Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof ds0;
        bn9 bn9Var = this.G;
        if (z) {
            int measuredHeight = (bn9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ds0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof huc) {
            int measuredHeight2 = (bn9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((huc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
            } else {
                view.setTranslationY(0.0f);
            }
        } else if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            bf2Var.getTransitionParams().e();
            bf2Var.setAnimationOffsetX(0.0f);
        } else if (view instanceof hn1) {
            gn1 transitionParams = ((hn1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        } else {
            view.setTranslationX(0.0f);
        }
    }

    public final void X(dp1 dp1Var, on1 on1Var) {
        this.T = dp1Var;
        this.U = on1Var;
    }

    public final boolean Y(View view) {
        co9 W;
        if (!this.N && (W = this.G.W(view)) != null) {
            if (this.q.contains(W) || this.y.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(View view) {
        co9 W = this.G.W(view);
        if (W != null) {
            if (this.p.contains(W) || this.A.contains(W)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a(co9 co9Var, mg9 mg9Var, mg9 mg9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(co9Var, mg9Var, mg9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((co9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((co9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((co9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override
    public final void f(co9 co9Var) {
        r5c r5cVar;
        Animator animator = (Animator) this.J.remove(co9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = co9Var.a;
        if (this.K.contains(view) && (r5cVar = (r5c) this.U.run()) != null) {
            r5cVar.a(view);
        }
        if (this.A.remove(co9Var)) {
            view.setVisibility(0);
            d(co9Var);
        }
        super.f(co9Var);
        W(view);
    }

    @Override
    public void g() {
        if (g31.a) {
            pj4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pg7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        cd2 cd2Var = this.P;
        if (cd2Var != null) {
            cd2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            og3 og3Var = (og3) arrayList2.get(size2);
            W(og3Var.a.a);
            v(og3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            co9 co9Var = (co9) arrayList3.get(size3);
            W(co9Var.a);
            d(co9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            co9 co9Var2 = (co9) arrayList4.get(size4);
            W(co9Var2.a);
            u(co9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((ng3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList6 = this.u;
        for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                og3 og3Var2 = (og3) arrayList7.get(size7);
                W(og3Var2.a.a);
                v(og3Var2.a);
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
                co9 co9Var3 = (co9) arrayList9.get(size9);
                W(co9Var3.a);
                u(co9Var3);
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
                I((ng3) arrayList11.get(size11));
                if (arrayList11.isEmpty()) {
                    arrayList10.remove(arrayList11);
                }
            }
        }
        ArrayList arrayList12 = this.A;
        for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
            co9 co9Var4 = (co9) arrayList12.remove(size12);
            co9Var4.a.setVisibility(0);
            W(co9Var4.a);
            d(co9Var4);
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
    public final mg9 l(zn9 zn9Var, co9 co9Var, int i, List list) {
        mg9 l = super.l(zn9Var, co9Var, i, list);
        View view = co9Var.a;
        if (view instanceof bf2) {
            ?? mg9Var = new mg9((byte) 4);
            mg9Var.b = l.b;
            mg9Var.c = l.c;
            if2 transitionParams = ((bf2) view).getTransitionParams();
            mg9Var.e = transitionParams.b;
            mg9Var.f = transitionParams.c;
            mg9Var.g = transitionParams.d;
            mg9Var.h = transitionParams.e;
            return mg9Var;
        }
        return l;
    }

    @Override
    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe2.m():void");
    }

    @Override
    public final void p(co9 co9Var) {
        R(co9Var);
        View view = co9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof bf2) {
            ((bf2) view).getTransitionParams().i = true;
        }
        this.q.add(co9Var);
    }

    @Override
    public final boolean q(co9 co9Var, co9 co9Var2, mg9 mg9Var, int i, int i2, int i3, int i4) {
        float translationX;
        if (co9Var == co9Var2) {
            return r(co9Var, mg9Var, i, i2, i3, i4);
        }
        View view = co9Var.a;
        if (view instanceof bf2) {
            translationX = ((bf2) view).getAnimationOffsetX();
        } else {
            translationX = view.getTranslationX();
        }
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(co9Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof bf2) {
            ((bf2) view).setAnimationOffsetX(translationX);
        } else {
            view.setTranslationX(translationX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = co9Var2.a;
        R(co9Var2);
        if (view2 instanceof bf2) {
            ((bf2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new ng3(co9Var, co9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public final boolean r(defpackage.co9 r23, defpackage.mg9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe2.r(co9, mg9, int, int, int, int):boolean");
    }

    @Override
    public final void s(co9 co9Var, mg9 mg9Var) {
        if (g31.a) {
            pj4.b("animate remove");
        }
        super.s(co9Var, mg9Var);
        View view = co9Var.a;
        if (mg9Var != null) {
            int i = mg9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - mg9Var.b;
            int i2 = top - i;
            if (i2 != 0) {
                view.setTranslationY(-i2);
            }
            if (view instanceof bf2) {
                bf2 bf2Var = (bf2) view;
                if (left != 0) {
                    bf2Var.setAnimationOffsetX(-left);
                }
                if (mg9Var instanceof de2) {
                    de2 de2Var = (de2) mg9Var;
                    bf2Var.B3(de2Var.e, de2Var.f, de2Var.g, de2Var.h);
                }
            } else if (left != 0) {
                view.setTranslationX(-left);
            }
        }
    }
}
