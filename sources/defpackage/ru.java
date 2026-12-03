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
public final class ru extends lc9 {
    public final byte f3;
    public final Object g3;

    public ru(r44 r44Var, Context context, p44 p44Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = r44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(ol.M(4.0f));
        uub.l(this, 20, wtb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ls lsVar = new ls((byte) 6);
        lsVar.i1(0);
        setLayoutManager(lsVar);
        setAdapter(p44Var);
    }

    @Override
    public final boolean B1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof yj4) && ((yj4) view).getDraggingProgress() > 0.0f) {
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
                w22 w22Var = ((j42) obj).d;
                int M = ol.M(30.0f) + w22Var.f3.b[0];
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
                int M2 = ol.M(30.0f) + w22Var2.f3.b[0];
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
                if (view == ((x71) obj).X) {
                    return false;
                }
                return true;
            case 18:
                zi4 zi4Var = (zi4) obj;
                if (!zi4Var.isEnabled() || !zi4Var.K.b()) {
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
                return ((lz0) obj).z0(view, f, f2);
            case 18:
                if (((zi4) obj).n) {
                    int M = ol.M(6.0f);
                    RectF rectF = ((xi4) view).f;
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
        wh4 wh4Var;
        byte b = this.f3;
        Object obj = this.g3;
        rtb rtbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(wtb.p1(0.1f, wtb.v0(wtb.p7, rtbVar)));
                }
                return Integer.valueOf(wtb.v0(wtb.i6, rtbVar));
            case 17:
                ArrayList arrayList = ((gi4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    wh4Var = (wh4) arrayList.get(i);
                } else {
                    wh4Var = null;
                }
                if (wh4Var != null && wh4Var.l) {
                    return Integer.valueOf(wtb.p1(0.12f, wtb.v0(wtb.p7, rtbVar)));
                }
                return Integer.valueOf(wtb.v0(wtb.i6, rtbVar));
            case 24:
                return 0;
            default:
                return super.a1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gd gdVar;
        od9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    c62 c62Var = (c62) obj;
                    if (motionEvent.getY() < c62Var.K0 && (gdVar = c62Var.e0) != null && gdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= ol.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((rw4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((aa8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((ug6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                q99 q99Var = (q99) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && q99Var.getPullingLeftProgress() > 0.95f) {
                        q99Var.o();
                    } else if (q99Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = q99Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(q99Var.C0, 0.0f);
                        q99Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new o89(q99Var, (byte) 1));
                        q99Var.z0.setDuration(150L);
                        q99Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
                ((aa8) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                o88 o88Var = ((f98) obj).G;
                if (o88Var != null) {
                    o88Var.run();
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
                    ((o97) this.g3).e.U();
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
                ((o97) obj).e.F();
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
                ch7 ch7Var = ((bw1) this.g3).b4;
                if (ch7Var != null) {
                    ds7.f(ch7Var.r).b(ch7Var, 330);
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
                ch7 ch7Var = ((bw1) this.g3).b4;
                if (ch7Var != null) {
                    ol.r(ch7Var.F);
                    ds7.f(ch7Var.r).n(ch7Var, 330);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((u32) obj).d.f3.b[0] - ol.M(80.0f)) {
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
                ly3 ly3Var = (ly3) obj;
                boolean h = oy2.e().h(motionEvent, ly3Var.b, ly3Var.f, this.o2);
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
                    ((r44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((rw4) obj).L) {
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
        s87 s87Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((lz0) obj).y0();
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
                                    s87Var = (s87) arrayList.get((arrayList.size() - (i6 - ug1Var.f)) - 1);
                                } else {
                                    s87Var = null;
                                }
                                if (s87Var != null && s87Var.T == xg1Var.N0) {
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
                PhotoViewer.r0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                c62 c62Var = (c62) obj;
                c62Var.z0();
                c62Var.w0();
                return;
            case 26:
                o97 o97Var = (o97) obj;
                int i7 = o97Var.a;
                if (o97Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    o97Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                o97Var.j();
                ru ruVar = o97Var.f;
                if (o97Var.V) {
                    if (ruVar.computeVerticalScrollRange() > ruVar.computeVerticalScrollExtent()) {
                        o97Var.postDelayed(new f97(o97Var, (byte) 0), 0L);
                    }
                    o97Var.V = false;
                }
                if (o97Var.O && i7 == 0) {
                    int i8 = o97Var.M;
                    int i9 = o97Var.N;
                    o97Var.O = false;
                    post(new nt(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((k1a) obj).a();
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((u32) obj).d.f3.b[0] - ol.M(80.0f)) {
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
                    ol.e3(new xx3(this, (byte) 27), 250L);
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
                if (!((yu) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((vj4) obj).o1) {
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
                ((zi4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void G1(int i) {
    }

    public ru(Object obj, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public ru(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
