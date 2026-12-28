package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class al3 extends fua {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final vm3 D;
    public final ym3 E;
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
    public xi3 z;

    public al3(vm3 vm3Var, ym3 ym3Var) {
        this.E = ym3Var;
        this.m = false;
        this.D = vm3Var;
    }

    public final void A() {
        if (!k()) {
            e();
        }
    }

    public final void B(ArrayList arrayList, kg9 kg9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            do3 do3Var = (do3) arrayList.get(size);
            if (C(do3Var, kg9Var) && do3Var.a == null && do3Var.b == null) {
                arrayList.remove(do3Var);
            }
        }
    }

    public final boolean C(do3 do3Var, kg9 kg9Var) {
        if (do3Var.b == kg9Var) {
            do3Var.b = null;
        } else if (do3Var.a == kg9Var) {
            do3Var.a = null;
        } else {
            return false;
        }
        View view = kg9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(kg9Var);
        return true;
    }

    public final void D() {
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.z = null;
        this.A = false;
    }

    public final void E(kg9 kg9Var) {
        kg9Var.a.animate().setInterpolator(F);
        f(kg9Var);
    }

    @Override
    public final void f(kg9 kg9Var) {
        View view = kg9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((eo3) arrayList.get(size)).a == kg9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(kg9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, kg9Var);
        if (this.o.remove(kg9Var)) {
            if (view instanceof xi3) {
                ((xi3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(kg9Var);
        }
        if (this.p.remove(kg9Var)) {
            if (view instanceof xi3) {
                ((xi3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(kg9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, kg9Var);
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
                } else if (((eo3) arrayList5.get(size4)).a == kg9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(kg9Var);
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
            if (arrayList7.remove(kg9Var)) {
                if (view instanceof xi3) {
                    ((xi3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(kg9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(kg9Var);
        this.v.remove(kg9Var);
        this.y.remove(kg9Var);
        this.w.remove(kg9Var);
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
            eo3 eo3Var = (eo3) arrayList.get(size);
            View view = eo3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(eo3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            kg9 kg9Var = (kg9) arrayList2.get(size2);
            View view2 = kg9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(kg9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            kg9 kg9Var2 = (kg9) arrayList3.get(size3);
            View view3 = kg9Var2.a;
            if (view3 instanceof xi3) {
                ((xi3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(kg9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            do3 do3Var = (do3) arrayList4.get(size4);
            kg9 kg9Var3 = do3Var.a;
            if (kg9Var3 != null) {
                C(do3Var, kg9Var3);
            }
            kg9 kg9Var4 = do3Var.b;
            if (kg9Var4 != null) {
                C(do3Var, kg9Var4);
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
                eo3 eo3Var2 = (eo3) arrayList6.get(size6);
                View view4 = eo3Var2.a.a;
                view4.setTranslationY(0.0f);
                view4.setTranslationX(0.0f);
                v(eo3Var2.a);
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
                kg9 kg9Var5 = (kg9) arrayList8.get(size8);
                View view5 = kg9Var5.a;
                if (view5 instanceof xi3) {
                    ((xi3) view5).setClipProgress(0.0f);
                } else {
                    view5.setAlpha(1.0f);
                }
                u(kg9Var5);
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
                do3 do3Var2 = (do3) arrayList10.get(size10);
                kg9 kg9Var6 = do3Var2.a;
                if (kg9Var6 != null) {
                    C(do3Var2, kg9Var6);
                }
                kg9 kg9Var7 = do3Var2.b;
                if (kg9Var7 != null) {
                    C(do3Var2, kg9Var7);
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
            kg9 kg9Var = (kg9) obj;
            View view = kg9Var.a;
            this.x.add(kg9Var);
            if ((view instanceof xi3) && !this.A) {
                xi3 xi3Var = (xi3) view;
                xi3 xi3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == xi3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = xi3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = xi3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    xi3Var.setElevation(-1.0f);
                    xi3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(xi3Var, fp.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new bo3(this, kg9Var, xi3Var, (byte) 0));
                    duration.start();
                    j2 = j;
                } else {
                    i = size;
                    j2 = j;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(xi3Var, View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new bo3(this, kg9Var, xi3Var, (byte) 1));
                    duration2.start();
                }
            } else {
                arrayList = arrayList2;
                i = size;
                j2 = j;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new co3(this, kg9Var, animate, view)).start();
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
                public final al3 b;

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
                                al3 al3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    eo3 eo3Var = (eo3) obj2;
                                    kg9 kg9Var2 = eo3Var.a;
                                    int i5 = eo3Var.b;
                                    int i6 = eo3Var.c;
                                    int i7 = eo3Var.d;
                                    int i8 = eo3Var.e;
                                    View view2 = kg9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        al3Var.C = i6 - i8;
                                    } else {
                                        al3Var.B = i10;
                                    }
                                    xi3 xi3Var3 = al3Var.z;
                                    if (xi3Var3 != null) {
                                        if (al3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = xi3Var3.getMeasuredHeight();
                                            int i11 = al3Var.B;
                                            al3Var.C = measuredHeight3 - i11;
                                            al3Var.z.setTopClip(i11);
                                            al3Var.z.setBottomClip(al3Var.C);
                                        } else if (al3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = xi3Var3.getMeasuredHeight() - al3Var.C;
                                            al3Var.B = measuredHeight4;
                                            al3Var.z.setTopClip(measuredHeight4);
                                            al3Var.z.setBottomClip(al3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    al3Var.w.add(kg9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new me3(al3Var, kg9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList7.clear();
                                    al3Var.t.remove(arrayList7);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                al3 al3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    do3 do3Var = (do3) obj3;
                                    ArrayList arrayList8 = al3Var2.y;
                                    kg9 kg9Var3 = do3Var.a;
                                    kg9 kg9Var4 = do3Var.b;
                                    if (kg9Var3 != null && kg9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = kg9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(kg9Var4.a, property, 1.0f));
                                        arrayList8.add(do3Var.a);
                                        arrayList8.add(do3Var.b);
                                        animatorSet.addListener(new c22(al3Var2, do3Var, kg9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList7.clear();
                                    al3Var2.u.remove(arrayList7);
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
                public final al3 b;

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
                                al3 al3Var = this.b;
                                if (i4 < size2) {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    eo3 eo3Var = (eo3) obj2;
                                    kg9 kg9Var2 = eo3Var.a;
                                    int i5 = eo3Var.b;
                                    int i6 = eo3Var.c;
                                    int i7 = eo3Var.d;
                                    int i8 = eo3Var.e;
                                    View view2 = kg9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        al3Var.C = i6 - i8;
                                    } else {
                                        al3Var.B = i10;
                                    }
                                    xi3 xi3Var3 = al3Var.z;
                                    if (xi3Var3 != null) {
                                        if (al3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = xi3Var3.getMeasuredHeight();
                                            int i11 = al3Var.B;
                                            al3Var.C = measuredHeight3 - i11;
                                            al3Var.z.setTopClip(i11);
                                            al3Var.z.setBottomClip(al3Var.C);
                                        } else if (al3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = xi3Var3.getMeasuredHeight() - al3Var.C;
                                            al3Var.B = measuredHeight4;
                                            al3Var.z.setTopClip(measuredHeight4);
                                            al3Var.z.setBottomClip(al3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    al3Var.w.add(kg9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new me3(al3Var, kg9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                } else {
                                    arrayList72.clear();
                                    al3Var.t.remove(arrayList72);
                                    return;
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                al3 al3Var2 = this.b;
                                if (i12 < size3) {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    do3 do3Var = (do3) obj3;
                                    ArrayList arrayList8 = al3Var2.y;
                                    kg9 kg9Var3 = do3Var.a;
                                    kg9 kg9Var4 = do3Var.b;
                                    if (kg9Var3 != null && kg9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = kg9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, property, 0.0f), ObjectAnimator.ofFloat(kg9Var4.a, property, 1.0f));
                                        arrayList8.add(do3Var.a);
                                        arrayList8.add(do3Var.b);
                                        animatorSet.addListener(new c22(al3Var2, do3Var, kg9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                } else {
                                    arrayList72.clear();
                                    al3Var2.u.remove(arrayList72);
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
                        al3 al3Var = al3.this;
                        if (i4 < size2) {
                            Object obj2 = arrayList9.get(i4);
                            i4++;
                            kg9 kg9Var2 = (kg9) obj2;
                            View view2 = kg9Var2.a;
                            al3Var.v.add(kg9Var2);
                            ViewPropertyAnimator animate2 = view2.animate();
                            animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new co3(al3Var, kg9Var2, view2, animate2)).start();
                        } else {
                            arrayList9.clear();
                            al3Var.s.remove(arrayList9);
                            return;
                        }
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override
    public final void p(kg9 kg9Var) {
        E(kg9Var);
        View view = kg9Var.a;
        if (!(view instanceof xi3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(kg9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((kg9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((kg9) arrayList.get(i)).a instanceof xi3) {
                    ((xi3) ((kg9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override
    public final boolean q(kg9 kg9Var, kg9 kg9Var2, b99 b99Var, int i, int i2, int i3, int i4) {
        View view = kg9Var.a;
        if (view instanceof xi3) {
            E(kg9Var);
            E(kg9Var2);
            View view2 = kg9Var2.a;
            view.setAlpha(1.0f);
            view2.setAlpha(0.0f);
            view2.setTranslationX(0.0f);
            ?? obj = new Object();
            obj.a = kg9Var;
            obj.b = kg9Var2;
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
    public final boolean r(kg9 kg9Var, b99 b99Var, int i, int i2, int i3, int i4) {
        View view = kg9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = kg9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(kg9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(kg9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        if (view2 instanceof xi3) {
            ((xi3) view2).setMoving(true);
        } else if (view2 instanceof jn3) {
            ((jn3) view2).a = true;
        }
        ?? obj = new Object();
        obj.a = kg9Var;
        obj.b = translationX;
        obj.c = translationY;
        obj.d = i3;
        obj.e = i4;
        this.q.add(obj);
        return true;
    }

    @Override
    public final void s(kg9 kg9Var, b99 b99Var) {
        E(kg9Var);
        this.o.add(kg9Var);
        if (!this.A) {
            xi3 xi3Var = null;
            int i = 0;
            while (true) {
                vm3 vm3Var = this.D;
                if (i >= vm3Var.getChildCount()) {
                    break;
                }
                View childAt = vm3Var.getChildAt(i);
                if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof xi3)) {
                    xi3Var = (xi3) childAt;
                }
                i++;
            }
            if (kg9Var.a == xi3Var) {
                this.z = xi3Var;
            }
        }
    }

    @Override
    public final void y() {
        ym3 ym3Var = this.E;
        if (ym3Var.c.K0() == 0) {
            View m = ym3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (ym3Var.w == 2) {
                ym3Var.w = (byte) 1;
            }
            fl3 fl3Var = ym3Var.n;
            if (fl3Var != null) {
                fl3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((kg9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
