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

    public tb(LaunchActivity launchActivity, za5 za5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = za5Var;
        lq7.i(this);
        setOnClickListener(new ve3(this, launchActivity, (byte) 24));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rl0 rl0Var = ((ha2) this.b).M;
                if (rl0Var != null) {
                    rl0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                za5 za5Var = (za5) this.b;
                if (za5Var != null && za5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                u06 u06Var = ((pf8) this.b).M0;
                if (u06Var != null) {
                    u06Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                b08 b08Var = ((ueb) this.b).E0;
                if (b08Var != null) {
                    b08Var.d(canvas);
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
                ((mob) this.b).e(canvas, (getMeasuredWidth() - ((mob) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                pz4 pz4Var = (pz4) this.b;
                if (pz4Var != null && !pz4Var.i) {
                    pz4Var.i = true;
                    pz4Var.a();
                    lk3 lk3Var = new lk3(pz4Var, (byte) 12);
                    pz4Var.h = lk3Var;
                    oa6.a(lk3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                za5 za5Var = (za5) this.b;
                if (za5Var != null) {
                    za5Var.g = this;
                    int i = 0;
                    while (true) {
                        ab5[] ab5VarArr = za5Var.c;
                        if (i < ab5VarArr.length) {
                            ab5 ab5Var = ab5VarArr[i];
                            ab5Var.i.add(this);
                            ab5Var.a();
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
                ((xx7) this.b).f = true;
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
                pz4 pz4Var = (pz4) this.b;
                if (pz4Var != null && pz4Var.i) {
                    pz4Var.i = false;
                    pz4Var.a();
                    lk3 lk3Var = pz4Var.h;
                    HashSet hashSet = oa6.n;
                    if (hashSet != null) {
                        hashSet.remove(lk3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                za5 za5Var = (za5) this.b;
                if (za5Var == null || za5Var.g == this) {
                    return;
                }
                while (true) {
                    ab5[] ab5VarArr = za5Var.c;
                    if (i < ab5VarArr.length) {
                        ab5 ab5Var = ab5VarArr[i];
                        ab5Var.i.remove(this);
                        ab5Var.a();
                        i++;
                    } else {
                        za5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((xx7) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        r13 r13Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                sr0 sr0Var = (sr0) this.b;
                canvas.drawColor(sr0Var.s);
                if (sr0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                hp2 hp2Var = (hp2) this.b;
                f35 f35Var = hp2Var.E1;
                float max = Math.max(hp2Var.l1.e, hp2Var.m1.e);
                f35 f35Var2 = hp2Var.D1;
                f35Var2.c(hl.M(42.0f) + hp2Var.O1.b, 0);
                f35Var2.setBounds(0, 0, getWidth(), hl.M(56.0f) + hp2Var.O1.b);
                int i5 = xrb.a7;
                f35Var2.b(xrb.p1(hl.S1(1.0f, 0.8f, max), xrb.v0(i5, hp2Var.J0)));
                f35Var2.draw(canvas);
                if (hp2Var.H1) {
                    max = 1.0f;
                }
                int V1 = hl.V1(max, hl.M(48.0f) + hp2Var.O1.d, 0);
                int V12 = hl.V1(max, hl.M(72.0f), 0) + hp2Var.O1.d;
                float S1 = hl.S1(0.8f, hl.R0(hp2Var.O1.d), max);
                f35Var.c(0, V1);
                f35Var.setBounds(0, getHeight() - V12, getWidth(), getHeight());
                f35Var.b(xrb.p1(S1, xrb.v0(i5, hp2Var.J0)));
                f35Var.draw(canvas);
                return;
            case 10:
                if (((r13) this.b).U1) {
                    canvas.drawRect(r13Var.u0, 0.0f, getMeasuredWidth() - r13Var.u0, 1.0f, xrb.j0);
                    return;
                }
                return;
            case 11:
                ul ulVar = ((ag3) this.b).o4;
                ulVar.setBounds(0, 0, getWidth(), getHeight());
                ulVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                s66 s66Var = (s66) this.b;
                if (s66Var.k2 - s66Var.j2 > 1) {
                    Paint U0 = xrb.U0("paintDivider", s66Var.J0);
                    if (U0 == null) {
                        U0 = xrb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(xrb.v0(xrb.e7, ((bl7) this.b).J0));
                return;
            case 25:
                bb8 bb8Var = (bb8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, bb8Var.c.size())));
                TextPaint textPaint = bb8Var.V;
                int max2 = Math.max(hl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), hl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(xrb.w0(null, xrb.C5, false));
                Paint paint = bb8Var.X;
                paint.setColor(xrb.w0(null, xrb.h5, false));
                RectF rectF = bb8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
                paint.setColor(xrb.w0(null, xrb.B5, false));
                rectF.set(hl.M(2.0f) + i, hl.M(2.0f), i2 - hl.M(2.0f), getMeasuredHeight() - hl.M(2.0f));
                canvas.drawRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), hl.M(16.2f), textPaint);
                return;
            case 26:
                qc8 qc8Var = (qc8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, qc8Var.c.size())));
                TextPaint textPaint2 = qc8Var.i0;
                int max3 = Math.max(hl.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), hl.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(xrb.w0(null, xrb.C5, false));
                Paint paint2 = qc8Var.k0;
                paint2.setColor(xrb.w0(null, qc8Var.v0, false));
                RectF rectF2 = qc8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, hl.M(12.0f), hl.M(12.0f), paint2);
                paint2.setColor(xrb.w0(null, xrb.B5, false));
                rectF2.set(hl.M(2.0f) + i3, hl.M(2.0f), i4 - hl.M(2.0f), getMeasuredHeight() - hl.M(2.0f));
                canvas.drawRoundRect(rectF2, hl.M(10.0f), hl.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), hl.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((vf8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                sr0 sr0Var = (sr0) this.b;
                if (sr0Var.G) {
                    sr0Var.e.m(motionEvent, true);
                }
                return sr0Var.G;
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
                    i3 = (cc.z0(ccVar).getMeasuredHeight() + ccVar.J) - hl.M(16.0f);
                } else {
                    int M = hl.M(140.0f) + ccVar.J;
                    if (hl.M(24.0f) + ccVar.E.getMeasuredHeight() > M) {
                        M = hl.M(24.0f) + ccVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                e76 e76Var = ((eo0) this.b).d.G;
                if (e76Var instanceof ve4) {
                    i4 = ((ve4) e76Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                sr0 sr0Var = (sr0) this.b;
                int height = sr0Var.getHeight();
                k5d k5dVar = sr0Var.e;
                f5d f5dVar = k5dVar.p;
                if (f5dVar == null || (round = f5dVar.h) <= 0) {
                    round = Math.round(k5dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                oy0 oy0Var = (oy0) this.b;
                int i8 = oy0Var.q1;
                if (i8 == 0) {
                    i5 = hl.M(300.0f);
                } else {
                    i5 = (int) (i8 * oy0Var.u1);
                }
                int i9 = i5 - (((oy0Var.A1 - oy0Var.B1) - oy0Var.C1) - oy0Var.D1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((b62) this.b).w.K, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((h72) ((s20) this.b).e).S0);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((d82) ((jr) this.b).d).x, 1073741824));
                return;
            case 14:
                e35 e35Var = (e35) this.b;
                if (e35Var.I) {
                    i6 = (e35Var.o0().getMeasuredHeight() + e35Var.J) - hl.M(16.0f);
                    e35Var.K = i6;
                } else {
                    int M2 = hl.M(140.0f) + e35Var.J;
                    if (hl.M(24.0f) + e35Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (hl.M(24.0f) + e35Var.E.getMeasuredHeight()) - e35Var.M);
                    }
                    i6 = M2;
                    e35Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                e35Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((mob) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((mob) this.b).h()), hl.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(48.0f) + ((iv5) this.b).c.i2, 1073741824));
                return;
            case 18:
                int M3 = hl.M(48.0f);
                ov5 ov5Var = ((kv5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + ov5Var.i2 + ov5Var.o2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                xx7 xx7Var = (xx7) this.b;
                Integer num = xx7Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    xx7Var.h = i7;
                } else {
                    xx7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M4 = hl.M(64.0f);
                    if (hl.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M4) {
                        M4 = premiumPreviewFragment.V.getMeasuredHeight() + hl.M(8.0f);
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
                sr0 sr0Var = (sr0) this.b;
                if (sr0Var.G && sr0Var.e.n(motionEvent)) {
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
                View view = ((g81) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((gk3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((ep7) this.b).fragmentView;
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
                if (((pz4) this.b) != null) {
                    if (isAttachedToWindow()) {
                        pz4 pz4Var = (pz4) this.b;
                        if (pz4Var.i) {
                            pz4Var.i = false;
                            pz4Var.a();
                            lk3 lk3Var = pz4Var.h;
                            HashSet hashSet = oa6.n;
                            if (hashSet != null) {
                                hashSet.remove(lk3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof pz4) {
                    this.b = (pz4) drawable;
                    if (isAttachedToWindow()) {
                        pz4 pz4Var2 = (pz4) this.b;
                        if (!pz4Var2.i) {
                            pz4Var2.i = true;
                            pz4Var2.a();
                            lk3 lk3Var2 = new lk3(pz4Var2, (byte) 12);
                            pz4Var2.h = lk3Var2;
                            oa6.a(lk3Var2);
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
                int i = oy0.R1;
                ((oy0) this.b).b.invalidate();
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

    public tb(oy0 oy0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = oy0Var;
        setTag(-33024);
    }

    public tb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
