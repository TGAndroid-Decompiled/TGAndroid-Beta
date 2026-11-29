package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;
public final class fv extends u99 {
    public final byte f3;
    public final Object g3;

    public fv(t34 t34Var, Context context, r34 r34Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = t34Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(hm.L(4.0f));
        asb.l(this, 20, brb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        zs zsVar = new zs((byte) 6);
        zsVar.i1(0);
        setLayoutManager(zsVar);
        setAdapter(r34Var);
    }

    @Override
    public final boolean G0(float f) {
        int i;
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                o22 o22Var = ((c42) obj).b;
                int L = hm.L(30.0f) + o22Var.Y3[0];
                if (!o22Var.a2) {
                    i = hm.m;
                } else {
                    i = 0;
                }
                if (f >= L + i) {
                    return true;
                }
                return false;
            case 11:
                o22 o22Var2 = ((i82) obj).b;
                int L2 = hm.L(30.0f) + o22Var2.Y3[0];
                if (!o22Var2.a2) {
                    i2 = hm.m;
                } else {
                    i2 = 0;
                }
                if (f >= L2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.G0(f);
        }
    }

    @Override
    public final boolean H0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (view == ((z71) obj).X) {
                    return false;
                }
                return true;
            case 18:
                kh4 kh4Var = (kh4) obj;
                if (!kh4Var.isEnabled() || !kh4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.H0(view);
        }
    }

    @Override
    public final boolean J0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((nz0) obj).F0(view, f, f2);
            case 18:
                if (((kh4) obj).n) {
                    int L = hm.L(6.0f);
                    RectF rectF = ((ih4) view).f;
                    float f3 = L;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.J0(view, f, f2);
        }
    }

    @Override
    public final Integer Y0(int i) {
        ig4 ig4Var;
        byte b = this.f3;
        Object obj = this.g3;
        wqb wqbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(brb.p1(0.1f, brb.v0(brb.p7, wqbVar)));
                }
                return Integer.valueOf(brb.v0(brb.i6, wqbVar));
            case 17:
                ArrayList arrayList = ((rg4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    ig4Var = (ig4) arrayList.get(i);
                } else {
                    ig4Var = null;
                }
                if (ig4Var != null && ig4Var.l) {
                    return Integer.valueOf(brb.p1(0.12f, brb.v0(brb.p7, wqbVar)));
                }
                return Integer.valueOf(brb.v0(brb.i6, wqbVar));
            case 24:
                return 0;
            default:
                return super.Y0(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zd zdVar;
        xa9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    t52 t52Var = (t52) obj;
                    if (motionEvent.getY() < t52Var.t0 && (zdVar = t52Var.K) != null && zdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= hm.L(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((cv4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((k78) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((te6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                x69 x69Var = (x69) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && x69Var.getPullingLeftProgress() > 0.95f) {
                        x69Var.o();
                    } else if (x69Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = x69Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(x69Var.C0, 0.0f);
                        x69Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new fx7(x69Var, (byte) 29));
                        x69Var.z0.setDuration(150L);
                        x69Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((hh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                super.invalidate();
                ((k78) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                x58 x58Var = ((o68) obj).G;
                if (x58Var != null) {
                    x58Var.run();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void m0(int i) {
        switch (this.f3) {
            case 26:
                if (i == 0) {
                    ((n77) this.g3).e.U();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void n0(int i) {
        boolean z;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 10:
                f72 f72Var = (f72) obj;
                f72Var.invalidate();
                f72Var.b.I1(f72Var, i);
                e72 e72Var = f72Var.w;
                boolean z2 = true;
                int i2 = 0;
                if (e72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = e72Var.d();
                    if (d.length == e72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == e72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    e72Var.y = e72Var.d();
                }
                if (z) {
                    e72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 26:
                ((n77) obj).e.F();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                cf7 cf7Var = ((zv1) this.g3).b4;
                if (cf7Var != null) {
                    op7.f(cf7Var.r).b(cf7Var, 330);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 6:
                super.onDetachedFromWindow();
                cf7 cf7Var = ((zv1) this.g3).b4;
                if (cf7Var != null) {
                    hm.r(cf7Var.F);
                    op7.f(cf7Var.r).n(cf7Var, 330);
                    return;
                }
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((n32) obj).b.Y3[0] - hm.L(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((f72) obj).K != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((we2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                ox3 ox3Var = (ox3) obj;
                boolean h = xx2.e().h(motionEvent, ox3Var.b, ox3Var.f, this.o2);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    ViewParent parent = getParent().getParent();
                    if (canScrollHorizontally(-1) || canScrollHorizontally(1)) {
                        z = true;
                    }
                    parent.requestDisallowInterceptTouchEvent(z);
                    ((t34) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((cv4) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        s67 s67Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((nz0) obj).E0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                wg1 wg1Var = (wg1) obj;
                if (wg1Var.w != null && wg1Var.y != null && (i5 = wg1Var.O0) >= 0) {
                    if (wg1Var.N0 != 0) {
                        while (true) {
                            tg1 tg1Var = wg1Var.F;
                            if (i6 < tg1Var.d) {
                                if (i6 >= tg1Var.f && i6 < tg1Var.h) {
                                    ArrayList arrayList = tg1Var.n.q0;
                                    s67Var = (s67) arrayList.get((arrayList.size() - (i6 - tg1Var.f)) - 1);
                                } else {
                                    s67Var = null;
                                }
                                if (s67Var != null && s67Var.T == wg1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    wg1Var.y.h1(i5, wg1Var.P0, true);
                    wg1Var.O0 = -1;
                    wg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                t52 t52Var = (t52) obj;
                t52Var.j0();
                t52Var.h0();
                return;
            case 26:
                n77 n77Var = (n77) obj;
                int i7 = n77Var.a;
                if (n77Var.L) {
                    if (i7 != 0) {
                        x0(0);
                    }
                    n77Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                n77Var.j();
                fv fvVar = n77Var.f;
                if (n77Var.V) {
                    if (fvVar.computeVerticalScrollRange() > fvVar.computeVerticalScrollExtent()) {
                        n77Var.postDelayed(new e77(n77Var, (byte) 0), 0L);
                    }
                    n77Var.V = false;
                }
                if (n77Var.O && i7 == 0) {
                    int i8 = n77Var.M;
                    int i9 = n77Var.N;
                    n77Var.O = false;
                    post(new bu(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((sy9) obj).a();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.f3) {
            case 24:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((n32) obj).b.Y3[0] - hm.L(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((f72) obj).K != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((we2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    hm.d3(new zw3(this, (byte) 28), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.f3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                if (!((mv) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((gi4) obj).s1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.f3) {
            case 18:
                super.setAlpha(f);
                ((kh4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final boolean w1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof ji4) && ((ji4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.w1(view);
        }
    }

    private final void B1(int i) {
    }

    public fv(Object obj, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public fv(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
