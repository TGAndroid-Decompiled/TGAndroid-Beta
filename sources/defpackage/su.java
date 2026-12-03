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
public final class su extends mc9 {
    public final byte f3;
    public final Object g3;

    public su(s44 s44Var, Context context, q44 q44Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = s44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(pl.M(4.0f));
        uub.l(this, 20, wtb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ms msVar = new ms((byte) 6);
        msVar.i1(0);
        setLayoutManager(msVar);
        setAdapter(q44Var);
    }

    @Override
    public final boolean B1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof zj4) && ((zj4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.B1(view);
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
                x22 x22Var = ((k42) obj).d;
                int M = pl.M(30.0f) + x22Var.f3.b[0];
                if (!x22Var.l1) {
                    i = x22Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                x22 x22Var2 = ((u82) obj).d;
                int M2 = pl.M(30.0f) + x22Var2.f3.b[0];
                if (!x22Var2.l1) {
                    i2 = x22Var2.T.c;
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
                aj4 aj4Var = (aj4) obj;
                if (!aj4Var.isEnabled() || !aj4Var.K.b()) {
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
                if (((aj4) obj).n) {
                    int M = pl.M(6.0f);
                    RectF rectF = ((yi4) view).f;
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
        xh4 xh4Var;
        byte b = this.f3;
        Object obj = this.g3;
        stb stbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(wtb.p1(0.1f, wtb.v0(wtb.p7, stbVar)));
                }
                return Integer.valueOf(wtb.v0(wtb.i6, stbVar));
            case 17:
                ArrayList arrayList = ((hi4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    xh4Var = (xh4) arrayList.get(i);
                } else {
                    xh4Var = null;
                }
                if (xh4Var != null && xh4Var.l) {
                    return Integer.valueOf(wtb.p1(0.12f, wtb.v0(wtb.p7, stbVar)));
                }
                return Integer.valueOf(wtb.v0(wtb.i6, stbVar));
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
        pd9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    d62 d62Var = (d62) obj;
                    if (motionEvent.getY() < d62Var.K0 && (hdVar = d62Var.e0) != null && hdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= pl.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((tw4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((ba8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((wg6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                s99 s99Var = (s99) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && s99Var.getPullingLeftProgress() > 0.95f) {
                        s99Var.o();
                    } else if (s99Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = s99Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(s99Var.C0, 0.0f);
                        s99Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new p89(s99Var, (byte) 1));
                        s99Var.z0.setDuration(150L);
                        s99Var.z0.start();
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
                View view = ((sh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                super.invalidate();
                ((ba8) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                p88 p88Var = ((g98) obj).G;
                if (p88Var != null) {
                    p88Var.run();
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
                    ((q97) this.g3).e.U();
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
                q72 q72Var = (q72) obj;
                q72Var.invalidate();
                q72Var.d.q1(q72Var, i);
                p72 p72Var = q72Var.M;
                boolean z2 = true;
                int i2 = 0;
                if (p72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = p72Var.d();
                    if (d.length == p72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == p72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    p72Var.y = p72Var.d();
                }
                if (z) {
                    p72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 26:
                ((q97) obj).e.F();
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
                eh7 eh7Var = ((cw1) this.g3).b4;
                if (eh7Var != null) {
                    es7.f(eh7Var.r).b(eh7Var, 330);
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
                eh7 eh7Var = ((cw1) this.g3).b4;
                if (eh7Var != null) {
                    pl.r(eh7Var.F);
                    es7.f(eh7Var.r).n(eh7Var, 330);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((v32) obj).d.f3.b[0] - pl.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((q72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((hf2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                my3 my3Var = (my3) obj;
                boolean h = py2.e().h(motionEvent, my3Var.b, my3Var.f, this.o2);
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
                if (((tw4) obj).L) {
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
        u87 u87Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((mz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                yg1 yg1Var = (yg1) obj;
                if (yg1Var.w != null && yg1Var.y != null && (i5 = yg1Var.O0) >= 0) {
                    if (yg1Var.N0 != 0) {
                        while (true) {
                            vg1 vg1Var = yg1Var.F;
                            if (i6 < vg1Var.d) {
                                if (i6 >= vg1Var.f && i6 < vg1Var.h) {
                                    ArrayList arrayList = vg1Var.n.q0;
                                    u87Var = (u87) arrayList.get((arrayList.size() - (i6 - vg1Var.f)) - 1);
                                } else {
                                    u87Var = null;
                                }
                                if (u87Var != null && u87Var.T == yg1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    yg1Var.y.h1(i5, yg1Var.P0, true);
                    yg1Var.O0 = -1;
                    yg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                d62 d62Var = (d62) obj;
                d62Var.z0();
                d62Var.w0();
                return;
            case 26:
                q97 q97Var = (q97) obj;
                int i7 = q97Var.a;
                if (q97Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    q97Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                q97Var.j();
                su suVar = q97Var.f;
                if (q97Var.V) {
                    if (suVar.computeVerticalScrollRange() > suVar.computeVerticalScrollExtent()) {
                        q97Var.postDelayed(new h97(q97Var, (byte) 0), 0L);
                    }
                    q97Var.V = false;
                }
                if (q97Var.O && i7 == 0) {
                    int i8 = q97Var.M;
                    int i9 = q97Var.N;
                    q97Var.O = false;
                    post(new ot(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((l1a) obj).a();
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((v32) obj).d.f3.b[0] - pl.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((q72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((hf2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pl.f3(new yx3(this, (byte) 27), 250L);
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
                if (!((wj4) obj).o1) {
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
                ((aj4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void G1(int i) {
    }

    public su(Object obj, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public su(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
