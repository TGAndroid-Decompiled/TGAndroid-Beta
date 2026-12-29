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
public final class ub extends View {
    public final byte a;
    public Object b;

    public ub(LaunchActivity launchActivity, cg5 cg5Var) {
        super(launchActivity);
        this.a = (byte) 16;
        this.b = cg5Var;
        ex7.i(this);
        setOnClickListener(new vh3(this, launchActivity, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rn0 rn0Var = ((ub2) this.b).P;
                if (rn0Var != null) {
                    rn0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 16:
                super.dispatchDraw(canvas);
                cg5 cg5Var = (cg5) this.b;
                if (cg5Var != null && cg5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 20:
                super.dispatchDraw(canvas);
                n56 n56Var = ((jm8) this.b).A0;
                if (n56Var != null) {
                    n56Var.d(canvas);
                    return;
                }
                return;
            case 25:
                super.dispatchDraw(canvas);
                l78 l78Var = ((wkb) this.b).s0;
                if (l78Var != null) {
                    l78Var.d(canvas);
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
            case 17:
                super.draw(canvas);
                ((mie) this.b).e(canvas, (getMeasuredWidth() - ((mie) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                w45 w45Var = (w45) this.b;
                if (w45Var != null && !w45Var.i) {
                    w45Var.i = true;
                    w45Var.a();
                    fn3 fn3Var = new fn3(w45Var, (byte) 13);
                    w45Var.h = fn3Var;
                    tuh.a(fn3Var);
                    return;
                }
                return;
            case 16:
                super.onAttachedToWindow();
                cg5 cg5Var = (cg5) this.b;
                if (cg5Var != null) {
                    cg5Var.g = this;
                    int i = 0;
                    while (true) {
                        dg5[] dg5VarArr = cg5Var.c;
                        if (i < dg5VarArr.length) {
                            dg5 dg5Var = dg5VarArr[i];
                            dg5Var.i.add(this);
                            dg5Var.a();
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 24:
                super.onAttachedToWindow();
                ((h58) this.b).f = true;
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
                w45 w45Var = (w45) this.b;
                if (w45Var != null && w45Var.i) {
                    w45Var.i = false;
                    w45Var.a();
                    fn3 fn3Var = w45Var.h;
                    HashSet hashSet = tuh.n;
                    if (hashSet != null) {
                        hashSet.remove(fn3Var);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                super.onDetachedFromWindow();
                cg5 cg5Var = (cg5) this.b;
                if (cg5Var == null || cg5Var.g == this) {
                    return;
                }
                while (true) {
                    dg5[] dg5VarArr = cg5Var.c;
                    if (i < dg5VarArr.length) {
                        dg5 dg5Var = dg5VarArr[i];
                        dg5Var.i.remove(this);
                        dg5Var.a();
                        i++;
                    } else {
                        cg5Var.g = null;
                        return;
                    }
                }
                break;
            case 24:
                super.onDetachedFromWindow();
                ((h58) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d33 d33Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                lt0 lt0Var = (lt0) this.b;
                canvas.drawColor(lt0Var.s);
                if (lt0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                uq2 uq2Var = (uq2) this.b;
                a95 a95Var = uq2Var.D1;
                float max = Math.max(uq2Var.k1.e, uq2Var.l1.e);
                a95 a95Var2 = uq2Var.C1;
                a95Var2.c(nm.M(42.0f) + uq2Var.N1.b, 0);
                a95Var2.setBounds(0, 0, getWidth(), nm.M(56.0f) + uq2Var.N1.b);
                int i5 = yle.U6;
                a95Var2.b(yle.q1(nm.V1(1.0f, 0.8f, max), yle.u0(i5, uq2Var.K0)));
                a95Var2.draw(canvas);
                if (uq2Var.G1) {
                    max = 1.0f;
                }
                int Y1 = nm.Y1(max, nm.M(48.0f) + uq2Var.N1.d, 0);
                int Y12 = nm.Y1(max, nm.M(72.0f), 0) + uq2Var.N1.d;
                float V1 = nm.V1(0.8f, nm.T0(uq2Var.N1.d), max);
                a95Var.c(0, Y1);
                a95Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                a95Var.b(yle.q1(V1, yle.u0(i5, uq2Var.K0)));
                a95Var.draw(canvas);
                return;
            case 10:
                if (((d33) this.b).T1) {
                    canvas.drawRect(d33Var.v0, 0.0f, getMeasuredWidth() - d33Var.v0, 1.0f, yle.h0);
                    return;
                }
                return;
            case 11:
                an anVar = ((yi3) this.b).r4;
                anVar.setBounds(0, 0, getWidth(), getHeight());
                anVar.draw(canvas);
                return;
            case 21:
                super.onDraw(canvas);
                kb6 kb6Var = (kb6) this.b;
                if (kb6Var.j2 - kb6Var.i2 > 1) {
                    Paint V0 = yle.V0(kb6Var.K0);
                    if (V0 == null) {
                        V0 = yle.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    return;
                }
                return;
            case 22:
                canvas.drawColor(yle.u0(yle.Y6, ((hq7) this.b).K0));
                return;
            case 26:
                wh8 wh8Var = (wh8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, wh8Var.c.size())));
                TextPaint textPaint = wh8Var.Y;
                int max2 = Math.max(nm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), nm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(yle.v0(null, yle.w5, false));
                Paint paint = wh8Var.a0;
                paint.setColor(yle.v0(null, yle.b5, false));
                RectF rectF = wh8Var.Z;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), paint);
                paint.setColor(yle.v0(null, yle.v5, false));
                rectF.set(nm.M(2.0f) + i, nm.M(2.0f), i2 - nm.M(2.0f), getMeasuredHeight() - nm.M(2.0f));
                canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), nm.M(16.2f), textPaint);
                return;
            case 27:
                kj8 kj8Var = (kj8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, kj8Var.c.size())));
                TextPaint textPaint2 = kj8Var.l0;
                int max3 = Math.max(nm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), nm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(yle.v0(null, yle.w5, false));
                Paint paint2 = kj8Var.n0;
                paint2.setColor(yle.v0(null, kj8Var.y0, false));
                RectF rectF2 = kj8Var.m0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint2);
                paint2.setColor(yle.v0(null, yle.v5, false));
                rectF2.set(nm.M(2.0f) + i3, nm.M(2.0f), i4 - nm.M(2.0f), getMeasuredHeight() - nm.M(2.0f));
                canvas.drawRoundRect(rectF2, nm.M(10.0f), nm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), nm.M(16.2f), textPaint2);
                return;
            case 28:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                return;
            case 29:
                super.onDraw(canvas);
                ((pm8) this.b).i(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                lt0 lt0Var = (lt0) this.b;
                if (lt0Var.J) {
                    lt0Var.e.m(motionEvent, true);
                }
                return lt0Var.J;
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
                dc dcVar = (dc) this.b;
                if (dcVar.L) {
                    i3 = (dc.I0(dcVar).getMeasuredHeight() + dcVar.M) - nm.M(16.0f);
                } else {
                    int M = nm.M(140.0f) + dcVar.M;
                    if (nm.M(24.0f) + dcVar.H.getMeasuredHeight() > M) {
                        M = nm.M(24.0f) + dcVar.H.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                xb6 xb6Var = ((cq0) this.b).d.J;
                if (xb6Var instanceof ni4) {
                    i4 = ((ni4) xb6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                lt0 lt0Var = (lt0) this.b;
                int height = lt0Var.getHeight();
                k2g k2gVar = lt0Var.e;
                f2g f2gVar = k2gVar.p;
                if (f2gVar == null || (round = f2gVar.h) <= 0) {
                    round = Math.round(k2gVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                d01 d01Var = (d01) this.b;
                int i8 = d01Var.p1;
                if (i8 == 0) {
                    i5 = nm.M(300.0f);
                } else {
                    i5 = (int) (i8 * d01Var.t1);
                }
                int i9 = i5 - (((d01Var.z1 - d01Var.A1) - d01Var.B1) - d01Var.C1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 4:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                super.onMeasure(i, i2);
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((h72) this.b).y.b0, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((p82) ((n82) this.b).e).g1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((j92) ((vs) this.b).d).Q, 1073741824));
                return;
            case 14:
                z85 z85Var = (z85) this.b;
                if (z85Var.L) {
                    i6 = (z85Var.x0().getMeasuredHeight() + z85Var.M) - nm.M(16.0f);
                    z85Var.N = i6;
                } else {
                    int M2 = nm.M(140.0f) + z85Var.M;
                    if (nm.M(24.0f) + z85Var.H.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (nm.M(24.0f) + z85Var.H.getMeasuredHeight()) - z85Var.P);
                    }
                    i6 = M2;
                    z85Var.N = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                z85Var.N = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 16:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(38.0f));
                return;
            case 17:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((mie) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((mie) this.b).h()), nm.M(26.0f)), 1073741824));
                return;
            case 18:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f) + ((g06) this.b).c.h2, 1073741824));
                return;
            case 19:
                int M3 = nm.M(48.0f);
                l06 l06Var = (l06) ((f42) this.b).r;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + l06Var.h2 + l06Var.n2, 1073741824));
                return;
            case 24:
                ((View) getParent()).getMeasuredHeight();
                h58 h58Var = (h58) this.b;
                Integer num = h58Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    h58Var.h = i7;
                } else {
                    h58Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                lt0 lt0Var = (lt0) this.b;
                if (lt0Var.J && lt0Var.e.n(motionEvent)) {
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
                View view = ((z91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((an3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 15:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((og5) this.b).E0();
                    return;
                }
                return;
            case 23:
                super.setAlpha(f);
                View view3 = ((xu7) this.b).fragmentView;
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
                if (((w45) this.b) != null) {
                    if (isAttachedToWindow()) {
                        w45 w45Var = (w45) this.b;
                        if (w45Var.i) {
                            w45Var.i = false;
                            w45Var.a();
                            fn3 fn3Var = w45Var.h;
                            HashSet hashSet = tuh.n;
                            if (hashSet != null) {
                                hashSet.remove(fn3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof w45) {
                    this.b = (w45) drawable;
                    if (isAttachedToWindow()) {
                        w45 w45Var2 = (w45) this.b;
                        if (!w45Var2.i) {
                            w45Var2.i = true;
                            w45Var2.a();
                            fn3 fn3Var2 = new fn3(w45Var2, (byte) 13);
                            w45Var2.h = fn3Var2;
                            tuh.a(fn3Var2);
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
                int i = d01.Q1;
                ((d01) this.b).b.invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public ub(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public ub(d01 d01Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = d01Var;
        setTag(-33024);
    }

    public ub(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
