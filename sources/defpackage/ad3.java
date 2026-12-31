package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
public class ad3 extends ipa {
    public static TimeInterpolator E;
    public t43 o;
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public final ArrayList B = new ArrayList();
    public boolean C = true;
    public byte D = 0;

    static {
        boolean z = n21.a;
    }

    public float A(View view) {
        return 0.0f;
    }

    public void B(final yc3 yc3Var) {
        View view;
        final ad3 ad3Var;
        final yc3 yc3Var2;
        rc9 rc9Var = yc3Var.a;
        View view2 = null;
        if (rc9Var == null) {
            view = null;
        } else {
            view = rc9Var.a;
        }
        rc9 rc9Var2 = yc3Var.b;
        if (rc9Var2 != null) {
            view2 = rc9Var2.a;
        }
        View view3 = view2;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator startDelay = view.animate().setDuration(this.g).setStartDelay(0L);
            arrayList.add(yc3Var.a);
            startDelay.translationX(yc3Var.e - yc3Var.c);
            startDelay.translationY(yc3Var.f - yc3Var.d);
            startDelay.alpha(0.0f);
            if (A(view) > 0.0f) {
                startDelay.scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
            }
            startDelay.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final ad3 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    yc3 yc3Var3 = yc3Var;
                    ad3 ad3Var2 = this.b;
                    switch (b) {
                        case 0:
                            rc9 rc9Var3 = yc3Var3.a;
                            ad3Var2.O();
                            return;
                        default:
                            rc9 rc9Var4 = yc3Var3.b;
                            ad3Var2.O();
                            return;
                    }
                }
            });
            ad3Var = this;
            yc3Var2 = yc3Var;
            startDelay.setStartDelay(0L).setInterpolator(this.k).setListener(new xc3(ad3Var, yc3Var2, startDelay, view, (byte) 0)).start();
        } else {
            ad3Var = this;
            yc3Var2 = yc3Var;
        }
        if (view3 != null) {
            ViewPropertyAnimator animate = view3.animate();
            arrayList.add(yc3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(ad3Var.f).setStartDelay(ad3Var.i() - ad3Var.f).setInterpolator(ad3Var.k).alpha(1.0f);
            if (ad3Var.A(view3) > 0.0f) {
                animate.scaleX(1.0f).scaleY(1.0f);
            }
            animate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(ad3Var) {
                public final ad3 b;

                {
                    this.b = ad3Var;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    yc3 yc3Var3 = yc3Var2;
                    ad3 ad3Var2 = this.b;
                    switch (b) {
                        case 0:
                            rc9 rc9Var3 = yc3Var3.a;
                            ad3Var2.O();
                            return;
                        default:
                            rc9 rc9Var4 = yc3Var3.b;
                            ad3Var2.O();
                            return;
                    }
                }
            });
            animate.setListener(new xc3(ad3Var, yc3Var2, animate, view3, (byte) 1)).start();
        }
    }

    public void C(rc9 rc9Var, zc3 zc3Var) {
        int i = zc3Var.b;
        int i2 = zc3Var.c;
        int i3 = zc3Var.d;
        int i4 = zc3Var.e;
        View view = rc9Var.a;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.z.add(rc9Var);
        animate.setUpdateListener(new tl(this, rc9Var, (byte) 12));
        t43 t43Var = this.o;
        if (t43Var != null) {
            animate.setInterpolator(t43Var);
        } else {
            animate.setInterpolator(this.i);
        }
        animate.setDuration(j()).setStartDelay(0L).setListener(new wc3(this, rc9Var, i5, view, i6, animate, (byte) 0)).start();
    }

    public void D(rc9 rc9Var) {
        View view = rc9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(rc9Var);
        if (this.l > 0) {
            view.bringToFront();
        }
        animate.setDuration(this.d).setStartDelay(this.l).setInterpolator(this.j).alpha(0.0f).scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
        animate.setUpdateListener(new sc3(this, rc9Var, (byte) 0));
        animate.setListener(new vc3(this, rc9Var, animate, view)).start();
    }

    public final void E(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((rc9) arrayList.get(size)).a.animate().cancel();
        }
    }

    public final void G() {
        if (!k()) {
            e();
            N();
            this.w.clear();
            this.x.clear();
        }
    }

    public final void H(ArrayList arrayList, rc9 rc9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yc3 yc3Var = (yc3) arrayList.get(size);
            if (J(yc3Var, rc9Var) && yc3Var.a == null && yc3Var.b == null) {
                arrayList.remove(yc3Var);
            }
        }
    }

    public final void I(yc3 yc3Var) {
        rc9 rc9Var = yc3Var.a;
        if (rc9Var != null) {
            J(yc3Var, rc9Var);
        }
        rc9 rc9Var2 = yc3Var.b;
        if (rc9Var2 != null) {
            J(yc3Var, rc9Var2);
        }
    }

    public boolean J(yc3 yc3Var, rc9 rc9Var) {
        if (yc3Var.b == rc9Var) {
            yc3Var.b = null;
        } else if (yc3Var.a == rc9Var) {
            yc3Var.a = null;
        } else {
            return false;
        }
        View view = rc9Var.a;
        view.setAlpha(1.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(rc9Var);
        return true;
    }

    public long K(long j, long j2, long j3) {
        return Math.max(j2, j3) + j;
    }

    public long L() {
        return this.d;
    }

    public final void R(rc9 rc9Var) {
        if (E == null) {
            E = new ValueAnimator().getInterpolator();
        }
        rc9Var.a.animate().setInterpolator(E);
        f(rc9Var);
    }

    @Override
    public boolean c(rc9 rc9Var, List list) {
        if (list.isEmpty() && !t(rc9Var)) {
            return false;
        }
        return true;
    }

    @Override
    public void f(rc9 rc9Var) {
        View view = rc9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((zc3) arrayList.get(size)).a == rc9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(rc9Var);
                arrayList.remove(size);
            }
        }
        H(this.s, rc9Var);
        if (this.p.remove(rc9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            d(rc9Var);
        }
        if (this.q.remove(rc9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            u(rc9Var);
        }
        ArrayList arrayList2 = this.v;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            H(arrayList3, rc9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.u;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((zc3) arrayList5.get(size4)).a == rc9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(rc9Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.t;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(rc9Var)) {
                view.setAlpha(1.0f);
                if (A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                u(rc9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        if (!this.A.remove(rc9Var)) {
            if (!this.y.remove(rc9Var)) {
                if (!this.B.remove(rc9Var)) {
                    if (!this.z.remove(rc9Var)) {
                        G();
                        return;
                    }
                    boolean z = n21.a;
                    une.b("after animation is cancelled, item should not be in mMoveAnimations list");
                    return;
                }
                boolean z2 = n21.a;
                une.b("after animation is cancelled, item should not be in mChangeAnimations list");
                return;
            }
            boolean z3 = n21.a;
            une.b("after animation is cancelled, item should not be in mAddAnimations list");
            return;
        }
        boolean z4 = n21.a;
        une.b("after animation is cancelled, item should not be in mRemoveAnimations list");
    }

    @Override
    public void g() {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            zc3 zc3Var = (zc3) arrayList.get(size);
            View view = zc3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(zc3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.p;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            d((rc9) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.q;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            rc9 rc9Var = (rc9) arrayList3.get(size3);
            View view2 = rc9Var.a;
            view2.setAlpha(1.0f);
            if (A(view2) > 0.0f) {
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
            }
            u(rc9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.s;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            I((yc3) arrayList4.get(size4));
        }
        arrayList4.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList5 = this.u;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                zc3 zc3Var2 = (zc3) arrayList6.get(size6);
                View view3 = zc3Var2.a.a;
                view3.setTranslationY(0.0f);
                view3.setTranslationX(0.0f);
                v(zc3Var2.a);
                arrayList6.remove(size6);
                if (arrayList6.isEmpty()) {
                    arrayList5.remove(arrayList6);
                }
            }
        }
        ArrayList arrayList7 = this.t;
        for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
            ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
            for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                rc9 rc9Var2 = (rc9) arrayList8.get(size8);
                View view4 = rc9Var2.a;
                view4.setAlpha(1.0f);
                if (A(view4) > 0.0f) {
                    view4.setScaleX(1.0f);
                    view4.setScaleY(1.0f);
                }
                u(rc9Var2);
                arrayList8.remove(size8);
                if (arrayList8.isEmpty()) {
                    arrayList7.remove(arrayList8);
                }
            }
        }
        ArrayList arrayList9 = this.v;
        for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
            ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
            for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                I((yc3) arrayList10.get(size10));
                if (arrayList10.isEmpty()) {
                    arrayList9.remove(arrayList10);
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
    public final boolean k() {
        if (this.q.isEmpty() && this.s.isEmpty() && this.r.isEmpty() && this.p.isEmpty() && this.z.isEmpty() && this.A.isEmpty() && this.y.isEmpty() && this.B.isEmpty() && this.u.isEmpty() && this.t.isEmpty() && this.v.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public void m() {
        long j;
        long j2;
        ArrayList arrayList = this.p;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.r;
        boolean isEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.s;
        boolean isEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.q;
        boolean isEmpty4 = arrayList4.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                D((rc9) obj);
            }
            arrayList.clear();
            if (!isEmpty2) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(arrayList2);
                this.u.add(arrayList5);
                arrayList2.clear();
                uc3 uc3Var = new uc3(this, arrayList5, (byte) 0);
                if (this.C && !isEmpty) {
                    View view = ((zc3) arrayList5.get(0)).a.a;
                    long L = L();
                    WeakHashMap weakHashMap = fqf.a;
                    view.postOnAnimationDelayed(uc3Var, L);
                } else {
                    uc3Var.run();
                }
            }
            if (!isEmpty3) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList3);
                this.v.add(arrayList6);
                arrayList3.clear();
                kv4 kv4Var = new kv4((Object) this, (Object) arrayList6, false, (byte) 6);
                if (this.C && !isEmpty) {
                    View view2 = ((yc3) arrayList6.get(0)).a.a;
                    long j3 = this.d;
                    WeakHashMap weakHashMap2 = fqf.a;
                    view2.postOnAnimationDelayed(kv4Var, j3);
                } else {
                    kv4Var.run();
                }
            }
            if (!isEmpty4) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.t.add(arrayList7);
                arrayList4.clear();
                uc3 uc3Var2 = new uc3(this, arrayList7, (byte) 1);
                if (this.C && (!isEmpty || !isEmpty2 || !isEmpty3)) {
                    long j4 = 0;
                    if (!isEmpty) {
                        j = this.d;
                    } else {
                        j = 0;
                    }
                    if (!isEmpty2) {
                        j2 = j();
                    } else {
                        j2 = 0;
                    }
                    if (!isEmpty3) {
                        j4 = i();
                    }
                    long K = K(j, j2, j4);
                    View view3 = ((rc9) arrayList7.get(0)).a;
                    WeakHashMap weakHashMap3 = fqf.a;
                    view3.postOnAnimationDelayed(uc3Var2, K);
                    return;
                }
                uc3Var2.run();
            }
        }
    }

    @Override
    public void p(rc9 rc9Var) {
        R(rc9Var);
        View view = rc9Var.a;
        view.setAlpha(0.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f - A(view));
            view.setScaleY(1.0f - A(view));
        }
        this.q.add(rc9Var);
        F();
    }

    @Override
    public boolean q(rc9 rc9Var, rc9 rc9Var2, n59 n59Var, int i, int i2, int i3, int i4) {
        if (rc9Var == rc9Var2) {
            return r(rc9Var, n59Var, i, i2, i3, i4);
        }
        View view = rc9Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(rc9Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = rc9Var2.a;
        R(rc9Var2);
        view2.setTranslationX(-((int) ((i3 - i) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i2) - translationY)));
        view2.setAlpha(0.0f);
        if (A(view2) > 0.0f) {
            view2.setScaleX(1.0f - A(view2));
            view2.setScaleY(1.0f - A(view2));
        }
        this.s.add(new yc3(rc9Var, rc9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override
    public boolean r(rc9 rc9Var, n59 n59Var, int i, int i2, int i3, int i4) {
        View view = rc9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) rc9Var.a.getTranslationY());
        R(rc9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(rc9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new zc3(rc9Var, translationX, translationY, i3, i4));
        F();
        return true;
    }

    @Override
    public void s(rc9 rc9Var, n59 n59Var) {
        R(rc9Var);
        this.p.add(rc9Var);
        F();
    }

    public void F() {
    }

    public void M() {
    }

    public void N() {
    }

    public void O() {
    }

    public void Q() {
    }

    public void P(rc9 rc9Var) {
    }

    public void z(rc9 rc9Var) {
    }
}
