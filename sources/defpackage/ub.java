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

    public ub(LaunchActivity launchActivity, ag5 ag5Var) {
        super(launchActivity);
        this.a = (byte) 16;
        this.b = ag5Var;
        yv7.i(this);
        setOnClickListener(new uh3(this, launchActivity, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rn0 rn0Var = ((tb2) this.b).P;
                if (rn0Var != null) {
                    rn0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 16:
                super.dispatchDraw(canvas);
                ag5 ag5Var = (ag5) this.b;
                if (ag5Var != null && ag5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 20:
                super.dispatchDraw(canvas);
                m56 m56Var = ((rk8) this.b).A0;
                if (m56Var != null) {
                    m56Var.d(canvas);
                    return;
                }
                return;
            case 25:
                super.dispatchDraw(canvas);
                t58 t58Var = ((bjb) this.b).s0;
                if (t58Var != null) {
                    t58Var.d(canvas);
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
                ((qfe) this.b).e(canvas, (getMeasuredWidth() - ((qfe) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                v45 v45Var = (v45) this.b;
                if (v45Var != null && !v45Var.i) {
                    v45Var.i = true;
                    v45Var.a();
                    en3 en3Var = new en3(v45Var, (byte) 13);
                    v45Var.h = en3Var;
                    crh.a(en3Var);
                    return;
                }
                return;
            case 16:
                super.onAttachedToWindow();
                ag5 ag5Var = (ag5) this.b;
                if (ag5Var != null) {
                    ag5Var.g = this;
                    int i = 0;
                    while (true) {
                        bg5[] bg5VarArr = ag5Var.c;
                        if (i < bg5VarArr.length) {
                            bg5 bg5Var = bg5VarArr[i];
                            bg5Var.i.add(this);
                            bg5Var.a();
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
                ((o38) this.b).f = true;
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
                v45 v45Var = (v45) this.b;
                if (v45Var != null && v45Var.i) {
                    v45Var.i = false;
                    v45Var.a();
                    en3 en3Var = v45Var.h;
                    HashSet hashSet = crh.n;
                    if (hashSet != null) {
                        hashSet.remove(en3Var);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                super.onDetachedFromWindow();
                ag5 ag5Var = (ag5) this.b;
                if (ag5Var == null || ag5Var.g == this) {
                    return;
                }
                while (true) {
                    bg5[] bg5VarArr = ag5Var.c;
                    if (i < bg5VarArr.length) {
                        bg5 bg5Var = bg5VarArr[i];
                        bg5Var.i.remove(this);
                        bg5Var.a();
                        i++;
                    } else {
                        ag5Var.g = null;
                        return;
                    }
                }
                break;
            case 24:
                super.onDetachedFromWindow();
                ((o38) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        c33 c33Var;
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
                tq2 tq2Var = (tq2) this.b;
                z85 z85Var = tq2Var.D1;
                float max = Math.max(tq2Var.k1.e, tq2Var.l1.e);
                z85 z85Var2 = tq2Var.C1;
                z85Var2.c(nm.M(42.0f) + tq2Var.N1.b, 0);
                z85Var2.setBounds(0, 0, getWidth(), nm.M(56.0f) + tq2Var.N1.b);
                int i5 = aje.U6;
                z85Var2.b(aje.q1(nm.V1(1.0f, 0.8f, max), aje.u0(i5, tq2Var.K0)));
                z85Var2.draw(canvas);
                if (tq2Var.G1) {
                    max = 1.0f;
                }
                int Y1 = nm.Y1(max, nm.M(48.0f) + tq2Var.N1.d, 0);
                int Y12 = nm.Y1(max, nm.M(72.0f), 0) + tq2Var.N1.d;
                float V1 = nm.V1(0.8f, nm.T0(tq2Var.N1.d), max);
                z85Var.c(0, Y1);
                z85Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                z85Var.b(aje.q1(V1, aje.u0(i5, tq2Var.K0)));
                z85Var.draw(canvas);
                return;
            case 10:
                if (((c33) this.b).T1) {
                    canvas.drawRect(c33Var.v0, 0.0f, getMeasuredWidth() - c33Var.v0, 1.0f, aje.h0);
                    return;
                }
                return;
            case 11:
                an anVar = ((xi3) this.b).r4;
                anVar.setBounds(0, 0, getWidth(), getHeight());
                anVar.draw(canvas);
                return;
            case 21:
                super.onDraw(canvas);
                gb6 gb6Var = (gb6) this.b;
                if (gb6Var.j2 - gb6Var.i2 > 1) {
                    Paint V0 = aje.V0(gb6Var.K0);
                    if (V0 == null) {
                        V0 = aje.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    return;
                }
                return;
            case 22:
                canvas.drawColor(aje.u0(aje.Y6, ((cp7) this.b).K0));
                return;
            case 26:
                eg8 eg8Var = (eg8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, eg8Var.c.size())));
                TextPaint textPaint = eg8Var.Y;
                int max2 = Math.max(nm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), nm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(aje.v0(null, aje.w5, false));
                Paint paint = eg8Var.a0;
                paint.setColor(aje.v0(null, aje.b5, false));
                RectF rectF = eg8Var.Z;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), paint);
                paint.setColor(aje.v0(null, aje.v5, false));
                rectF.set(nm.M(2.0f) + i, nm.M(2.0f), i2 - nm.M(2.0f), getMeasuredHeight() - nm.M(2.0f));
                canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), nm.M(16.2f), textPaint);
                return;
            case 27:
                sh8 sh8Var = (sh8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, sh8Var.c.size())));
                TextPaint textPaint2 = sh8Var.l0;
                int max3 = Math.max(nm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), nm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(aje.v0(null, aje.w5, false));
                Paint paint2 = sh8Var.n0;
                paint2.setColor(aje.v0(null, sh8Var.y0, false));
                RectF rectF2 = sh8Var.m0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint2);
                paint2.setColor(aje.v0(null, aje.v5, false));
                rectF2.set(nm.M(2.0f) + i3, nm.M(2.0f), i4 - nm.M(2.0f), getMeasuredHeight() - nm.M(2.0f));
                canvas.drawRoundRect(rectF2, nm.M(10.0f), nm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), nm.M(16.2f), textPaint2);
                return;
            case 28:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                return;
            case 29:
                super.onDraw(canvas);
                ((xk8) this.b).i(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                tb6 tb6Var = ((cq0) this.b).d.J;
                if (tb6Var instanceof mi4) {
                    i4 = ((mi4) tb6Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                lt0 lt0Var = (lt0) this.b;
                int height = lt0Var.getHeight();
                qyf qyfVar = lt0Var.e;
                lyf lyfVar = qyfVar.p;
                if (lyfVar == null || (round = lyfVar.h) <= 0) {
                    round = Math.round(qyfVar.b * 160.0f);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((g72) this.b).y.b0, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((o82) ((m82) this.b).e).g1);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((i92) ((vs) this.b).d).Q, 1073741824));
                return;
            case 14:
                y85 y85Var = (y85) this.b;
                if (y85Var.L) {
                    i6 = (y85Var.x0().getMeasuredHeight() + y85Var.M) - nm.M(16.0f);
                    y85Var.N = i6;
                } else {
                    int M2 = nm.M(140.0f) + y85Var.M;
                    if (nm.M(24.0f) + y85Var.H.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (nm.M(24.0f) + y85Var.H.getMeasuredHeight()) - y85Var.P);
                    }
                    i6 = M2;
                    y85Var.N = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                y85Var.N = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 16:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(38.0f));
                return;
            case 17:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((qfe) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((qfe) this.b).h()), nm.M(26.0f)), 1073741824));
                return;
            case 18:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f) + ((f06) this.b).c.h2, 1073741824));
                return;
            case 19:
                int M3 = nm.M(48.0f);
                k06 k06Var = (k06) ((e42) this.b).r;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + k06Var.h2 + k06Var.n2, 1073741824));
                return;
            case 24:
                ((View) getParent()).getMeasuredHeight();
                o38 o38Var = (o38) this.b;
                Integer num = o38Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    o38Var.h = i7;
                } else {
                    o38Var.h = 0;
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
                View view = ((y91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((zm3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 15:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((mg5) this.b).E0();
                    return;
                }
                return;
            case 23:
                super.setAlpha(f);
                View view3 = ((st7) this.b).fragmentView;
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
                if (((v45) this.b) != null) {
                    if (isAttachedToWindow()) {
                        v45 v45Var = (v45) this.b;
                        if (v45Var.i) {
                            v45Var.i = false;
                            v45Var.a();
                            en3 en3Var = v45Var.h;
                            HashSet hashSet = crh.n;
                            if (hashSet != null) {
                                hashSet.remove(en3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof v45) {
                    this.b = (v45) drawable;
                    if (isAttachedToWindow()) {
                        v45 v45Var2 = (v45) this.b;
                        if (!v45Var2.i) {
                            v45Var2.i = true;
                            v45Var2.a();
                            en3 en3Var2 = new en3(v45Var2, (byte) 13);
                            v45Var2.h = en3Var2;
                            crh.a(en3Var2);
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
