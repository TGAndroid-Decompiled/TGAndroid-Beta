package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class u8 extends TextView {
    public final byte a = 7;
    public final Object b;
    public final Object c;

    public u8(Activity activity, gkf gkfVar) {
        super(activity);
        this.b = new RectF();
        this.c = gkfVar;
        gkfVar.a(this);
        setText(fj6.M0(2131742713, null));
        setContentDescription(fj6.M0(2131742713, null));
        setTextColor(-1);
        setTypeface(nm.o());
        setPadding(nm.M(14.0f), nm.M(4.0f), nm.M(14.0f), nm.M(4.0f));
    }

    public final void a() {
        uh6 uh6Var = (uh6) this.c;
        ed6 ed6Var = (ed6) this.b;
        if (ed6Var != null && uh6Var != null) {
            ed6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                ed6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), ed6Var);
                ed6Var.a();
            }
            uh6Var.k();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                Paint paint = (Paint) obj2;
                int M = nm.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, nm.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(yle.q1(0.45f, yle.u0(yle.s6, ((bt0) obj).J.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + nm.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + nm.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF = (RectF) obj2;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), (Paint) obj);
                super.dispatchDraw(canvas);
                return;
            case 9:
                Paint paint2 = (Paint) obj2;
                int i = yle.t6;
                kb6 kb6Var = ((ib6) obj).e;
                int i2 = kb6.Q2;
                paint2.setColor(yle.q1(0.8f, yle.u0(i, kb6Var.K0)));
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout2 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout2.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout2.getLineWidth(i4));
                }
                float f5 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f5) - nm.M(8.0f), height, paint2);
                canvas.drawLine((getWidth() / 2.0f) + f5 + nm.M(8.0f), height, getWidth(), height, paint2);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((v8) obj).b.draw(canvas);
                super.draw(canvas);
                return;
            case 8:
                ((bz5) obj).h.draw(canvas);
                super.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 12:
                super.onDetachedFromWindow();
                ((uh6) this.c).b = -1L;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                if (((v8) obj).x) {
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((vf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
                    invalidate();
                    return;
                }
                return;
            case 1:
            case 9:
            default:
                super.onDraw(canvas);
                return;
            case 2:
                Paint paint = (Paint) obj2;
                paint.setColor(((up2) obj).getThemedColor(yle.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - nm.M(14.0f), getWidth(), nm.M(14.0f) + (getHeight() / 2.0f), nm.M(14.0f), nm.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(yle.u0(yle.xi, ((o03) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - nm.M(14.0f), getWidth(), (getHeight() / 2.0f) + nm.M(14.0f), nm.M(14.0f), nm.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 4:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), ((og5) obj).Y2);
                super.onDraw(canvas);
                return;
            case 5:
                Paint paint3 = (Paint) obj;
                paint3.setColor(-16711936);
                RectF rectF3 = (RectF) obj2;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF3, nm.M(8.0f), nm.M(8.0f), paint3);
                super.onDraw(canvas);
                return;
            case 6:
                RectF rectF4 = nm.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                pf5 pf5Var = (pf5) obj;
                paintArr[pf5Var.p1].setAlpha(255);
                canvas.drawRoundRect(rectF4, nm.M(6.0f), nm.M(6.0f), paintArr[pf5Var.p1]);
                float f = pf5Var.o1;
                if (f > 0.0f && (i = pf5Var.p1 + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, nm.M(6.0f), nm.M(6.0f), paintArr[pf5Var.p1 + 1]);
                }
                super.onDraw(canvas);
                return;
            case 7:
                RectF rectF5 = (RectF) obj2;
                rectF5.set(0.0f, 0.0f, getWidth(), getHeight());
                gkf gkfVar = (gkf) obj;
                gkfVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF5, nm.M(16.0f), nm.M(16.0f), gkfVar.b());
                super.onDraw(canvas);
                return;
            case 8:
                super.onDraw(canvas);
                RectF rectF6 = nm.P;
                rectF6.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((vf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF6, null);
                invalidate();
                return;
            case 10:
                RectF rectF7 = nm.P;
                rectF7.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr2 = (Paint[]) obj2;
                cy8 cy8Var = (cy8) obj;
                paintArr2[cy8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF7, nm.M(6.0f), nm.M(6.0f), paintArr2[cy8Var.y]);
                float f2 = cy8Var.x;
                if (f2 > 0.0f && (i2 = cy8Var.y + 1) < paintArr2.length) {
                    paintArr2[i2].setAlpha((int) (f2 * 255.0f));
                    canvas.drawRoundRect(rectF7, nm.M(6.0f), nm.M(6.0f), paintArr2[cy8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 11:
                Paint paint4 = (Paint) obj2;
                nm0 nm0Var = ((bw9) obj).y;
                if (nm0Var != null && nm0Var.c > 0 && nm0Var.d == 0 && !nm0Var.e) {
                    paint4.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), nm.O(4.3f) / 2.0f, paint4);
                    return;
                }
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 5:
                super.onMeasure(i, i2);
                return;
            case 8:
                if (View.MeasureSpec.getSize(i) > nm.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 12:
                super.onMeasure(i, i2);
                a();
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int r32, int r33, int r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8.onSizeChanged(int, int, int, int):void");
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 12:
                super.setText(charSequence, bufferType);
                a();
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    @Override
    public final void setTextColor(int i) {
        switch (this.a) {
            case 12:
                super.setTextColor(yle.q1(0.2f, i));
                ((uh6) this.c).g(yle.q1(0.03f, i), yle.q1(0.175f, i), yle.q1(0.2f, i), yle.q1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public u8(pf5 pf5Var, Context context) {
        super(context);
        this.c = pf5Var;
        this.b = new Paint[pf5Var.n1.length];
        int i = 0;
        while (true) {
            Paint[] paintArr = (Paint[]) this.b;
            if (i >= paintArr.length) {
                return;
            }
            paintArr[i] = new Paint(1);
            i++;
        }
    }

    public u8(cy8 cy8Var, Context context) {
        super(context);
        this.c = cy8Var;
        this.b = new Paint[cy8Var.f.length];
        int i = 0;
        while (true) {
            Paint[] paintArr = (Paint[]) this.b;
            if (i >= paintArr.length) {
                return;
            }
            paintArr[i] = new Paint(1);
            i++;
        }
    }

    public u8(bw9 bw9Var, Context context) {
        super(context);
        this.c = bw9Var;
        this.b = new Paint(1);
    }

    public u8(o03 o03Var, Context context) {
        super(context);
        this.c = o03Var;
        this.b = new Paint(1);
    }

    public u8(up2 up2Var, Context context) {
        super(context);
        this.c = up2Var;
        this.b = new Paint(1);
    }

    public u8(bz5 bz5Var, Context context) {
        super(context);
        this.c = bz5Var;
        vf1 vf1Var = new vf1();
        this.b = vf1Var;
        vf1Var.k = false;
        vf1Var.m = 2.0f;
    }

    public u8(v8 v8Var, Context context) {
        super(context);
        this.c = v8Var;
        vf1 vf1Var = new vf1();
        this.b = vf1Var;
        vf1Var.k = false;
        vf1Var.m = 2.0f;
    }

    public u8(bt0 bt0Var, Context context) {
        super(context);
        this.c = bt0Var;
        this.b = new Paint(1);
    }

    public u8(Context context) {
        super(context);
        ed6 ed6Var = new ed6(true);
        this.b = ed6Var;
        uh6 uh6Var = new uh6();
        this.c = uh6Var;
        ed6Var.c = true;
        uh6Var.l(ed6Var);
        uh6Var.u = 0.65f;
        uh6Var.j(4.0f);
        setBackground(uh6Var);
    }

    public u8(ib6 ib6Var, Context context) {
        super(context);
        this.c = ib6Var;
        this.b = new Paint(1);
    }

    public u8(og5 og5Var, Context context) {
        super(context);
        this.c = og5Var;
        this.b = new RectF();
    }

    public u8(LaunchActivity launchActivity) {
        super(launchActivity);
        this.b = new RectF();
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-16711936);
    }
}
