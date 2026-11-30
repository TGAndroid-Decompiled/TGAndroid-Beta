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
public final class fu extends l99 {
    public final byte f3;
    public final Object g3;

    public fu(x24 x24Var, Context context, v24 v24Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = x24Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(gl.M(4.0f));
        nrb.l(this, 20, pqb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        zr zrVar = new zr((byte) 6);
        zrVar.i1(0);
        setLayoutManager(zrVar);
        setAdapter(v24Var);
    }

    @Override
    public final boolean H0(float f) {
        int i;
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                s12 s12Var = ((g32) obj).b;
                int M = gl.M(30.0f) + s12Var.Y3[0];
                if (!s12Var.a2) {
                    i = gl.m;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                s12 s12Var2 = ((l72) obj).b;
                int M2 = gl.M(30.0f) + s12Var2.Y3[0];
                if (!s12Var2.a2) {
                    i2 = gl.m;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.H0(f);
        }
    }

    @Override
    public final boolean I0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (view == ((a71) obj).X) {
                    return false;
                }
                return true;
            case 18:
                ch4 ch4Var = (ch4) obj;
                if (!ch4Var.isEnabled() || !ch4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.I0(view);
        }
    }

    @Override
    public final boolean K0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((oy0) obj).F0(view, f, f2);
            case 18:
                if (((ch4) obj).n) {
                    int M = gl.M(6.0f);
                    RectF rectF = ((ah4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.K0(view, f, f2);
        }
    }

    @Override
    public final Integer Z0(int i) {
        bg4 bg4Var;
        byte b = this.f3;
        Object obj = this.g3;
        kqb kqbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.Z((DataSettingsActivity) obj)) {
                    return Integer.valueOf(pqb.p1(0.1f, pqb.v0(pqb.p7, kqbVar)));
                }
                return Integer.valueOf(pqb.v0(pqb.i6, kqbVar));
            case 17:
                ArrayList arrayList = ((kg4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    bg4Var = (bg4) arrayList.get(i);
                } else {
                    bg4Var = null;
                }
                if (bg4Var != null && bg4Var.l) {
                    return Integer.valueOf(pqb.p1(0.12f, pqb.v0(pqb.p7, kqbVar)));
                }
                return Integer.valueOf(pqb.v0(pqb.i6, kqbVar));
            case 24:
                return 0;
            default:
                return super.Z0(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yc ycVar;
        na9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    x42 x42Var = (x42) obj;
                    if (motionEvent.getY() < x42Var.t0 && (ycVar = x42Var.K) != null && ycVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= gl.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((tu4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((a78) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((yd6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                q69 q69Var = (q69) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && q69Var.getPullingLeftProgress() > 0.95f) {
                        q69Var.o();
                    } else if (q69Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = q69Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(q69Var.C0, 0.0f);
                        q69Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new i08(q69Var, (byte) 27));
                        q69Var.z0.setDuration(150L);
                        q69Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((kg2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                super.invalidate();
                ((a78) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                o58 o58Var = ((f68) obj).G;
                if (o58Var != null) {
                    o58Var.run();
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
                    ((t67) this.g3).e.U();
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
                i62 i62Var = (i62) obj;
                i62Var.invalidate();
                i62Var.b.I1(i62Var, i);
                h62 h62Var = i62Var.w;
                boolean z2 = true;
                int i2 = 0;
                if (h62Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = h62Var.d();
                    if (d.length == h62Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == h62Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    h62Var.y = h62Var.d();
                }
                if (z) {
                    h62Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 26:
                ((t67) obj).e.F();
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
                ge7 ge7Var = ((cv1) this.g3).b4;
                if (ge7Var != null) {
                    ep7.f(ge7Var.r).b(ge7Var, 330);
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
                ge7 ge7Var = ((cv1) this.g3).b4;
                if (ge7Var != null) {
                    gl.r(ge7Var.F);
                    ep7.f(ge7Var.r).n(ge7Var, 330);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((r22) obj).b.Y3[0] - gl.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((i62) obj).K != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((yd2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                qw3 qw3Var = (qw3) obj;
                boolean h = ax2.e().h(motionEvent, qw3Var.b, qw3Var.f, this.o2);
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
                    ((x24) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((tu4) obj).L) {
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
        y57 y57Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((oy0) obj).E0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                yf1 yf1Var = (yf1) obj;
                if (yf1Var.w != null && yf1Var.y != null && (i5 = yf1Var.O0) >= 0) {
                    if (yf1Var.N0 != 0) {
                        while (true) {
                            vf1 vf1Var = yf1Var.F;
                            if (i6 < vf1Var.d) {
                                if (i6 >= vf1Var.f && i6 < vf1Var.h) {
                                    ArrayList arrayList = vf1Var.n.q0;
                                    y57Var = (y57) arrayList.get((arrayList.size() - (i6 - vf1Var.f)) - 1);
                                } else {
                                    y57Var = null;
                                }
                                if (y57Var != null && y57Var.T == yf1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    yf1Var.y.h1(i5, yf1Var.P0, true);
                    yf1Var.O0 = -1;
                    yf1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.q0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                x42 x42Var = (x42) obj;
                x42Var.i0();
                x42Var.g0();
                return;
            case 26:
                t67 t67Var = (t67) obj;
                int i7 = t67Var.a;
                if (t67Var.L) {
                    if (i7 != 0) {
                        y0(0);
                    }
                    t67Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                t67Var.j();
                fu fuVar = t67Var.f;
                if (t67Var.V) {
                    if (fuVar.computeVerticalScrollRange() > fuVar.computeVerticalScrollExtent()) {
                        t67Var.postDelayed(new k67(t67Var, (byte) 0), 0L);
                    }
                    t67Var.V = false;
                }
                if (t67Var.O && i7 == 0) {
                    int i8 = t67Var.M;
                    int i9 = t67Var.N;
                    t67Var.O = false;
                    post(new at(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((ky9) obj).a();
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((r22) obj).b.Y3[0] - gl.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((i62) obj).K != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((yd2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    gl.e3(new uw3(this, (byte) 25), 250L);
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
                if (!((mu) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((xh4) obj).s1) {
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
                ((ch4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final boolean x1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof bi4) && ((bi4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.x1(view);
        }
    }

    private final void C1(int i) {
    }

    public fu(Object obj, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public fu(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
