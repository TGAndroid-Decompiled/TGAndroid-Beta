package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
public final class v8 extends TextView {
    public final byte a = 5;
    public final Object b;
    public final Object c;

    public v8(Activity activity, bsc bscVar) {
        super(activity);
        this.b = new RectF();
        this.c = bscVar;
        bscVar.a(this);
        setText(kh6.M0(2131742888, null));
        setContentDescription(kh6.M0(2131742888, null));
        setTextColor(-1);
        setTypeface(bm.o());
        setPadding(bm.M(14.0f), bm.M(4.0f), bm.M(14.0f), bm.M(4.0f));
    }

    public final void a() {
        qg6 qg6Var = (qg6) this.c;
        yb6 yb6Var = (yb6) this.b;
        if (yb6Var != null && qg6Var != null) {
            yb6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                yb6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), yb6Var);
            }
            qg6Var.k();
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
                int M = bm.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, bm.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(nwb.r1(0.45f, nwb.w0(nwb.y6, ((os0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + bm.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + bm.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = bm.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, bm.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(nwb.r1(0.45f, nwb.w0(nwb.y6, (iwb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + bm.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + bm.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = nwb.z6;
                fa6 fa6Var = ((da6) obj).e;
                int i2 = fa6.N2;
                paint3.setColor(nwb.r1(0.8f, nwb.w0(i, fa6Var.H0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - bm.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + bm.M(8.0f), height, getWidth(), height, paint3);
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
                ((w8) obj).b.draw(canvas);
                super.draw(canvas);
                return;
            case 6:
                ((mx5) obj).h.draw(canvas);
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
            case 10:
                super.onDetachedFromWindow();
                ((qg6) this.c).b = -1L;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                if (((w8) obj).x) {
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((qf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
                    invalidate();
                    return;
                }
                return;
            case 1:
            case 2:
            case 7:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                Paint paint = (Paint) obj2;
                paint.setColor(((xp2) obj).getThemedColor(nwb.Di));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - bm.M(14.0f), getWidth(), bm.M(14.0f) + (getHeight() / 2.0f), bm.M(14.0f), bm.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(nwb.w0(nwb.Di, ((y03) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - bm.M(14.0f), getWidth(), (getHeight() / 2.0f) + bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                bsc bscVar = (bsc) obj;
                bscVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), bscVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = bm.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((qf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = bm.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                bw8 bw8Var = (bw8) obj;
                paintArr[bw8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, bm.M(6.0f), bm.M(6.0f), paintArr[bw8Var.y]);
                float f = bw8Var.x;
                if (f > 0.0f && (i = bw8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, bm.M(6.0f), bm.M(6.0f), paintArr[bw8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                vl0 vl0Var = ((fu9) obj).y;
                if (vl0Var != null && vl0Var.c > 0 && vl0Var.d == 0 && !vl0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), bm.O(4.3f) / 2.0f, paint3);
                    return;
                }
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 6:
                if (View.MeasureSpec.getSize(i) > bm.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 10:
                super.onMeasure(i, i2);
                a();
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8.onSizeChanged(int, int, int, int):void");
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 10:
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
            case 10:
                super.setTextColor(nwb.r1(0.2f, i));
                ((qg6) this.c).g(nwb.r1(0.03f, i), nwb.r1(0.175f, i), nwb.r1(0.2f, i), nwb.r1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public v8(bw8 bw8Var, Context context) {
        super(context);
        this.c = bw8Var;
        this.b = new Paint[bw8Var.f.length];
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

    public v8(fu9 fu9Var, Context context) {
        super(context);
        this.c = fu9Var;
        this.b = new Paint(1);
    }

    public v8(y03 y03Var, Context context) {
        super(context);
        this.c = y03Var;
        this.b = new Paint(1);
    }

    public v8(xp2 xp2Var, Context context) {
        super(context);
        this.c = xp2Var;
        this.b = new Paint(1);
    }

    public v8(mx5 mx5Var, Context context) {
        super(context);
        this.c = mx5Var;
        qf1 qf1Var = new qf1();
        this.b = qf1Var;
        qf1Var.k = false;
        qf1Var.m = 2.0f;
    }

    public v8(w8 w8Var, Context context) {
        super(context);
        this.c = w8Var;
        qf1 qf1Var = new qf1();
        this.b = qf1Var;
        qf1Var.k = false;
        qf1Var.m = 2.0f;
    }

    public v8(os0 os0Var, Context context) {
        super(context);
        this.c = os0Var;
        this.b = new Paint(1);
    }

    public v8(Context context) {
        super(context);
        yb6 yb6Var = new yb6(true);
        this.b = yb6Var;
        qg6 qg6Var = new qg6();
        this.c = qg6Var;
        qg6Var.l(yb6Var);
        qg6Var.u = 0.65f;
        qg6Var.j(4.0f);
        setBackground(qg6Var);
    }

    public v8(Context context, iwb iwbVar) {
        super(context);
        this.c = iwbVar;
        this.b = new Paint(1);
    }

    public v8(da6 da6Var, Context context) {
        super(context);
        this.c = da6Var;
        this.b = new Paint(1);
    }
}
