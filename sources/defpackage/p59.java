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
public abstract class p59 extends FrameLayout implements ax7 {
    public final qs0 a;
    public final pjf b;
    public final lfb c;
    public final o59 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final gz8 x;

    public p59(Context context, lfb lfbVar, final zzf zzfVar, ule uleVar) {
        super(context);
        this.w = new Rect();
        this.c = lfbVar;
        Objects.requireNonNull(lfbVar);
        this.x = new gz8(lfbVar, (byte) 11);
        final gqa gqaVar = (gqa) this;
        qs0 qs0Var = new qs0(gqaVar, context, uleVar, zzfVar, (byte) 2);
        this.a = qs0Var;
        qs0Var.setAllowDisallowInterceptTouch(true);
        o59 o59Var = new o59(gqaVar);
        this.d = o59Var;
        o59Var.a = lfbVar.a();
        qs0Var.setAdapter(o59Var);
        qs0Var.setTranslationY(nm.M(42.0f));
        pjf l = qs0Var.l(10, true);
        this.b = l;
        l.i(yle.pi, yle.A6, yle.ni, yle.qi, yle.m8);
        l.r = 12;
        l.setPreTabClick(new obf() {
            @Override
            public final Object h(Integer num, Object obj) {
                xfb storiesController;
                byte b = r3;
                final zzf zzfVar2 = zzfVar;
                gqa gqaVar2 = gqaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (gqaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qk.P((Context) zzfVar2.b, (e) zzfVar2.c, (ule) zzfVar2.d, new w6a(zzfVar2, (byte) 8));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gqaVar2.f) {
                            nsa nsaVar = (nsa) zzfVar2.e;
                            e eVar = nsaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.c1)) {
                                h16 K = h16.K(eVar, view);
                                K.Z(new w39(zzfVar2));
                                K.b(2131231776, fj6.M0(2131744218, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new hj8(K, (byte) 18), eVar, nsaVar.c1, intValue);
                                K.b(2131232131, fj6.M0(2131744213, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, fj6.M0(2131744210, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, fj6.M0(2131744216, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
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
        l.setOnTabLongClick(new obf() {
            @Override
            public final Object h(Integer num, Object obj) {
                xfb storiesController;
                byte b = r3;
                final zzf zzfVar2 = zzfVar;
                gqa gqaVar2 = gqaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (gqaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            qk.P((Context) zzfVar2.b, (e) zzfVar2.c, (ule) zzfVar2.d, new w6a(zzfVar2, (byte) 8));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gqaVar2.f) {
                            nsa nsaVar = (nsa) zzfVar2.e;
                            e eVar = nsaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.c1)) {
                                h16 K = h16.K(eVar, view);
                                K.Z(new w39(zzfVar2));
                                K.b(2131231776, fj6.M0(2131744218, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new hj8(K, (byte) 18), eVar, nsaVar.c1, intValue);
                                K.b(2131232131, fj6.M0(2131744213, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, fj6.M0(2131744210, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, fj6.M0(2131744216, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        zzf zzfVar3 = zzfVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = (nsa) zzfVar3.e;
                                                nsaVar2.b1(i, nsaVar2.c1, nsaVar2.k1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = (nsa) zzfVar3.e;
                                                nsaVar3.d1(i, nsaVar3.c1, nsaVar3.k1);
                                                return;
                                            case 2:
                                                ((nsa) zzfVar3.e).v1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = (nsa) zzfVar3.e;
                                                nsaVar4.c1(i, nsaVar4.c1, nsaVar4.k1);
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
        addView(l, euh.e(-1, 42, 48));
        e(!lfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((qfb) obj).a));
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
        pjf pjfVar = this.b;
        if (pjfVar != null) {
            i = pjfVar.getCurrentTabId();
        } else {
            i = 0;
        }
        lfb lfbVar = this.c;
        boolean a = lfbVar.a();
        o59 o59Var = this.d;
        o59Var.a = a;
        this.a.n(true);
        e(!lfbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (o59Var.i(i2) != -1) {
                nm.i3(new m59(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (pjfVar != null && i > 0 && lfbVar.b(i) == null) {
            pjfVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            pjf pjfVar = this.b;
            pjfVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            nsa nsaVar = ((gqa) this).y;
            nsaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            nsaVar.M1(true);
            nsaVar.X0();
            if (!z) {
                nm.r(this.x);
                int currentPosition = pjfVar.getCurrentPosition();
                o59 o59Var = this.d;
                int f = o59Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                lfb lfbVar = this.c;
                if (!z2) {
                    if (z3) {
                        lfbVar.e(this.h);
                    }
                } else if (z3) {
                    lfbVar.f();
                    lfbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.n(z5);
                int i = o59Var.i(f);
                pjfVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(i63.h);
        this.n.addUpdateListener(new h09(this, (byte) 4));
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
        lfb lfbVar = this.c;
        ex7.f(lfbVar.a).b(this, ex7.p3);
        if (this.s != lfbVar.h.isEmpty() && this.d.a == lfbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.c.a).n(this, ex7.p3);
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
            nm.i3(new m59(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
