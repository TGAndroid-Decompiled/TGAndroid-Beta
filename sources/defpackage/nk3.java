package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class nk3 extends wva {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final km3 D;
    public final nm3 E;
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
    public ki3 z;

    public nk3(km3 km3Var, nm3 nm3Var) {
        this.E = nm3Var;
        this.m = false;
        this.D = km3Var;
    }

    public final void A() {
        if (!k()) {
            e();
        }
    }

    public final void B(ArrayList arrayList, hh9 hh9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rn3 rn3Var = (rn3) arrayList.get(size);
            if (C(rn3Var, hh9Var) && rn3Var.a == null && rn3Var.b == null) {
                arrayList.remove(rn3Var);
            }
        }
    }

    public final boolean C(rn3 rn3Var, hh9 hh9Var) {
        if (rn3Var.b == hh9Var) {
            rn3Var.b = null;
        } else if (rn3Var.a == hh9Var) {
            rn3Var.a = null;
        } else {
            return false;
        }
        View view = hh9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(hh9Var);
        return true;
    }

    public final void D() {
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.z = null;
        this.A = false;
    }

    public final void E(hh9 hh9Var) {
        hh9Var.a.animate().setInterpolator(F);
        f(hh9Var);
    }

    @Override
    public final void f(hh9 hh9Var) {
        View view = hh9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((sn3) arrayList.get(size)).a == hh9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(hh9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, hh9Var);
        if (this.o.remove(hh9Var)) {
            if (view instanceof ki3) {
                ((ki3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(hh9Var);
        }
        if (this.p.remove(hh9Var)) {
            if (view instanceof ki3) {
                ((ki3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(hh9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, hh9Var);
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
                } else if (((sn3) arrayList5.get(size4)).a == hh9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(hh9Var);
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
            if (arrayList7.remove(hh9Var)) {
                if (view instanceof ki3) {
                    ((ki3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(hh9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(hh9Var);
        this.v.remove(hh9Var);
        this.y.remove(hh9Var);
        this.w.remove(hh9Var);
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
            sn3 sn3Var = (sn3) arrayList.get(size);
            View view = sn3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(sn3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            hh9 hh9Var = (hh9) arrayList2.get(size2);
            View view2 = hh9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(hh9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            hh9 hh9Var2 = (hh9) arrayList3.get(size3);
            View view3 = hh9Var2.a;
            if (view3 instanceof ki3) {
                ((ki3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(hh9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            rn3 rn3Var = (rn3) arrayList4.get(size4);
            hh9 hh9Var3 = rn3Var.a;
            if (hh9Var3 != null) {
                C(rn3Var, hh9Var3);
            }
            hh9 hh9Var4 = rn3Var.b;
            if (hh9Var4 != null) {
                C(rn3Var, hh9Var4);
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
                sn3 sn3Var2 = (sn3) arrayList6.get(size6);
                View view4 = sn3Var2.a.a;
                view4.setTranslationY(0.0f);
                view4.setTranslationX(0.0f);
                v(sn3Var2.a);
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
                hh9 hh9Var5 = (hh9) arrayList8.get(size8);
                View view5 = hh9Var5.a;
                if (view5 instanceof ki3) {
                    ((ki3) view5).setClipProgress(0.0f);
                } else {
                    view5.setAlpha(1.0f);
                }
                u(hh9Var5);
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
                rn3 rn3Var2 = (rn3) arrayList10.get(size10);
                hh9 hh9Var6 = rn3Var2.a;
                if (hh9Var6 != null) {
                    C(rn3Var2, hh9Var6);
                }
                hh9 hh9Var7 = rn3Var2.b;
                if (hh9Var7 != null) {
                    C(rn3Var2, hh9Var7);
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
            hh9 hh9Var = (hh9) obj;
            View view = hh9Var.a;
            this.x.add(hh9Var);
            if ((view instanceof ki3) && !this.A) {
                ki3 ki3Var = (ki3) view;
                ki3 ki3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == ki3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = ki3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = ki3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    ki3Var.setElevation(-1.0f);
                    ki3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(ki3Var, to.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new pn3(this, hh9Var, ki3Var, (byte) 0));
                    duration.start();
                    j2 = j;
                } else {
                    i = size;
                    j2 = j;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(ki3Var, View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new pn3(this, hh9Var, ki3Var, (byte) 1));
                    duration2.start();
                }
            } else {
                arrayList = arrayList2;
                i = size;
                j2 = j;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new qn3(this, hh9Var, animate, view)).start();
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
                public final nk3 b;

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
                                nk3 nk3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    sn3 sn3Var = (sn3) obj2;
                                    hh9 hh9Var2 = sn3Var.a;
                                    int i5 = sn3Var.b;
                                    int i6 = sn3Var.c;
                                    int i7 = sn3Var.d;
                                    int i8 = sn3Var.e;
                                    View view2 = hh9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        nk3Var.C = i6 - i8;
                                    } else {
                                        nk3Var.B = i10;
                                    }
                                    ki3 ki3Var3 = nk3Var.z;
                                    if (ki3Var3 != null) {
                                        if (nk3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ki3Var3.getMeasuredHeight();
                                            int i11 = nk3Var.B;
                                            nk3Var.C = measuredHeight3 - i11;
                                            nk3Var.z.setTopClip(i11);
                                            nk3Var.z.setBottomClip(nk3Var.C);
                                        } else if (nk3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ki3Var3.getMeasuredHeight() - nk3Var.C;
                                            nk3Var.B = measuredHeight4;
                                            nk3Var.z.setTopClip(measuredHeight4);
                                            nk3Var.z.setBottomClip(nk3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    nk3Var.w.add(hh9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new re3(nk3Var, hh9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList7.clear();
                                    nk3Var.t.remove(arrayList7);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                nk3 nk3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    rn3 rn3Var = (rn3) obj3;
                                    ArrayList arrayList8 = nk3Var2.y;
                                    hh9 hh9Var3 = rn3Var.a;
                                    hh9 hh9Var4 = rn3Var.b;
                                    if (hh9Var3 != null && hh9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = hh9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(hh9Var4.a, property, 1.0f));
                                        arrayList8.add(rn3Var.a);
                                        arrayList8.add(rn3Var.b);
                                        animatorSet.addListener(new g22(nk3Var2, rn3Var, hh9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList7.clear();
                                    nk3Var2.u.remove(arrayList7);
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
                public final nk3 b;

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
                                nk3 nk3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    sn3 sn3Var = (sn3) obj2;
                                    hh9 hh9Var2 = sn3Var.a;
                                    int i5 = sn3Var.b;
                                    int i6 = sn3Var.c;
                                    int i7 = sn3Var.d;
                                    int i8 = sn3Var.e;
                                    View view2 = hh9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        nk3Var.C = i6 - i8;
                                    } else {
                                        nk3Var.B = i10;
                                    }
                                    ki3 ki3Var3 = nk3Var.z;
                                    if (ki3Var3 != null) {
                                        if (nk3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ki3Var3.getMeasuredHeight();
                                            int i11 = nk3Var.B;
                                            nk3Var.C = measuredHeight3 - i11;
                                            nk3Var.z.setTopClip(i11);
                                            nk3Var.z.setBottomClip(nk3Var.C);
                                        } else if (nk3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ki3Var3.getMeasuredHeight() - nk3Var.C;
                                            nk3Var.B = measuredHeight4;
                                            nk3Var.z.setTopClip(measuredHeight4);
                                            nk3Var.z.setBottomClip(nk3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    nk3Var.w.add(hh9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new re3(nk3Var, hh9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList72.clear();
                                    nk3Var.t.remove(arrayList72);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                nk3 nk3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    rn3 rn3Var = (rn3) obj3;
                                    ArrayList arrayList8 = nk3Var2.y;
                                    hh9 hh9Var3 = rn3Var.a;
                                    hh9 hh9Var4 = rn3Var.b;
                                    if (hh9Var3 != null && hh9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = hh9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(hh9Var4.a, property, 1.0f));
                                        arrayList8.add(rn3Var.a);
                                        arrayList8.add(rn3Var.b);
                                        animatorSet.addListener(new g22(nk3Var2, rn3Var, hh9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList72.clear();
                                    nk3Var2.u.remove(arrayList72);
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
                        nk3 nk3Var = nk3.this;
                        if (i4 < size2) {
                            Object obj2 = arrayList9.get(i4);
                            i4++;
                            hh9 hh9Var2 = (hh9) obj2;
                            View view2 = hh9Var2.a;
                            nk3Var.v.add(hh9Var2);
                            ViewPropertyAnimator animate2 = view2.animate();
                            animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new qn3(nk3Var, hh9Var2, view2, animate2)).start();
                        } else {
                            arrayList9.clear();
                            nk3Var.s.remove(arrayList9);
                            return;
                        }
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override
    public final void p(hh9 hh9Var) {
        E(hh9Var);
        View view = hh9Var.a;
        if (!(view instanceof ki3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(hh9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((hh9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((hh9) arrayList.get(i)).a instanceof ki3) {
                    ((ki3) ((hh9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override
    public final boolean q(hh9 hh9Var, hh9 hh9Var2, r99 r99Var, int i, int i2, int i3, int i4) {
        View view = hh9Var.a;
        if (view instanceof ki3) {
            E(hh9Var);
            E(hh9Var2);
            View view2 = hh9Var2.a;
            view.setAlpha(1.0f);
            view2.setAlpha(0.0f);
            view2.setTranslationX(0.0f);
            ?? obj = new Object();
            obj.a = hh9Var;
            obj.b = hh9Var2;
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
    public final boolean r(hh9 hh9Var, r99 r99Var, int i, int i2, int i3, int i4) {
        View view = hh9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = hh9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(hh9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(hh9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        if (view2 instanceof ki3) {
            ((ki3) view2).setMoving(true);
        } else if (view2 instanceof xm3) {
            ((xm3) view2).a = true;
        }
        ?? obj = new Object();
        obj.a = hh9Var;
        obj.b = translationX;
        obj.c = translationY;
        obj.d = i3;
        obj.e = i4;
        this.q.add(obj);
        return true;
    }

    @Override
    public final void s(hh9 hh9Var, r99 r99Var) {
        E(hh9Var);
        this.o.add(hh9Var);
        if (!this.A) {
            ki3 ki3Var = null;
            int i = 0;
            while (true) {
                km3 km3Var = this.D;
                if (i >= km3Var.getChildCount()) {
                    break;
                }
                View childAt = km3Var.getChildAt(i);
                if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof ki3)) {
                    ki3Var = (ki3) childAt;
                }
                i++;
            }
            if (hh9Var.a == ki3Var) {
                this.z = ki3Var;
            }
        }
    }

    @Override
    public final void y() {
        nm3 nm3Var = this.E;
        if (nm3Var.c.K0() == 0) {
            View m = nm3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (nm3Var.w == 2) {
                nm3Var.w = (byte) 1;
            }
            sk3 sk3Var = nm3Var.n;
            if (sk3Var != null) {
                sk3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((hh9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
