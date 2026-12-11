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
public final class vb extends View {
    public final byte a;
    public Object b;

    public vb(LaunchActivity launchActivity, le5 le5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = le5Var;
        ru7.i(this);
        setOnClickListener(new sg3(this, launchActivity, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                an0 an0Var = ((wb2) this.b).M;
                if (an0Var != null) {
                    an0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                le5 le5Var = (le5) this.b;
                if (le5Var != null && le5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                e46 e46Var = ((vj8) this.b).w0;
                if (e46Var != null) {
                    e46Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                f48 f48Var = ((fjb) this.b).o0;
                if (f48Var != null) {
                    f48Var.d(canvas);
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
                ((ysb) this.b).e(canvas, (getMeasuredWidth() - ((ysb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                z25 z25Var = (z25) this.b;
                if (z25Var != null && !z25Var.i) {
                    z25Var.i = true;
                    z25Var.a();
                    fm3 fm3Var = new fm3(z25Var, (byte) 12);
                    z25Var.h = fm3Var;
                    ae6.a(fm3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                le5 le5Var = (le5) this.b;
                if (le5Var != null) {
                    le5Var.g = this;
                    int i = 0;
                    while (true) {
                        me5[] me5VarArr = le5Var.c;
                        if (i < me5VarArr.length) {
                            me5 me5Var = me5VarArr[i];
                            me5Var.i.add(this);
                            me5Var.a();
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
                ((a28) this.b).f = true;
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
                z25 z25Var = (z25) this.b;
                if (z25Var != null && z25Var.i) {
                    z25Var.i = false;
                    z25Var.a();
                    fm3 fm3Var = z25Var.h;
                    HashSet hashSet = ae6.n;
                    if (hashSet != null) {
                        hashSet.remove(fm3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                le5 le5Var = (le5) this.b;
                if (le5Var == null || le5Var.g == this) {
                    return;
                }
                while (true) {
                    me5[] me5VarArr = le5Var.c;
                    if (i < me5VarArr.length) {
                        me5 me5Var = me5VarArr[i];
                        me5Var.i.remove(this);
                        me5Var.a();
                        i++;
                    } else {
                        le5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((a28) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        n33 n33Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                at0 at0Var = (at0) this.b;
                canvas.drawColor(at0Var.s);
                if (at0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                wq2 wq2Var = (wq2) this.b;
                q65 q65Var = wq2Var.A1;
                float max = Math.max(wq2Var.h1.e, wq2Var.i1.e);
                q65 q65Var2 = wq2Var.z1;
                q65Var2.c(am.M(42.0f) + wq2Var.K1.b, 0);
                q65Var2.setBounds(0, 0, getWidth(), am.M(56.0f) + wq2Var.K1.b);
                int i5 = jwb.a7;
                q65Var2.b(jwb.r1(am.U1(1.0f, 0.8f, max), jwb.w0(i5, wq2Var.H0)));
                q65Var2.draw(canvas);
                if (wq2Var.D1) {
                    max = 1.0f;
                }
                int X1 = am.X1(max, am.M(48.0f) + wq2Var.K1.d, 0);
                int X12 = am.X1(max, am.M(72.0f), 0) + wq2Var.K1.d;
                float U1 = am.U1(0.8f, am.S0(wq2Var.K1.d), max);
                q65Var.c(0, X1);
                q65Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                q65Var.b(jwb.r1(U1, jwb.w0(i5, wq2Var.H0)));
                q65Var.draw(canvas);
                return;
            case 10:
                if (((n33) this.b).Q1) {
                    canvas.drawRect(n33Var.s0, 0.0f, getMeasuredWidth() - n33Var.s0, 1.0f, jwb.j0);
                    return;
                }
                return;
            case 11:
                nm nmVar = ((xh3) this.b).n4;
                nmVar.setBounds(0, 0, getWidth(), getHeight());
                nmVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                da6 da6Var = (da6) this.b;
                if (da6Var.g2 - da6Var.f2 > 1) {
                    Paint V0 = jwb.V0("paintDivider", da6Var.H0);
                    if (V0 == null) {
                        V0 = jwb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(jwb.w0(jwb.e7, ((co7) this.b).H0));
                return;
            case 25:
                hf8 hf8Var = (hf8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, hf8Var.c.size())));
                TextPaint textPaint = hf8Var.V;
                int max2 = Math.max(am.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), am.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(jwb.x0(null, jwb.C5, false));
                Paint paint = hf8Var.X;
                paint.setColor(jwb.x0(null, jwb.h5, false));
                RectF rectF = hf8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), paint);
                paint.setColor(jwb.x0(null, jwb.B5, false));
                rectF.set(am.M(2.0f) + i, am.M(2.0f), i2 - am.M(2.0f), getMeasuredHeight() - am.M(2.0f));
                canvas.drawRoundRect(rectF, am.M(10.0f), am.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), am.M(16.2f), textPaint);
                return;
            case 26:
                vg8 vg8Var = (vg8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, vg8Var.c.size())));
                TextPaint textPaint2 = vg8Var.i0;
                int max3 = Math.max(am.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), am.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(jwb.x0(null, jwb.C5, false));
                Paint paint2 = vg8Var.k0;
                paint2.setColor(jwb.x0(null, vg8Var.v0, false));
                RectF rectF2 = vg8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, am.M(12.0f), am.M(12.0f), paint2);
                paint2.setColor(jwb.x0(null, jwb.B5, false));
                rectF2.set(am.M(2.0f) + i3, am.M(2.0f), i4 - am.M(2.0f), getMeasuredHeight() - am.M(2.0f));
                canvas.drawRoundRect(rectF2, am.M(10.0f), am.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), am.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((ck8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                at0 at0Var = (at0) this.b;
                if (at0Var.G) {
                    at0Var.e.m(motionEvent, true);
                }
                return at0Var.G;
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
                ec ecVar = (ec) this.b;
                if (ecVar.I) {
                    i3 = (ec.B0(ecVar).getMeasuredHeight() + ecVar.J) - am.M(16.0f);
                } else {
                    int M = am.M(140.0f) + ecVar.J;
                    if (am.M(24.0f) + ecVar.E.getMeasuredHeight() > M) {
                        M = am.M(24.0f) + ecVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                pa6 pa6Var = ((np0) this.b).d.G;
                if (pa6Var instanceof dh4) {
                    i4 = ((dh4) pa6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                v9d v9dVar = at0Var.e;
                q9d q9dVar = v9dVar.p;
                if (q9dVar == null || (round = q9dVar.h) <= 0) {
                    round = Math.round(v9dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                wz0 wz0Var = (wz0) this.b;
                int i8 = wz0Var.m1;
                if (i8 == 0) {
                    i5 = am.M(300.0f);
                } else {
                    i5 = (int) (i8 * wz0Var.q1);
                }
                int i9 = i5 - (((wz0Var.w1 - wz0Var.x1) - wz0Var.y1) - wz0Var.z1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((n72) this.b).x.V, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((v82) ((t82) this.b).e).d1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((r92) ((is) this.b).d).N, 1073741824));
                return;
            case 14:
                p65 p65Var = (p65) this.b;
                if (p65Var.I) {
                    i6 = (p65Var.q0().getMeasuredHeight() + p65Var.J) - am.M(16.0f);
                    p65Var.K = i6;
                } else {
                    int M2 = am.M(140.0f) + p65Var.J;
                    if (am.M(24.0f) + p65Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (am.M(24.0f) + p65Var.E.getMeasuredHeight()) - p65Var.M);
                    }
                    i6 = M2;
                    p65Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                p65Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((ysb) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((ysb) this.b).h()), am.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(48.0f) + ((ry5) this.b).c.e2, 1073741824));
                return;
            case 18:
                int M3 = am.M(48.0f);
                yy5 yy5Var = ((uy5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + yy5Var.e2 + yy5Var.k2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                a28 a28Var = (a28) this.b;
                Integer num = a28Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    a28Var.h = i7;
                } else {
                    a28Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M4 = am.M(64.0f);
                    if (am.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M4) {
                        M4 = premiumPreviewFragment.V.getMeasuredHeight() + am.M(8.0f);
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
                at0 at0Var = (at0) this.b;
                if (at0Var.G && at0Var.e.n(motionEvent)) {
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
                View view = ((q91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((am3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((ms7) this.b).fragmentView;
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
                if (((z25) this.b) != null) {
                    if (isAttachedToWindow()) {
                        z25 z25Var = (z25) this.b;
                        if (z25Var.i) {
                            z25Var.i = false;
                            z25Var.a();
                            fm3 fm3Var = z25Var.h;
                            HashSet hashSet = ae6.n;
                            if (hashSet != null) {
                                hashSet.remove(fm3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof z25) {
                    this.b = (z25) drawable;
                    if (isAttachedToWindow()) {
                        z25 z25Var2 = (z25) this.b;
                        if (!z25Var2.i) {
                            z25Var2.i = true;
                            z25Var2.a();
                            fm3 fm3Var2 = new fm3(z25Var2, (byte) 12);
                            z25Var2.h = fm3Var2;
                            ae6.a(fm3Var2);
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
                int i = wz0.N1;
                ((wz0) this.b).b.invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public vb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public vb(wz0 wz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = wz0Var;
        setTag(-33024);
    }

    public vb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
