package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public abstract class tc9 extends FrameLayout implements a38 {
    public final ot0 a;
    public final epe b;
    public final bpb c;
    public final sc9 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final d99 x;

    public tc9(Context context, bpb bpbVar, final wya wyaVar, krd krdVar) {
        super(context);
        this.w = new Rect();
        this.c = bpbVar;
        Objects.requireNonNull(bpbVar);
        this.x = new d99(bpbVar, (byte) 6);
        final xya xyaVar = (xya) this;
        ot0 ot0Var = new ot0(xyaVar, context, krdVar, wyaVar, (byte) 2);
        this.a = ot0Var;
        ot0Var.setAllowDisallowInterceptTouch(true);
        sc9 sc9Var = new sc9(xyaVar);
        this.d = sc9Var;
        sc9Var.a = bpbVar.a();
        ot0Var.setAdapter(sc9Var);
        ot0Var.setTranslationY(an.M(42.0f));
        epe k = ot0Var.k(10, true);
        this.b = k;
        k.i(ord.pi, ord.A6, ord.ni, ord.qi, ord.m8);
        k.r = 12;
        k.setPreTabClick(new khe() {
            @Override
            public final Object h(Integer num, Object obj) {
                npb storiesController;
                byte b = r3;
                final wya wyaVar2 = wyaVar;
                xya xyaVar2 = xyaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (xyaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dl.P(wyaVar2.a, wyaVar2.b, wyaVar2.c, new qha(wyaVar2, (byte) 6));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !xyaVar2.f) {
                            final int intValue = num.intValue();
                            s1b s1bVar = wyaVar2.d;
                            e eVar = s1bVar.k1;
                            storiesController = s1bVar.getStoriesController();
                            if (storiesController.h(s1bVar.c1)) {
                                y66 K = y66.K(eVar, view);
                                K.Z(new ya9(wyaVar2));
                                K.b(2131231776, qo6.M0(2131744251, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                s1bVar.h(new c89(K, (byte) 15), eVar, s1bVar.c1, intValue);
                                K.b(2131232131, qo6.M0(2131744246, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, qo6.M0(2131744243, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, qo6.M0(2131744249, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        k.setOnTabLongClick(new khe() {
            @Override
            public final Object h(Integer num, Object obj) {
                npb storiesController;
                byte b = r3;
                final wya wyaVar2 = wyaVar;
                xya xyaVar2 = xyaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (xyaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dl.P(wyaVar2.a, wyaVar2.b, wyaVar2.c, new qha(wyaVar2, (byte) 6));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !xyaVar2.f) {
                            final int intValue = num.intValue();
                            s1b s1bVar = wyaVar2.d;
                            e eVar = s1bVar.k1;
                            storiesController = s1bVar.getStoriesController();
                            if (storiesController.h(s1bVar.c1)) {
                                y66 K = y66.K(eVar, view);
                                K.Z(new ya9(wyaVar2));
                                K.b(2131231776, qo6.M0(2131744251, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                s1bVar.h(new c89(K, (byte) 15), eVar, s1bVar.c1, intValue);
                                K.b(2131232131, qo6.M0(2131744246, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, qo6.M0(2131744243, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, qo6.M0(2131744249, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        wya wyaVar3 = wyaVar2;
                                        switch (b2) {
                                            case 0:
                                                s1b s1bVar2 = wyaVar3.d;
                                                s1bVar2.a1(i, s1bVar2.c1, s1bVar2.k1);
                                                return;
                                            case 1:
                                                s1b s1bVar3 = wyaVar3.d;
                                                s1bVar3.c1(i, s1bVar3.c1, s1bVar3.k1);
                                                return;
                                            case 2:
                                                wyaVar3.d.u1(i);
                                                return;
                                            default:
                                                s1b s1bVar4 = wyaVar3.d;
                                                s1bVar4.b1(i, s1bVar4.c1, s1bVar4.k1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        addView(k, tzg.e(-1, 42, 48));
        e(!bpbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((gpb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        if (this.f && (arrayList = this.h) != null && !arrayList.equals(getAlbumIds())) {
            return true;
        }
        return false;
    }

    public final void b() {
        int i;
        epe epeVar = this.b;
        if (epeVar != null) {
            i = epeVar.getCurrentTabId();
        } else {
            i = 0;
        }
        bpb bpbVar = this.c;
        boolean a = bpbVar.a();
        sc9 sc9Var = this.d;
        sc9Var.a = a;
        this.a.m(true);
        e(!bpbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (sc9Var.i(i2) != -1) {
                an.i3(new qc9(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (epeVar != null && i > 0 && bpbVar.b(i) == null) {
            epeVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            epe epeVar = this.b;
            epeVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            s1b s1bVar = ((xya) this).y;
            s1bVar.setReorderSaveShown(z4);
            boolean z5 = true;
            s1bVar.L1(true);
            s1bVar.W0();
            if (!z) {
                an.r(this.x);
                int currentPosition = epeVar.getCurrentPosition();
                sc9 sc9Var = this.d;
                int f = sc9Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                bpb bpbVar = this.c;
                if (!z2) {
                    if (z3) {
                        bpbVar.e(this.h);
                    }
                } else if (z3) {
                    bpbVar.f();
                    bpbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.m(z5);
                int i = sc9Var.i(f);
                epeVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
            b();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.s && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void e(boolean z, boolean z2, boolean z3) {
        if (this.s == z && !z3) {
            return;
        }
        this.s = z;
        setEnabled(z);
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.r = f;
            c();
            return;
        }
        float f2 = this.r;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.n = ofFloat;
        ofFloat.setDuration(480L);
        this.n.setInterpolator(d93.h);
        this.n.addUpdateListener(new d79(this, (byte) 4));
        this.n.start();
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.r;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.r;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bpb bpbVar = this.c;
        e38.f(bpbVar.a).b(this, e38.p3);
        if (this.s != bpbVar.h.isEmpty() && this.d.a == bpbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.c.a).n(this, e38.p3);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            an.i3(new qc9(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
