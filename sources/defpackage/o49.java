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
public abstract class o49 extends FrameLayout implements qv7 {
    public final ds0 a;
    public final gtc b;
    public final tfb c;
    public final n49 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final j49 x;

    public o49(Context context, tfb tfbVar, final rpa rpaVar, cyb cybVar) {
        super(context);
        this.w = new Rect();
        this.c = tfbVar;
        Objects.requireNonNull(tfbVar);
        this.x = new j49(tfbVar, (byte) 1);
        final spa spaVar = (spa) this;
        ds0 ds0Var = new ds0(spaVar, context, cybVar, rpaVar, (byte) 2);
        this.a = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        n49 n49Var = new n49(spaVar);
        this.d = n49Var;
        n49Var.a = tfbVar.a();
        ds0Var.setAdapter(n49Var);
        ds0Var.setTranslationY(bm.M(42.0f));
        gtc l = ds0Var.l(10, true);
        this.b = l;
        l.i(gyb.pi, gyb.A6, gyb.ni, gyb.qi, gyb.m8);
        l.r = 12;
        l.setPreTabClick(new wmc() {
            @Override
            public final Object f(Integer num, Object obj) {
                egb storiesController;
                byte b = r3;
                final rpa rpaVar2 = rpaVar;
                spa spaVar2 = spaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (spaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(rpaVar2.a, rpaVar2.b, rpaVar2.c, new ppa(rpaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !spaVar2.f) {
                            final int intValue = num.intValue();
                            tsa tsaVar = rpaVar2.d;
                            e eVar = tsaVar.y1;
                            storiesController = tsaVar.getStoriesController();
                            if (storiesController.h(tsaVar.m1)) {
                                v06 K = v06.K(eVar, view);
                                K.Z(new w29(rpaVar2));
                                K.b(2131231771, ki6.M0(2131744358, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                tsaVar.h(new lv8(K, (byte) 15), eVar, tsaVar.m1, intValue);
                                K.b(2131232126, ki6.M0(2131744353, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, ki6.M0(2131744350, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, ki6.M0(2131744356, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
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
        l.setOnTabLongClick(new wmc() {
            @Override
            public final Object f(Integer num, Object obj) {
                egb storiesController;
                byte b = r3;
                final rpa rpaVar2 = rpaVar;
                spa spaVar2 = spaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (spaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(rpaVar2.a, rpaVar2.b, rpaVar2.c, new ppa(rpaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !spaVar2.f) {
                            final int intValue = num.intValue();
                            tsa tsaVar = rpaVar2.d;
                            e eVar = tsaVar.y1;
                            storiesController = tsaVar.getStoriesController();
                            if (storiesController.h(tsaVar.m1)) {
                                v06 K = v06.K(eVar, view);
                                K.Z(new w29(rpaVar2));
                                K.b(2131231771, ki6.M0(2131744358, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                tsaVar.h(new lv8(K, (byte) 15), eVar, tsaVar.m1, intValue);
                                K.b(2131232126, ki6.M0(2131744353, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, ki6.M0(2131744350, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, ki6.M0(2131744356, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        rpa rpaVar3 = rpaVar2;
                                        switch (b2) {
                                            case 0:
                                                tsa tsaVar2 = rpaVar3.d;
                                                tsaVar2.Y0(i, tsaVar2.m1, tsaVar2.y1);
                                                return;
                                            case 1:
                                                tsa tsaVar3 = rpaVar3.d;
                                                tsaVar3.a1(i, tsaVar3.m1, tsaVar3.y1);
                                                return;
                                            case 2:
                                                rpaVar3.d.s1(i);
                                                return;
                                            default:
                                                tsa tsaVar4 = rpaVar3.d;
                                                tsaVar4.Z0(i, tsaVar4.m1, tsaVar4.y1);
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
        addView(l, l3f.e(-1, 42, 48));
        e(!tfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((yfb) obj).a));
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
        gtc gtcVar = this.b;
        if (gtcVar != null) {
            i = gtcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        tfb tfbVar = this.c;
        boolean a = tfbVar.a();
        n49 n49Var = this.d;
        n49Var.a = a;
        this.a.m(true);
        e(!tfbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (n49Var.i(i2) != -1) {
                bm.g3(new l49(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (gtcVar != null && i > 0 && tfbVar.b(i) == null) {
            gtcVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            gtc gtcVar = this.b;
            gtcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            tsa tsaVar = ((spa) this).y;
            tsaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            tsaVar.L1(true);
            tsaVar.U0();
            if (!z) {
                bm.r(this.x);
                int currentPosition = gtcVar.getCurrentPosition();
                n49 n49Var = this.d;
                int f = n49Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                tfb tfbVar = this.c;
                if (!z2) {
                    if (z3) {
                        tfbVar.e(this.h);
                    }
                } else if (z3) {
                    tfbVar.f();
                    tfbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.m(z5);
                int i = n49Var.i(f);
                gtcVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(f73.h);
        this.n.addUpdateListener(new h29(this, (byte) 1));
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
        tfb tfbVar = this.c;
        uv7.f(tfbVar.a).b(this, uv7.m3);
        if (this.s != tfbVar.h.isEmpty() && this.d.a == tfbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.c.a).n(this, uv7.m3);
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
            bm.g3(new l49(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
