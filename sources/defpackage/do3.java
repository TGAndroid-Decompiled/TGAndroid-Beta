package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class do3 extends o4b {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final aq3 D;
    public final dq3 E;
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
    public am3 z;

    public do3(aq3 aq3Var, dq3 dq3Var) {
        this.E = dq3Var;
        this.m = false;
        this.D = aq3Var;
    }

    public final void A() {
        if (!k()) {
            e();
        }
    }

    public final void B(ArrayList arrayList, vo9 vo9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ir3 ir3Var = (ir3) arrayList.get(size);
            if (C(ir3Var, vo9Var) && ir3Var.a == null && ir3Var.b == null) {
                arrayList.remove(ir3Var);
            }
        }
    }

    public final boolean C(ir3 ir3Var, vo9 vo9Var) {
        if (ir3Var.b == vo9Var) {
            ir3Var.b = null;
        } else if (ir3Var.a == vo9Var) {
            ir3Var.a = null;
        } else {
            return false;
        }
        View view = vo9Var.a;
        View view2 = vo9Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        d(vo9Var);
        return true;
    }

    public final void D() {
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.z = null;
        this.A = false;
    }

    public final void E(vo9 vo9Var) {
        vo9Var.a.animate().setInterpolator(F);
        f(vo9Var);
    }

    @Override
    public final void f(vo9 vo9Var) {
        View view = vo9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((jr3) arrayList.get(size)).a == vo9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(vo9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, vo9Var);
        if (this.o.remove(vo9Var)) {
            if (view instanceof am3) {
                ((am3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(vo9Var);
        }
        if (this.p.remove(vo9Var)) {
            if (view instanceof am3) {
                ((am3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(vo9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, vo9Var);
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
                } else if (((jr3) arrayList5.get(size4)).a == vo9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(vo9Var);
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
            if (arrayList7.remove(vo9Var)) {
                if (view instanceof am3) {
                    ((am3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(vo9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(vo9Var);
        this.v.remove(vo9Var);
        this.y.remove(vo9Var);
        this.w.remove(vo9Var);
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
            jr3 jr3Var = (jr3) arrayList.get(size);
            View view = jr3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(jr3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            vo9 vo9Var = (vo9) arrayList2.get(size2);
            View view2 = vo9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(vo9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            vo9 vo9Var2 = (vo9) arrayList3.get(size3);
            View view3 = vo9Var2.a;
            if (view3 instanceof am3) {
                ((am3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(vo9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ir3 ir3Var = (ir3) arrayList4.get(size4);
            vo9 vo9Var3 = ir3Var.a;
            if (vo9Var3 != null) {
                C(ir3Var, vo9Var3);
            }
            vo9 vo9Var4 = ir3Var.b;
            if (vo9Var4 != null) {
                C(ir3Var, vo9Var4);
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
                jr3 jr3Var2 = (jr3) arrayList6.get(size6);
                View view4 = jr3Var2.a.a;
                view4.setTranslationY(0.0f);
                view4.setTranslationX(0.0f);
                v(jr3Var2.a);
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
                vo9 vo9Var5 = (vo9) arrayList8.get(size8);
                View view5 = vo9Var5.a;
                if (view5 instanceof am3) {
                    ((am3) view5).setClipProgress(0.0f);
                } else {
                    view5.setAlpha(1.0f);
                }
                u(vo9Var5);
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
                ir3 ir3Var2 = (ir3) arrayList10.get(size10);
                vo9 vo9Var6 = ir3Var2.a;
                if (vo9Var6 != null) {
                    C(ir3Var2, vo9Var6);
                }
                vo9 vo9Var7 = ir3Var2.b;
                if (vo9Var7 != null) {
                    C(ir3Var2, vo9Var7);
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
            vo9 vo9Var = (vo9) obj;
            View view = vo9Var.a;
            this.x.add(vo9Var);
            if ((view instanceof am3) && !this.A) {
                am3 am3Var = (am3) view;
                am3 am3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == am3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = am3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = am3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    am3Var.setElevation(-1.0f);
                    am3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(am3Var, up.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new gr3(this, vo9Var, am3Var, (byte) 0));
                    duration.start();
                    j2 = j;
                } else {
                    i = size;
                    j2 = j;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(am3Var, View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new gr3(this, vo9Var, am3Var, (byte) 1));
                    duration2.start();
                }
            } else {
                arrayList = arrayList2;
                i = size;
                j2 = j;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new hr3(this, vo9Var, animate, view)).start();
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
                public final do3 b;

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
                                do3 do3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    jr3 jr3Var = (jr3) obj2;
                                    vo9 vo9Var2 = jr3Var.a;
                                    int i5 = jr3Var.b;
                                    int i6 = jr3Var.c;
                                    int i7 = jr3Var.d;
                                    int i8 = jr3Var.e;
                                    View view2 = vo9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        do3Var.C = i6 - i8;
                                    } else {
                                        do3Var.B = i10;
                                    }
                                    am3 am3Var3 = do3Var.z;
                                    if (am3Var3 != null) {
                                        if (do3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = am3Var3.getMeasuredHeight();
                                            int i11 = do3Var.B;
                                            do3Var.C = measuredHeight3 - i11;
                                            do3Var.z.setTopClip(i11);
                                            do3Var.z.setBottomClip(do3Var.C);
                                        } else if (do3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = am3Var3.getMeasuredHeight() - do3Var.C;
                                            do3Var.B = measuredHeight4;
                                            do3Var.z.setTopClip(measuredHeight4);
                                            do3Var.z.setBottomClip(do3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    do3Var.w.add(vo9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new nh3(do3Var, vo9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList7.clear();
                                    do3Var.t.remove(arrayList7);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                do3 do3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    ir3 ir3Var = (ir3) obj3;
                                    ArrayList arrayList8 = do3Var2.y;
                                    vo9 vo9Var3 = ir3Var.a;
                                    vo9 vo9Var4 = ir3Var.b;
                                    if (vo9Var3 != null && vo9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = vo9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(vo9Var4.a, property, 1.0f));
                                        arrayList8.add(ir3Var.a);
                                        arrayList8.add(ir3Var.b);
                                        animatorSet.addListener(new d42(do3Var2, ir3Var, vo9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList7.clear();
                                    do3Var2.u.remove(arrayList7);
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
                public final do3 b;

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
                                do3 do3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    jr3 jr3Var = (jr3) obj2;
                                    vo9 vo9Var2 = jr3Var.a;
                                    int i5 = jr3Var.b;
                                    int i6 = jr3Var.c;
                                    int i7 = jr3Var.d;
                                    int i8 = jr3Var.e;
                                    View view2 = vo9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        do3Var.C = i6 - i8;
                                    } else {
                                        do3Var.B = i10;
                                    }
                                    am3 am3Var3 = do3Var.z;
                                    if (am3Var3 != null) {
                                        if (do3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = am3Var3.getMeasuredHeight();
                                            int i11 = do3Var.B;
                                            do3Var.C = measuredHeight3 - i11;
                                            do3Var.z.setTopClip(i11);
                                            do3Var.z.setBottomClip(do3Var.C);
                                        } else if (do3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = am3Var3.getMeasuredHeight() - do3Var.C;
                                            do3Var.B = measuredHeight4;
                                            do3Var.z.setTopClip(measuredHeight4);
                                            do3Var.z.setBottomClip(do3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    do3Var.w.add(vo9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new nh3(do3Var, vo9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList72.clear();
                                    do3Var.t.remove(arrayList72);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                do3 do3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    ir3 ir3Var = (ir3) obj3;
                                    ArrayList arrayList8 = do3Var2.y;
                                    vo9 vo9Var3 = ir3Var.a;
                                    vo9 vo9Var4 = ir3Var.b;
                                    if (vo9Var3 != null && vo9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = vo9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(vo9Var4.a, property, 1.0f));
                                        arrayList8.add(ir3Var.a);
                                        arrayList8.add(ir3Var.b);
                                        animatorSet.addListener(new d42(do3Var2, ir3Var, vo9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList72.clear();
                                    do3Var2.u.remove(arrayList72);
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
                        do3 do3Var = do3.this;
                        if (i4 < size2) {
                            Object obj2 = arrayList9.get(i4);
                            i4++;
                            vo9 vo9Var2 = (vo9) obj2;
                            View view2 = vo9Var2.a;
                            do3Var.v.add(vo9Var2);
                            ViewPropertyAnimator animate2 = view2.animate();
                            animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new hr3(do3Var, vo9Var2, view2, animate2)).start();
                        } else {
                            arrayList9.clear();
                            do3Var.s.remove(arrayList9);
                            return;
                        }
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override
    public final void p(vo9 vo9Var) {
        E(vo9Var);
        View view = vo9Var.a;
        if (!(view instanceof am3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(vo9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((vo9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((vo9) arrayList.get(i)).a instanceof am3) {
                    ((am3) ((vo9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override
    public final boolean q(vo9 vo9Var, vo9 vo9Var2, gh9 gh9Var, int i, int i2, int i3, int i4) {
        View view = vo9Var.a;
        if (view instanceof am3) {
            E(vo9Var);
            E(vo9Var2);
            View view2 = vo9Var2.a;
            view.setAlpha(1.0f);
            view2.setAlpha(0.0f);
            view2.setTranslationX(0.0f);
            ?? obj = new Object();
            obj.a = vo9Var;
            obj.b = vo9Var2;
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
    public final boolean r(vo9 vo9Var, gh9 gh9Var, int i, int i2, int i3, int i4) {
        View view = vo9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = vo9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(vo9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(vo9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        if (view2 instanceof am3) {
            ((am3) view2).setMoving(true);
        } else if (view2 instanceof oq3) {
            ((oq3) view2).a = true;
        }
        ?? obj = new Object();
        obj.a = vo9Var;
        obj.b = translationX;
        obj.c = translationY;
        obj.d = i3;
        obj.e = i4;
        this.q.add(obj);
        return true;
    }

    @Override
    public final void s(vo9 vo9Var, gh9 gh9Var) {
        E(vo9Var);
        this.o.add(vo9Var);
        if (!this.A) {
            am3 am3Var = null;
            int i = 0;
            while (true) {
                aq3 aq3Var = this.D;
                if (i >= aq3Var.getChildCount()) {
                    break;
                }
                View childAt = aq3Var.getChildAt(i);
                if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof am3)) {
                    am3Var = (am3) childAt;
                }
                i++;
            }
            if (vo9Var.a == am3Var) {
                this.z = am3Var;
            }
        }
    }

    @Override
    public final void y() {
        dq3 dq3Var = this.E;
        if (dq3Var.c.K0() == 0) {
            View m = dq3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (dq3Var.w == 2) {
                dq3Var.w = (byte) 1;
            }
            io3 io3Var = dq3Var.n;
            if (io3Var != null) {
                io3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((vo9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
