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
public abstract class l49 extends FrameLayout implements nv7 {
    public final ds0 a;
    public final ctc b;
    public final qfb c;
    public final k49 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final i49 x;

    public l49(Context context, qfb qfbVar, final opa opaVar, yxb yxbVar) {
        super(context);
        this.w = new Rect();
        this.c = qfbVar;
        Objects.requireNonNull(qfbVar);
        this.x = new i49(qfbVar, (byte) 0);
        final ppa ppaVar = (ppa) this;
        ds0 ds0Var = new ds0(ppaVar, context, yxbVar, opaVar, (byte) 2);
        this.a = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        k49 k49Var = new k49(ppaVar);
        this.d = k49Var;
        k49Var.a = qfbVar.a();
        ds0Var.setAdapter(k49Var);
        ds0Var.setTranslationY(bm.M(42.0f));
        ctc l = ds0Var.l(10, true);
        this.b = l;
        l.i(cyb.pi, cyb.A6, cyb.ni, cyb.qi, cyb.m8);
        l.r = 12;
        l.setPreTabClick(new rmc() {
            @Override
            public final Object f(Integer num, Object obj) {
                bgb storiesController;
                byte b = r3;
                final opa opaVar2 = opaVar;
                ppa ppaVar2 = ppaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ppaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(opaVar2.a, opaVar2.b, opaVar2.c, new mpa(opaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ppaVar2.f) {
                            final int intValue = num.intValue();
                            qsa qsaVar = opaVar2.d;
                            e eVar = qsaVar.y1;
                            storiesController = qsaVar.getStoriesController();
                            if (storiesController.h(qsaVar.m1)) {
                                s06 K = s06.K(eVar, view);
                                K.Z(new t29(opaVar2));
                                K.b(2131231771, hi6.M0(2131744358, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                qsaVar.h(new iv8(K, (byte) 15), eVar, qsaVar.m1, intValue);
                                K.b(2131232126, hi6.M0(2131744353, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, hi6.M0(2131744350, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, hi6.M0(2131744356, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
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
        l.setOnTabLongClick(new rmc() {
            @Override
            public final Object f(Integer num, Object obj) {
                bgb storiesController;
                byte b = r3;
                final opa opaVar2 = opaVar;
                ppa ppaVar2 = ppaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ppaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(opaVar2.a, opaVar2.b, opaVar2.c, new mpa(opaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ppaVar2.f) {
                            final int intValue = num.intValue();
                            qsa qsaVar = opaVar2.d;
                            e eVar = qsaVar.y1;
                            storiesController = qsaVar.getStoriesController();
                            if (storiesController.h(qsaVar.m1)) {
                                s06 K = s06.K(eVar, view);
                                K.Z(new t29(opaVar2));
                                K.b(2131231771, hi6.M0(2131744358, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                qsaVar.h(new iv8(K, (byte) 15), eVar, qsaVar.m1, intValue);
                                K.b(2131232126, hi6.M0(2131744353, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, hi6.M0(2131744350, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, hi6.M0(2131744356, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        opa opaVar3 = opaVar2;
                                        switch (b2) {
                                            case 0:
                                                qsa qsaVar2 = opaVar3.d;
                                                qsaVar2.Y0(i, qsaVar2.m1, qsaVar2.y1);
                                                return;
                                            case 1:
                                                qsa qsaVar3 = opaVar3.d;
                                                qsaVar3.a1(i, qsaVar3.m1, qsaVar3.y1);
                                                return;
                                            case 2:
                                                opaVar3.d.s1(i);
                                                return;
                                            default:
                                                qsa qsaVar4 = opaVar3.d;
                                                qsaVar4.Z0(i, qsaVar4.m1, qsaVar4.y1);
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
        addView(l, h3f.e(-1, 42, 48));
        e(!qfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((vfb) obj).a));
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
        ctc ctcVar = this.b;
        if (ctcVar != null) {
            i = ctcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        qfb qfbVar = this.c;
        boolean a = qfbVar.a();
        k49 k49Var = this.d;
        k49Var.a = a;
        this.a.m(true);
        e(!qfbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (k49Var.i(i2) != -1) {
                bm.g3(new h49(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (ctcVar != null && i > 0 && qfbVar.b(i) == null) {
            ctcVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            ctc ctcVar = this.b;
            ctcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            qsa qsaVar = ((ppa) this).y;
            qsaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            qsaVar.L1(true);
            qsaVar.U0();
            if (!z) {
                bm.r(this.x);
                int currentPosition = ctcVar.getCurrentPosition();
                k49 k49Var = this.d;
                int f = k49Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                qfb qfbVar = this.c;
                if (!z2) {
                    if (z3) {
                        qfbVar.e(this.h);
                    }
                } else if (z3) {
                    qfbVar.f();
                    qfbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.m(z5);
                int i = k49Var.i(f);
                ctcVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.addUpdateListener(new e29(this, (byte) 1));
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
        qfb qfbVar = this.c;
        rv7.f(qfbVar.a).b(this, rv7.m3);
        if (this.s != qfbVar.h.isEmpty() && this.d.a == qfbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.c.a).n(this, rv7.m3);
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
            bm.g3(new h49(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
