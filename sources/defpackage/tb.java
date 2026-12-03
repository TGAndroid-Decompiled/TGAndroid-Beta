package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class tb extends View {
    public final byte a;
    public Object b;

    public tb(LaunchActivity launchActivity, rc5 rc5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = rc5Var;
        ds7.i(this);
        setOnClickListener(new ig3(this, launchActivity, (byte) 24));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                om0 om0Var = ((ob2) this.b).M;
                if (om0Var != null) {
                    om0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                rc5 rc5Var = (rc5) this.b;
                if (rc5Var != null && rc5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                l26 l26Var = ((jh8) this.b).Q0;
                if (l26Var != null) {
                    l26Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                v18 v18Var = ((rgb) this.b).I0;
                if (v18Var != null) {
                    v18Var.d(canvas);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 16:
                super.draw(canvas);
                ((mqb) this.b).e(canvas, (getMeasuredWidth() - ((mqb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 13:
                super.onAttachedToWindow();
                f15 f15Var = (f15) this.b;
                if (f15Var != null && !f15Var.i) {
                    f15Var.i = true;
                    f15Var.a();
                    wl3 wl3Var = new wl3(f15Var, (byte) 12);
                    f15Var.h = wl3Var;
                    fc6.a(wl3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                rc5 rc5Var = (rc5) this.b;
                if (rc5Var != null) {
                    rc5Var.g = this;
                    int i = 0;
                    while (true) {
                        sc5[] sc5VarArr = rc5Var.c;
                        if (i < sc5VarArr.length) {
                            sc5 sc5Var = sc5VarArr[i];
                            sc5Var.i.add(this);
                            sc5Var.a();
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 23:
                super.onAttachedToWindow();
                ((rz7) this.b).f = true;
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        int i = 0;
        switch (this.a) {
            case 13:
                super.onDetachedFromWindow();
                f15 f15Var = (f15) this.b;
                if (f15Var != null && f15Var.i) {
                    f15Var.i = false;
                    f15Var.a();
                    wl3 wl3Var = f15Var.h;
                    HashSet hashSet = fc6.n;
                    if (hashSet != null) {
                        hashSet.remove(wl3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                rc5 rc5Var = (rc5) this.b;
                if (rc5Var == null || rc5Var.g == this) {
                    return;
                }
                while (true) {
                    sc5[] sc5VarArr = rc5Var.c;
                    if (i < sc5VarArr.length) {
                        sc5 sc5Var = sc5VarArr[i];
                        sc5Var.i.remove(this);
                        sc5Var.a();
                        i++;
                    } else {
                        rc5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((rz7) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        e33 e33Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                ps0 ps0Var = (ps0) this.b;
                canvas.drawColor(ps0Var.s);
                if (ps0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                nq2 nq2Var = (nq2) this.b;
                w45 w45Var = nq2Var.A1;
                float max = Math.max(nq2Var.h1.e, nq2Var.i1.e);
                w45 w45Var2 = nq2Var.z1;
                w45Var2.c(ol.M(42.0f) + nq2Var.K1.b, 0);
                w45Var2.setBounds(0, 0, getWidth(), ol.M(56.0f) + nq2Var.K1.b);
                int i5 = wtb.a7;
                w45Var2.b(wtb.p1(ol.S1(1.0f, 0.8f, max), wtb.v0(i5, nq2Var.H0)));
                w45Var2.draw(canvas);
                if (nq2Var.D1) {
                    max = 1.0f;
                }
                int V1 = ol.V1(max, ol.M(48.0f) + nq2Var.K1.d, 0);
                int V12 = ol.V1(max, ol.M(72.0f), 0) + nq2Var.K1.d;
                float S1 = ol.S1(0.8f, ol.R0(nq2Var.K1.d), max);
                w45Var.c(0, V1);
                w45Var.setBounds(0, getHeight() - V12, getWidth(), getHeight());
                w45Var.b(wtb.p1(S1, wtb.v0(i5, nq2Var.H0)));
                w45Var.draw(canvas);
                return;
            case 10:
                if (((e33) this.b).Q1) {
                    canvas.drawRect(e33Var.s0, 0.0f, getMeasuredWidth() - e33Var.s0, 1.0f, wtb.j0);
                    return;
                }
                return;
            case 11:
                bm bmVar = ((mh3) this.b).o4;
                bmVar.setBounds(0, 0, getWidth(), getHeight());
                bmVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                i86 i86Var = (i86) this.b;
                if (i86Var.g2 - i86Var.f2 > 1) {
                    Paint U0 = wtb.U0("paintDivider", i86Var.H0);
                    if (U0 == null) {
                        U0 = wtb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(wtb.v0(wtb.e7, ((qm7) this.b).H0));
                return;
            case 25:
                vc8 vc8Var = (vc8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, vc8Var.c.size())));
                TextPaint textPaint = vc8Var.V;
                int max2 = Math.max(ol.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), ol.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(wtb.w0(null, wtb.C5, false));
                Paint paint = vc8Var.X;
                paint.setColor(wtb.w0(null, wtb.h5, false));
                RectF rectF = vc8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), paint);
                paint.setColor(wtb.w0(null, wtb.B5, false));
                rectF.set(ol.M(2.0f) + i, ol.M(2.0f), i2 - ol.M(2.0f), getMeasuredHeight() - ol.M(2.0f));
                canvas.drawRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), ol.M(16.2f), textPaint);
                return;
            case 26:
                je8 je8Var = (je8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, je8Var.c.size())));
                TextPaint textPaint2 = je8Var.i0;
                int max3 = Math.max(ol.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), ol.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(wtb.w0(null, wtb.C5, false));
                Paint paint2 = je8Var.k0;
                paint2.setColor(wtb.w0(null, je8Var.v0, false));
                RectF rectF2 = je8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, ol.M(12.0f), ol.M(12.0f), paint2);
                paint2.setColor(wtb.w0(null, wtb.B5, false));
                rectF2.set(ol.M(2.0f) + i3, ol.M(2.0f), i4 - ol.M(2.0f), getMeasuredHeight() - ol.M(2.0f));
                canvas.drawRoundRect(rectF2, ol.M(10.0f), ol.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), ol.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((ph8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                ps0 ps0Var = (ps0) this.b;
                if (ps0Var.G) {
                    ps0Var.e.m(motionEvent, true);
                }
                return ps0Var.G;
            default:
                return super.onHoverEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int round;
        int i5;
        int i6;
        int i7 = 0;
        switch (this.a) {
            case 0:
                cc ccVar = (cc) this.b;
                if (ccVar.I) {
                    i3 = (cc.A0(ccVar).getMeasuredHeight() + ccVar.J) - ol.M(16.0f);
                } else {
                    int M = ol.M(140.0f) + ccVar.J;
                    if (ol.M(24.0f) + ccVar.E.getMeasuredHeight() > M) {
                        M = ol.M(24.0f) + ccVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                u86 u86Var = ((bp0) this.b).d.G;
                if (u86Var instanceof lg4) {
                    i4 = ((lg4) u86Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ps0 ps0Var = (ps0) this.b;
                int height = ps0Var.getHeight();
                n7d n7dVar = ps0Var.e;
                i7d i7dVar = n7dVar.p;
                if (i7dVar == null || (round = i7dVar.h) <= 0) {
                    round = Math.round(n7dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                lz0 lz0Var = (lz0) this.b;
                int i8 = lz0Var.m1;
                if (i8 == 0) {
                    i5 = ol.M(300.0f);
                } else {
                    i5 = (int) (i8 * lz0Var.q1);
                }
                int i9 = i5 - (((lz0Var.w1 - lz0Var.x1) - lz0Var.y1) - lz0Var.z1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((h72) this.b).x.V, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((o82) ((p30) this.b).e).d1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((k92) ((vr) this.b).d).N, 1073741824));
                return;
            case 14:
                v45 v45Var = (v45) this.b;
                if (v45Var.I) {
                    i6 = (v45Var.p0().getMeasuredHeight() + v45Var.J) - ol.M(16.0f);
                    v45Var.K = i6;
                } else {
                    int M2 = ol.M(140.0f) + v45Var.J;
                    if (ol.M(24.0f) + v45Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (ol.M(24.0f) + v45Var.E.getMeasuredHeight()) - v45Var.M);
                    }
                    i6 = M2;
                    v45Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                v45Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((mqb) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((mqb) this.b).h()), ol.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f) + ((ax5) this.b).c.e2, 1073741824));
                return;
            case 18:
                int M3 = ol.M(48.0f);
                gx5 gx5Var = ((cx5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + gx5Var.e2 + gx5Var.k2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                rz7 rz7Var = (rz7) this.b;
                Integer num = rz7Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    rz7Var.h = i7;
                } else {
                    rz7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M4 = ol.M(64.0f);
                    if (ol.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M4) {
                        M4 = premiumPreviewFragment.V.getMeasuredHeight() + ol.M(8.0f);
                    }
                    premiumPreviewFragment.Z = M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.Z, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                ps0 ps0Var = (ps0) this.b;
                if (ps0Var.G && ps0Var.e.n(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((e91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((rl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((wq7) this.b).fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setBackground(Drawable drawable) {
        switch (this.a) {
            case 13:
                if (((f15) this.b) != null) {
                    if (isAttachedToWindow()) {
                        f15 f15Var = (f15) this.b;
                        if (f15Var.i) {
                            f15Var.i = false;
                            f15Var.a();
                            wl3 wl3Var = f15Var.h;
                            HashSet hashSet = fc6.n;
                            if (hashSet != null) {
                                hashSet.remove(wl3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof f15) {
                    this.b = (f15) drawable;
                    if (isAttachedToWindow()) {
                        f15 f15Var2 = (f15) this.b;
                        if (!f15Var2.i) {
                            f15Var2.i = true;
                            f15Var2.a();
                            wl3 wl3Var2 = new wl3(f15Var2, (byte) 12);
                            f15Var2.h = wl3Var2;
                            fc6.a(wl3Var2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.setBackground(drawable);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                int i = lz0.N1;
                ((lz0) this.b).b.invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public tb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public tb(lz0 lz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = lz0Var;
        setTag(-33024);
    }

    public tb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
