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
public final class su extends td9 {
    public final byte f3;
    public final Object g3;

    public su(s44 s44Var, Context context, q44 q44Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = s44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(pl.M(4.0f));
        jwb.l(this, 20, lvb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ms msVar = new ms((byte) 6);
        msVar.i1(0);
        setLayoutManager(msVar);
        setAdapter(q44Var);
    }

    @Override
    public final boolean A1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof jk4) && ((jk4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.A1(view);
        }
    }

    @Override
    public final boolean I0(float f) {
        int i;
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                w22 w22Var = ((j42) obj).d;
                int M = pl.M(30.0f) + w22Var.f3.b[0];
                if (!w22Var.l1) {
                    i = w22Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                w22 w22Var2 = ((t82) obj).d;
                int M2 = pl.M(30.0f) + w22Var2.f3.b[0];
                if (!w22Var2.l1) {
                    i2 = w22Var2.T.c;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.I0(f);
        }
    }

    @Override
    public final boolean J0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (view == ((y71) obj).X) {
                    return false;
                }
                return true;
            case 18:
                kj4 kj4Var = (kj4) obj;
                if (!kj4Var.isEnabled() || !kj4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.J0(view);
        }
    }

    @Override
    public final boolean L0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((mz0) obj).z0(view, f, f2);
            case 18:
                if (((kj4) obj).n) {
                    int M = pl.M(6.0f);
                    RectF rectF = ((ij4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.L0(view, f, f2);
        }
    }

    @Override
    public final Integer a1(int i) {
        ii4 ii4Var;
        byte b = this.f3;
        Object obj = this.g3;
        hvb hvbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(lvb.p1(0.1f, lvb.v0(lvb.p7, hvbVar)));
                }
                return Integer.valueOf(lvb.v0(lvb.i6, hvbVar));
            case 17:
                ArrayList arrayList = ((ri4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    ii4Var = (ii4) arrayList.get(i);
                } else {
                    ii4Var = null;
                }
                if (ii4Var != null && ii4Var.l) {
                    return Integer.valueOf(lvb.p1(0.12f, lvb.v0(lvb.p7, hvbVar)));
                }
                return Integer.valueOf(lvb.v0(lvb.i6, hvbVar));
            case 24:
                return 0;
            default:
                return super.a1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hd hdVar;
        ue9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    c62 c62Var = (c62) obj;
                    if (motionEvent.getY() < c62Var.K0 && (hdVar = c62Var.e0) != null && hdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= pl.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((cx4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((kb8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((gh6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                za9 za9Var = (za9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && za9Var.getPullingLeftProgress() > 0.95f) {
                        za9Var.o();
                    } else if (za9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = za9Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(za9Var.C0, 0.0f);
                        za9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new e49(za9Var, (byte) 5));
                        za9Var.z0.setDuration(150L);
                        za9Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((rh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                super.invalidate();
                ((kb8) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                x98 x98Var = ((oa8) obj).G;
                if (x98Var != null) {
                    x98Var.run();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void n0(int i) {
        switch (this.f3) {
            case 26:
                if (i == 0) {
                    ((aa7) this.g3).e.U();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void o0(int i) {
        boolean z;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 10:
                p72 p72Var = (p72) obj;
                p72Var.invalidate();
                p72Var.d.q1(p72Var, i);
                o72 o72Var = p72Var.M;
                boolean z2 = true;
                int i2 = 0;
                if (o72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = o72Var.d();
                    if (d.length == o72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == o72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    o72Var.y = o72Var.d();
                }
                if (z) {
                    o72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 26:
                ((aa7) obj).e.F();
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
                oh7 oh7Var = ((bw1) this.g3).b4;
                if (oh7Var != null) {
                    rt7.f(oh7Var.r).b(oh7Var, 332);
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
                oh7 oh7Var = ((bw1) this.g3).b4;
                if (oh7Var != null) {
                    pl.r(oh7Var.F);
                    rt7.f(oh7Var.r).n(oh7Var, 332);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((u32) obj).d.f3.b[0] - pl.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((p72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((gf2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                ny3 ny3Var = (ny3) obj;
                boolean h = oy2.e().h(motionEvent, ny3Var.b, ny3Var.f, this.o2);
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
                    ((s44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((cx4) obj).L) {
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
        e97 e97Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((mz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                xg1 xg1Var = (xg1) obj;
                if (xg1Var.w != null && xg1Var.y != null && (i5 = xg1Var.O0) >= 0) {
                    if (xg1Var.N0 != 0) {
                        while (true) {
                            ug1 ug1Var = xg1Var.F;
                            if (i6 < ug1Var.d) {
                                if (i6 >= ug1Var.f && i6 < ug1Var.h) {
                                    ArrayList arrayList = ug1Var.n.q0;
                                    e97Var = (e97) arrayList.get((arrayList.size() - (i6 - ug1Var.f)) - 1);
                                } else {
                                    e97Var = null;
                                }
                                if (e97Var != null && e97Var.T == xg1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    xg1Var.y.h1(i5, xg1Var.P0, true);
                    xg1Var.O0 = -1;
                    xg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                c62 c62Var = (c62) obj;
                c62Var.z0();
                c62Var.w0();
                return;
            case 26:
                aa7 aa7Var = (aa7) obj;
                int i7 = aa7Var.a;
                if (aa7Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    aa7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                aa7Var.j();
                su suVar = aa7Var.f;
                if (aa7Var.V) {
                    if (suVar.computeVerticalScrollRange() > suVar.computeVerticalScrollExtent()) {
                        aa7Var.postDelayed(new r97(aa7Var, (byte) 0), 0L);
                    }
                    aa7Var.V = false;
                }
                if (aa7Var.O && i7 == 0) {
                    int i8 = aa7Var.M;
                    int i9 = aa7Var.N;
                    aa7Var.O = false;
                    post(new ot(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((r2a) obj).a();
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((u32) obj).d.f3.b[0] - pl.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((p72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((gf2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pl.f3(new zx3(this, (byte) 28), 250L);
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
                if (!((zu) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((gk4) obj).o1) {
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
                ((kj4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void F1(int i) {
    }

    public su(Object obj, Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public su(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
