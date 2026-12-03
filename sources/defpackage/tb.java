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

    public tb(LaunchActivity launchActivity, tc5 tc5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = tc5Var;
        es7.i(this);
        setOnClickListener(new jg3(this, launchActivity, (byte) 24));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                pm0 pm0Var = ((pb2) this.b).M;
                if (pm0Var != null) {
                    pm0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                tc5 tc5Var = (tc5) this.b;
                if (tc5Var != null && tc5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                n26 n26Var = ((kh8) this.b).Q0;
                if (n26Var != null) {
                    n26Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                w18 w18Var = ((sgb) this.b).I0;
                if (w18Var != null) {
                    w18Var.d(canvas);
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
                ((nqb) this.b).e(canvas, (getMeasuredWidth() - ((nqb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                h15 h15Var = (h15) this.b;
                if (h15Var != null && !h15Var.i) {
                    h15Var.i = true;
                    h15Var.a();
                    xl3 xl3Var = new xl3(h15Var, (byte) 12);
                    h15Var.h = xl3Var;
                    hc6.a(xl3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                tc5 tc5Var = (tc5) this.b;
                if (tc5Var != null) {
                    tc5Var.g = this;
                    int i = 0;
                    while (true) {
                        uc5[] uc5VarArr = tc5Var.c;
                        if (i < uc5VarArr.length) {
                            uc5 uc5Var = uc5VarArr[i];
                            uc5Var.i.add(this);
                            uc5Var.a();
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
                ((sz7) this.b).f = true;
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
                h15 h15Var = (h15) this.b;
                if (h15Var != null && h15Var.i) {
                    h15Var.i = false;
                    h15Var.a();
                    xl3 xl3Var = h15Var.h;
                    HashSet hashSet = hc6.n;
                    if (hashSet != null) {
                        hashSet.remove(xl3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                tc5 tc5Var = (tc5) this.b;
                if (tc5Var == null || tc5Var.g == this) {
                    return;
                }
                while (true) {
                    uc5[] uc5VarArr = tc5Var.c;
                    if (i < uc5VarArr.length) {
                        uc5 uc5Var = uc5VarArr[i];
                        uc5Var.i.remove(this);
                        uc5Var.a();
                        i++;
                    } else {
                        tc5Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((sz7) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        f33 f33Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                qs0 qs0Var = (qs0) this.b;
                canvas.drawColor(qs0Var.s);
                if (qs0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                oq2 oq2Var = (oq2) this.b;
                y45 y45Var = oq2Var.A1;
                float max = Math.max(oq2Var.h1.e, oq2Var.i1.e);
                y45 y45Var2 = oq2Var.z1;
                y45Var2.c(pl.M(42.0f) + oq2Var.K1.b, 0);
                y45Var2.setBounds(0, 0, getWidth(), pl.M(56.0f) + oq2Var.K1.b);
                int i5 = wtb.a7;
                y45Var2.b(wtb.p1(pl.T1(1.0f, 0.8f, max), wtb.v0(i5, oq2Var.H0)));
                y45Var2.draw(canvas);
                if (oq2Var.D1) {
                    max = 1.0f;
                }
                int W1 = pl.W1(max, pl.M(48.0f) + oq2Var.K1.d, 0);
                int W12 = pl.W1(max, pl.M(72.0f), 0) + oq2Var.K1.d;
                float T1 = pl.T1(0.8f, pl.R0(oq2Var.K1.d), max);
                y45Var.c(0, W1);
                y45Var.setBounds(0, getHeight() - W12, getWidth(), getHeight());
                y45Var.b(wtb.p1(T1, wtb.v0(i5, oq2Var.H0)));
                y45Var.draw(canvas);
                return;
            case 10:
                if (((f33) this.b).Q1) {
                    canvas.drawRect(f33Var.s0, 0.0f, getMeasuredWidth() - f33Var.s0, 1.0f, wtb.j0);
                    return;
                }
                return;
            case 11:
                cm cmVar = ((nh3) this.b).o4;
                cmVar.setBounds(0, 0, getWidth(), getHeight());
                cmVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                k86 k86Var = (k86) this.b;
                if (k86Var.g2 - k86Var.f2 > 1) {
                    Paint U0 = wtb.U0("paintDivider", k86Var.H0);
                    if (U0 == null) {
                        U0 = wtb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(wtb.v0(wtb.e7, ((rm7) this.b).H0));
                return;
            case 25:
                wc8 wc8Var = (wc8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, wc8Var.c.size())));
                TextPaint textPaint = wc8Var.V;
                int max2 = Math.max(pl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), pl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(wtb.w0(null, wtb.C5, false));
                Paint paint = wc8Var.X;
                paint.setColor(wtb.w0(null, wtb.h5, false));
                RectF rectF = wc8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
                paint.setColor(wtb.w0(null, wtb.B5, false));
                rectF.set(pl.M(2.0f) + i, pl.M(2.0f), i2 - pl.M(2.0f), getMeasuredHeight() - pl.M(2.0f));
                canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), pl.M(16.2f), textPaint);
                return;
            case 26:
                ke8 ke8Var = (ke8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, ke8Var.c.size())));
                TextPaint textPaint2 = ke8Var.i0;
                int max3 = Math.max(pl.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), pl.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(wtb.w0(null, wtb.C5, false));
                Paint paint2 = ke8Var.k0;
                paint2.setColor(wtb.w0(null, ke8Var.v0, false));
                RectF rectF2 = ke8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, pl.M(12.0f), pl.M(12.0f), paint2);
                paint2.setColor(wtb.w0(null, wtb.B5, false));
                rectF2.set(pl.M(2.0f) + i3, pl.M(2.0f), i4 - pl.M(2.0f), getMeasuredHeight() - pl.M(2.0f));
                canvas.drawRoundRect(rectF2, pl.M(10.0f), pl.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), pl.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((qh8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                qs0 qs0Var = (qs0) this.b;
                if (qs0Var.G) {
                    qs0Var.e.m(motionEvent, true);
                }
                return qs0Var.G;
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
                    i3 = (cc.A0(ccVar).getMeasuredHeight() + ccVar.J) - pl.M(16.0f);
                } else {
                    int M = pl.M(140.0f) + ccVar.J;
                    if (pl.M(24.0f) + ccVar.E.getMeasuredHeight() > M) {
                        M = pl.M(24.0f) + ccVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                w86 w86Var = ((cp0) this.b).d.G;
                if (w86Var instanceof mg4) {
                    i4 = ((mg4) w86Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                qs0 qs0Var = (qs0) this.b;
                int height = qs0Var.getHeight();
                o7d o7dVar = qs0Var.e;
                j7d j7dVar = o7dVar.p;
                if (j7dVar == null || (round = j7dVar.h) <= 0) {
                    round = Math.round(o7dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                mz0 mz0Var = (mz0) this.b;
                int i8 = mz0Var.m1;
                if (i8 == 0) {
                    i5 = pl.M(300.0f);
                } else {
                    i5 = (int) (i8 * mz0Var.q1);
                }
                int i9 = i5 - (((mz0Var.w1 - mz0Var.x1) - mz0Var.y1) - mz0Var.z1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((i72) this.b).x.V, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((p82) ((q30) this.b).e).d1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((l92) ((wr) this.b).d).N, 1073741824));
                return;
            case 14:
                x45 x45Var = (x45) this.b;
                if (x45Var.I) {
                    i6 = (x45Var.p0().getMeasuredHeight() + x45Var.J) - pl.M(16.0f);
                    x45Var.K = i6;
                } else {
                    int M2 = pl.M(140.0f) + x45Var.J;
                    if (pl.M(24.0f) + x45Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (pl.M(24.0f) + x45Var.E.getMeasuredHeight()) - x45Var.M);
                    }
                    i6 = M2;
                    x45Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                x45Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((nqb) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((nqb) this.b).h()), pl.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f) + ((cx5) this.b).c.e2, 1073741824));
                return;
            case 18:
                int M3 = pl.M(48.0f);
                ix5 ix5Var = ((ex5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + ix5Var.e2 + ix5Var.k2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                sz7 sz7Var = (sz7) this.b;
                Integer num = sz7Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    sz7Var.h = i7;
                } else {
                    sz7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M4 = pl.M(64.0f);
                    if (pl.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M4) {
                        M4 = premiumPreviewFragment.V.getMeasuredHeight() + pl.M(8.0f);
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
                qs0 qs0Var = (qs0) this.b;
                if (qs0Var.G && qs0Var.e.n(motionEvent)) {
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
                View view = ((f91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((sl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((xq7) this.b).fragmentView;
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
                if (((h15) this.b) != null) {
                    if (isAttachedToWindow()) {
                        h15 h15Var = (h15) this.b;
                        if (h15Var.i) {
                            h15Var.i = false;
                            h15Var.a();
                            xl3 xl3Var = h15Var.h;
                            HashSet hashSet = hc6.n;
                            if (hashSet != null) {
                                hashSet.remove(xl3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof h15) {
                    this.b = (h15) drawable;
                    if (isAttachedToWindow()) {
                        h15 h15Var2 = (h15) this.b;
                        if (!h15Var2.i) {
                            h15Var2.i = true;
                            h15Var2.a();
                            xl3 xl3Var2 = new xl3(h15Var2, (byte) 12);
                            h15Var2.h = xl3Var2;
                            hc6.a(xl3Var2);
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
                int i = mz0.N1;
                ((mz0) this.b).b.invalidate();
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

    public tb(mz0 mz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = mz0Var;
        setTag(-33024);
    }

    public tb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
