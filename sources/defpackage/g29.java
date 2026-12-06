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
public abstract class g29 extends FrameLayout implements ut7 {
    public final xr0 a;
    public final sqc b;
    public final kdb c;
    public final f29 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final dk8 x;

    public g29(Context context, kdb kdbVar, final ona onaVar, nvb nvbVar) {
        super(context);
        this.w = new Rect();
        this.c = kdbVar;
        Objects.requireNonNull(kdbVar);
        this.x = new dk8(kdbVar, (byte) 25);
        final pna pnaVar = (pna) this;
        xr0 xr0Var = new xr0(pnaVar, context, nvbVar, onaVar, (byte) 2);
        this.a = xr0Var;
        xr0Var.setAllowDisallowInterceptTouch(true);
        f29 f29Var = new f29(pnaVar);
        this.d = f29Var;
        f29Var.a = kdbVar.a();
        xr0Var.setAdapter(f29Var);
        xr0Var.setTranslationY(ul.M(42.0f));
        sqc k = xr0Var.k(10, true);
        this.b = k;
        k.h(svb.vi, svb.G6, svb.ti, svb.wi, svb.s8);
        k.r = 12;
        k.setPreTabClick(new gkc() {
            @Override
            public final Object f(Integer num, Object obj) {
                vdb storiesController;
                byte b = r3;
                final ona onaVar2 = onaVar;
                pna pnaVar2 = pnaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (pnaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            xj.P(onaVar2.a, onaVar2.b, onaVar2.c, new am9(onaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !pnaVar2.f) {
                            final int intValue = num.intValue();
                            oqa oqaVar = onaVar2.d;
                            e eVar = oqaVar.y1;
                            storiesController = oqaVar.getStoriesController();
                            if (storiesController.h(oqaVar.m1)) {
                                sy5 K = sy5.K(eVar, view);
                                K.Z(new p09(onaVar2));
                                K.b(2131231770, fg6.M0(2131744397, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                oqaVar.h(new cp8(K, (byte) 16), eVar, oqaVar.m1, intValue);
                                K.b(2131232124, fg6.M0(2131744392, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232805, fg6.M0(2131744389, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, fg6.M0(2131744395, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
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
        k.setOnTabLongClick(new gkc() {
            @Override
            public final Object f(Integer num, Object obj) {
                vdb storiesController;
                byte b = r3;
                final ona onaVar2 = onaVar;
                pna pnaVar2 = pnaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (pnaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            xj.P(onaVar2.a, onaVar2.b, onaVar2.c, new am9(onaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !pnaVar2.f) {
                            final int intValue = num.intValue();
                            oqa oqaVar = onaVar2.d;
                            e eVar = oqaVar.y1;
                            storiesController = oqaVar.getStoriesController();
                            if (storiesController.h(oqaVar.m1)) {
                                sy5 K = sy5.K(eVar, view);
                                K.Z(new p09(onaVar2));
                                K.b(2131231770, fg6.M0(2131744397, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                oqaVar.h(new cp8(K, (byte) 16), eVar, oqaVar.m1, intValue);
                                K.b(2131232124, fg6.M0(2131744392, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232805, fg6.M0(2131744389, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, fg6.M0(2131744395, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ona onaVar3 = onaVar2;
                                        switch (b2) {
                                            case 0:
                                                oqa oqaVar2 = onaVar3.d;
                                                oqaVar2.Y0(i, oqaVar2.m1, oqaVar2.y1);
                                                return;
                                            case 1:
                                                oqa oqaVar3 = onaVar3.d;
                                                oqaVar3.a1(i, oqaVar3.m1, oqaVar3.y1);
                                                return;
                                            case 2:
                                                onaVar3.d.s1(i);
                                                return;
                                            default:
                                                oqa oqaVar4 = onaVar3.d;
                                                oqaVar4.Z0(i, oqaVar4.m1, oqaVar4.y1);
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
        addView(k, n0f.e(-1, 42, 48));
        e(!kdbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((pdb) obj).a));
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
        sqc sqcVar = this.b;
        if (sqcVar != null) {
            i = sqcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        kdb kdbVar = this.c;
        boolean a = kdbVar.a();
        f29 f29Var = this.d;
        f29Var.a = a;
        this.a.l(true);
        e(!kdbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (f29Var.i(i2) != -1) {
                ul.f3(new d29(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (sqcVar != null && i > 0 && kdbVar.b(i) == null) {
            sqcVar.e(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            sqc sqcVar = this.b;
            sqcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            oqa oqaVar = ((pna) this).y;
            oqaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            oqaVar.L1(true);
            oqaVar.U0();
            if (!z) {
                ul.r(this.x);
                int currentPosition = sqcVar.getCurrentPosition();
                f29 f29Var = this.d;
                int f = f29Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                kdb kdbVar = this.c;
                if (!z2) {
                    if (z3) {
                        kdbVar.e(this.h);
                    }
                } else if (z3) {
                    kdbVar.f();
                    kdbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.l(z5);
                int i = f29Var.i(f);
                sqcVar.f(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(n63.h);
        this.n.addUpdateListener(new ud6(this, (byte) 28));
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
        kdb kdbVar = this.c;
        yt7.f(kdbVar.a).b(this, yt7.m3);
        if (this.s != kdbVar.h.isEmpty() && this.d.a == kdbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.c.a).n(this, yt7.m3);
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
            ul.f3(new d29(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
