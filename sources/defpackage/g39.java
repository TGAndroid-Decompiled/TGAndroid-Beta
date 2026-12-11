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
public abstract class g39 extends FrameLayout implements nu7 {
    public final ds0 a;
    public final brc b;
    public final beb c;
    public final f39 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final ok8 x;

    public g39(Context context, beb bebVar, final coa coaVar, ewb ewbVar) {
        super(context);
        this.w = new Rect();
        this.c = bebVar;
        Objects.requireNonNull(bebVar);
        this.x = new ok8(bebVar, (byte) 28);
        final doa doaVar = (doa) this;
        ds0 ds0Var = new ds0(doaVar, context, ewbVar, coaVar, (byte) 2);
        this.a = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        f39 f39Var = new f39(doaVar);
        this.d = f39Var;
        f39Var.a = bebVar.a();
        ds0Var.setAdapter(f39Var);
        ds0Var.setTranslationY(am.M(42.0f));
        brc k = ds0Var.k(10, true);
        this.b = k;
        k.i(jwb.vi, jwb.G6, jwb.ti, jwb.wi, jwb.s8);
        k.r = 12;
        k.setPreTabClick(new rkc() {
            @Override
            public final Object g(Integer num, Object obj) {
                meb storiesController;
                byte b = r3;
                final coa coaVar2 = coaVar;
                doa doaVar2 = doaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (doaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ck.P(coaVar2.a, coaVar2.b, coaVar2.c, new una(coaVar2, (byte) 1));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !doaVar2.f) {
                            final int intValue = num.intValue();
                            era eraVar = coaVar2.d;
                            e eVar = eraVar.y1;
                            storiesController = eraVar.getStoriesController();
                            if (storiesController.h(eraVar.m1)) {
                                uz5 K = uz5.K(eVar, view);
                                K.Z(new n19(coaVar2));
                                K.b(2131231771, jh6.M0(2131744374, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                eraVar.h(new q79(K, (byte) 13), eVar, eraVar.m1, intValue);
                                K.b(2131232126, jh6.M0(2131744369, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, jh6.M0(2131744366, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, jh6.M0(2131744372, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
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
        k.setOnTabLongClick(new rkc() {
            @Override
            public final Object g(Integer num, Object obj) {
                meb storiesController;
                byte b = r3;
                final coa coaVar2 = coaVar;
                doa doaVar2 = doaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (doaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ck.P(coaVar2.a, coaVar2.b, coaVar2.c, new una(coaVar2, (byte) 1));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !doaVar2.f) {
                            final int intValue = num.intValue();
                            era eraVar = coaVar2.d;
                            e eVar = eraVar.y1;
                            storiesController = eraVar.getStoriesController();
                            if (storiesController.h(eraVar.m1)) {
                                uz5 K = uz5.K(eVar, view);
                                K.Z(new n19(coaVar2));
                                K.b(2131231771, jh6.M0(2131744374, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                eraVar.h(new q79(K, (byte) 13), eVar, eraVar.m1, intValue);
                                K.b(2131232126, jh6.M0(2131744369, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, jh6.M0(2131744366, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, jh6.M0(2131744372, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        coa coaVar3 = coaVar2;
                                        switch (b2) {
                                            case 0:
                                                era eraVar2 = coaVar3.d;
                                                eraVar2.Y0(i, eraVar2.m1, eraVar2.y1);
                                                return;
                                            case 1:
                                                era eraVar3 = coaVar3.d;
                                                eraVar3.a1(i, eraVar3.m1, eraVar3.y1);
                                                return;
                                            case 2:
                                                coaVar3.d.s1(i);
                                                return;
                                            default:
                                                era eraVar4 = coaVar3.d;
                                                eraVar4.Z0(i, eraVar4.m1, eraVar4.y1);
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
        addView(k, b1f.e(-1, 42, 48));
        e(!bebVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((geb) obj).a));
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
        brc brcVar = this.b;
        if (brcVar != null) {
            i = brcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        beb bebVar = this.c;
        boolean a = bebVar.a();
        f39 f39Var = this.d;
        f39Var.a = a;
        this.a.l(true);
        e(!bebVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (f39Var.i(i2) != -1) {
                am.g3(new c39(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (brcVar != null && i > 0 && bebVar.b(i) == null) {
            brcVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            brc brcVar = this.b;
            brcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            era eraVar = ((doa) this).y;
            eraVar.setReorderSaveShown(z4);
            boolean z5 = true;
            eraVar.L1(true);
            eraVar.U0();
            if (!z) {
                am.r(this.x);
                int currentPosition = brcVar.getCurrentPosition();
                f39 f39Var = this.d;
                int f = f39Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                beb bebVar = this.c;
                if (!z2) {
                    if (z3) {
                        bebVar.e(this.h);
                    }
                } else if (z3) {
                    bebVar.f();
                    bebVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.l(z5);
                int i = f39Var.i(f);
                brcVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(r63.h);
        this.n.addUpdateListener(new e39(this, (byte) 0));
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
        beb bebVar = this.c;
        ru7.f(bebVar.a).b(this, ru7.m3);
        if (this.s != bebVar.h.isEmpty() && this.d.a == bebVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.c.a).n(this, ru7.m3);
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
            am.g3(new c39(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
