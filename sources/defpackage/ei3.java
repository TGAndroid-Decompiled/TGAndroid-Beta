package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class ei3 extends vpa {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final ck3 D;
    public final fk3 E;
    public final ArrayList o = new ArrayList();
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
    public ag3 z;

    public ei3(ck3 ck3Var, fk3 fk3Var) {
        this.E = fk3Var;
        this.m = false;
        this.D = ck3Var;
    }

    public final void A() {
        if (!k()) {
            e();
        }
    }

    public final void B(ArrayList arrayList, ub9 ub9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kl3 kl3Var = (kl3) arrayList.get(size);
            if (C(kl3Var, ub9Var) && kl3Var.a == null && kl3Var.b == null) {
                arrayList.remove(kl3Var);
            }
        }
    }

    public final boolean C(kl3 kl3Var, ub9 ub9Var) {
        if (kl3Var.b == ub9Var) {
            kl3Var.b = null;
        } else if (kl3Var.a == ub9Var) {
            kl3Var.a = null;
        } else {
            return false;
        }
        View view = ub9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(ub9Var);
        return true;
    }

    public final void D() {
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.z = null;
        this.A = false;
    }

    public final void E(ub9 ub9Var) {
        ub9Var.a.animate().setInterpolator(F);
        f(ub9Var);
    }

    @Override
    public final void f(ub9 ub9Var) {
        View view = ub9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((ll3) arrayList.get(size)).a == ub9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(ub9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, ub9Var);
        if (this.o.remove(ub9Var)) {
            if (view instanceof ag3) {
                ((ag3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(ub9Var);
        }
        if (this.p.remove(ub9Var)) {
            if (view instanceof ag3) {
                ((ag3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(ub9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, ub9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.t;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((ll3) arrayList5.get(size4)).a == ub9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(ub9Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.s;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(ub9Var)) {
                if (view instanceof ag3) {
                    ((ag3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(ub9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(ub9Var);
        this.v.remove(ub9Var);
        this.y.remove(ub9Var);
        this.w.remove(ub9Var);
        A();
    }

    @Override
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            ll3 ll3Var = (ll3) arrayList.get(size);
            View view = ll3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(ll3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ub9 ub9Var = (ub9) arrayList2.get(size2);
            View view2 = ub9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(ub9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ub9 ub9Var2 = (ub9) arrayList3.get(size3);
            View view3 = ub9Var2.a;
            if (view3 instanceof ag3) {
                ((ag3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(ub9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            kl3 kl3Var = (kl3) arrayList4.get(size4);
            ub9 ub9Var3 = kl3Var.a;
            if (ub9Var3 != null) {
                C(kl3Var, ub9Var3);
            }
            ub9 ub9Var4 = kl3Var.b;
            if (ub9Var4 != null) {
                C(kl3Var, ub9Var4);
            }
        }
        arrayList4.clear();
        if (!k()) {
            return;
        }
        ArrayList arrayList5 = this.t;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ll3 ll3Var2 = (ll3) arrayList6.get(size6);
                View view4 = ll3Var2.a.a;
                view4.setTranslationY(0.0f);
                view4.setTranslationX(0.0f);
                v(ll3Var2.a);
                arrayList6.remove(size6);
                if (arrayList6.isEmpty()) {
                    arrayList5.remove(arrayList6);
                }
            }
        }
        ArrayList arrayList7 = this.s;
        for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
            ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
            for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                ub9 ub9Var5 = (ub9) arrayList8.get(size8);
                View view5 = ub9Var5.a;
                if (view5 instanceof ag3) {
                    ((ag3) view5).setClipProgress(0.0f);
                } else {
                    view5.setAlpha(1.0f);
                }
                u(ub9Var5);
                arrayList8.remove(size8);
                if (arrayList8.isEmpty()) {
                    arrayList7.remove(arrayList8);
                }
            }
        }
        ArrayList arrayList9 = this.u;
        for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
            ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
            for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                kl3 kl3Var2 = (kl3) arrayList10.get(size10);
                ub9 ub9Var6 = kl3Var2.a;
                if (ub9Var6 != null) {
                    C(kl3Var2, ub9Var6);
                }
                ub9 ub9Var7 = kl3Var2.b;
                if (ub9Var7 != null) {
                    C(kl3Var2, ub9Var7);
                }
                if (arrayList10.isEmpty()) {
                    arrayList9.remove(arrayList10);
                }
            }
        }
        z(this.x);
        z(this.w);
        z(this.v);
        z(this.y);
        e();
    }

    @Override
    public final boolean k() {
        if (this.p.isEmpty()) {
            ArrayList arrayList = this.r;
            if (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void m() {
        long j;
        ArrayList arrayList;
        int i;
        long j2;
        ArrayList arrayList2 = this.o;
        boolean isEmpty = arrayList2.isEmpty();
        ArrayList arrayList3 = this.q;
        boolean isEmpty2 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.r;
        boolean isEmpty3 = arrayList4.isEmpty();
        ArrayList arrayList5 = this.p;
        boolean isEmpty4 = arrayList5.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        if (this.A && !isEmpty) {
            j = 180;
        } else {
            j = 0;
        }
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ub9 ub9Var = (ub9) obj;
            View view = ub9Var.a;
            this.x.add(ub9Var);
            if ((view instanceof ag3) && !this.A) {
                ag3 ag3Var = (ag3) view;
                ag3 ag3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == ag3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = ag3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = ag3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    ag3Var.setElevation(-1.0f);
                    ag3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(ag3Var, sn.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new il3(this, ub9Var, ag3Var, (byte) 0));
                    duration.start();
                    j2 = j;
                } else {
                    i = size;
                    j2 = j;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(ag3Var, View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new il3(this, ub9Var, ag3Var, (byte) 1));
                    duration2.start();
                }
            } else {
                arrayList = arrayList2;
                i = size;
                j2 = j;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new jl3(this, ub9Var, animate, view)).start();
            }
            arrayList2 = arrayList;
            size = i;
            j = j2;
        }
        final long j3 = j;
        arrayList2.clear();
        if (!isEmpty2) {
            final ArrayList arrayList6 = new ArrayList(arrayList3);
            this.t.add(arrayList6);
            arrayList3.clear();
            new Runnable(this) {
                public final ei3 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    long j4 = 180;
                    ArrayList arrayList7 = arrayList6;
                    switch (b) {
                        case 0:
                            int size2 = arrayList7.size();
                            int i4 = 0;
                            while (true) {
                                ei3 ei3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    ll3 ll3Var = (ll3) obj2;
                                    ub9 ub9Var2 = ll3Var.a;
                                    int i5 = ll3Var.b;
                                    int i6 = ll3Var.c;
                                    int i7 = ll3Var.d;
                                    int i8 = ll3Var.e;
                                    View view2 = ub9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        ei3Var.C = i6 - i8;
                                    } else {
                                        ei3Var.B = i10;
                                    }
                                    ag3 ag3Var3 = ei3Var.z;
                                    if (ag3Var3 != null) {
                                        if (ei3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ag3Var3.getMeasuredHeight();
                                            int i11 = ei3Var.B;
                                            ei3Var.C = measuredHeight3 - i11;
                                            ei3Var.z.setTopClip(i11);
                                            ei3Var.z.setBottomClip(ei3Var.C);
                                        } else if (ei3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ag3Var3.getMeasuredHeight() - ei3Var.C;
                                            ei3Var.B = measuredHeight4;
                                            ei3Var.z.setTopClip(measuredHeight4);
                                            ei3Var.z.setBottomClip(ei3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    ei3Var.w.add(ub9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new hc3(ei3Var, ub9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList7.clear();
                                    ei3Var.t.remove(arrayList7);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                ei3 ei3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    kl3 kl3Var = (kl3) obj3;
                                    ArrayList arrayList8 = ei3Var2.y;
                                    ub9 ub9Var3 = kl3Var.a;
                                    ub9 ub9Var4 = kl3Var.b;
                                    if (ub9Var3 != null && ub9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ub9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(ub9Var4.a, property, 1.0f));
                                        arrayList8.add(kl3Var.a);
                                        arrayList8.add(kl3Var.b);
                                        animatorSet.addListener(new eb2(ei3Var2, kl3Var, ub9Var3, animatorSet, (byte) 1));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList7.clear();
                                    ei3Var2.u.remove(arrayList7);
                                    return;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty3) {
            final ArrayList arrayList7 = new ArrayList(arrayList4);
            this.u.add(arrayList7);
            arrayList4.clear();
            new Runnable(this) {
                public final ei3 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    long j4 = 180;
                    ArrayList arrayList72 = arrayList7;
                    switch (b) {
                        case 0:
                            int size2 = arrayList72.size();
                            int i4 = 0;
                            while (true) {
                                ei3 ei3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    ll3 ll3Var = (ll3) obj2;
                                    ub9 ub9Var2 = ll3Var.a;
                                    int i5 = ll3Var.b;
                                    int i6 = ll3Var.c;
                                    int i7 = ll3Var.d;
                                    int i8 = ll3Var.e;
                                    View view2 = ub9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        ei3Var.C = i6 - i8;
                                    } else {
                                        ei3Var.B = i10;
                                    }
                                    ag3 ag3Var3 = ei3Var.z;
                                    if (ag3Var3 != null) {
                                        if (ei3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ag3Var3.getMeasuredHeight();
                                            int i11 = ei3Var.B;
                                            ei3Var.C = measuredHeight3 - i11;
                                            ei3Var.z.setTopClip(i11);
                                            ei3Var.z.setBottomClip(ei3Var.C);
                                        } else if (ei3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ag3Var3.getMeasuredHeight() - ei3Var.C;
                                            ei3Var.B = measuredHeight4;
                                            ei3Var.z.setTopClip(measuredHeight4);
                                            ei3Var.z.setBottomClip(ei3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    ei3Var.w.add(ub9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new hc3(ei3Var, ub9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList72.clear();
                                    ei3Var.t.remove(arrayList72);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                ei3 ei3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    kl3 kl3Var = (kl3) obj3;
                                    ArrayList arrayList8 = ei3Var2.y;
                                    ub9 ub9Var3 = kl3Var.a;
                                    ub9 ub9Var4 = kl3Var.b;
                                    if (ub9Var3 != null && ub9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ub9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(ub9Var4.a, property, 1.0f));
                                        arrayList8.add(kl3Var.a);
                                        arrayList8.add(kl3Var.b);
                                        animatorSet.addListener(new eb2(ei3Var2, kl3Var, ub9Var3, animatorSet, (byte) 1));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList72.clear();
                                    ei3Var2.u.remove(arrayList72);
                                    return;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty4) {
            final ArrayList arrayList8 = new ArrayList(arrayList5);
            this.s.add(arrayList8);
            arrayList5.clear();
            new Runnable(arrayList8, j3) {
                public final ArrayList b;
                public final short c;

                {
                    this.c = (int) j3;
                }

                @Override
                public final void run() {
                    long j4 = this.c;
                    ArrayList arrayList9 = this.b;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        ei3 ei3Var = ei3.this;
                        if (i4 < size2) {
                            Object obj2 = arrayList9.get(i4);
                            i4++;
                            ub9 ub9Var2 = (ub9) obj2;
                            View view2 = ub9Var2.a;
                            ei3Var.v.add(ub9Var2);
                            ViewPropertyAnimator animate2 = view2.animate();
                            animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new jl3(ei3Var, ub9Var2, view2, animate2)).start();
                        } else {
                            arrayList9.clear();
                            ei3Var.s.remove(arrayList9);
                            return;
                        }
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override
    public final void p(ub9 ub9Var) {
        E(ub9Var);
        View view = ub9Var.a;
        if (!(view instanceof ag3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(ub9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ub9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((ub9) arrayList.get(i)).a instanceof ag3) {
                    ((ag3) ((ub9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override
    public final boolean q(ub9 ub9Var, ub9 ub9Var2, a49 a49Var, int i, int i2, int i3, int i4) {
        View view = ub9Var.a;
        if (view instanceof ag3) {
            E(ub9Var);
            E(ub9Var2);
            View view2 = ub9Var2.a;
            view.setAlpha(1.0f);
            view2.setAlpha(0.0f);
            view2.setTranslationX(0.0f);
            ?? obj = new Object();
            obj.a = ub9Var;
            obj.b = ub9Var2;
            obj.c = i;
            obj.d = i2;
            obj.e = i3;
            obj.f = i4;
            this.r.add(obj);
            return true;
        }
        return false;
    }

    @Override
    public final boolean r(ub9 ub9Var, a49 a49Var, int i, int i2, int i3, int i4) {
        View view = ub9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = ub9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(ub9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(ub9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        if (view2 instanceof ag3) {
            ((ag3) view2).setMoving(true);
        } else if (view2 instanceof qk3) {
            ((qk3) view2).a = true;
        }
        ?? obj = new Object();
        obj.a = ub9Var;
        obj.b = translationX;
        obj.c = translationY;
        obj.d = i3;
        obj.e = i4;
        this.q.add(obj);
        return true;
    }

    @Override
    public final void s(ub9 ub9Var, a49 a49Var) {
        E(ub9Var);
        this.o.add(ub9Var);
        if (!this.A) {
            ag3 ag3Var = null;
            int i = 0;
            while (true) {
                ck3 ck3Var = this.D;
                if (i >= ck3Var.getChildCount()) {
                    break;
                }
                View childAt = ck3Var.getChildAt(i);
                if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof ag3)) {
                    ag3Var = (ag3) childAt;
                }
                i++;
            }
            if (ub9Var.a == ag3Var) {
                this.z = ag3Var;
            }
        }
    }

    @Override
    public final void y() {
        fk3 fk3Var = this.E;
        if (fk3Var.c.K0() == 0) {
            View m = fk3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (fk3Var.w == 2) {
                fk3Var.w = (byte) 1;
            }
            ji3 ji3Var = fk3Var.n;
            if (ji3Var != null) {
                ji3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ub9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
