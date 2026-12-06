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

    public v8(Activity activity, irc ircVar) {
        super(activity);
        this.b = new RectF();
        this.c = ircVar;
        ircVar.a(this);
        setText(fg6.M0(2131742897, null));
        setContentDescription(fg6.M0(2131742897, null));
        setTextColor(-1);
        setTypeface(ul.o());
        setPadding(ul.M(14.0f), ul.M(4.0f), ul.M(14.0f), ul.M(4.0f));
    }

    public final void a() {
        lf6 lf6Var = (lf6) this.c;
        ta6 ta6Var = (ta6) this.b;
        if (ta6Var != null && lf6Var != null) {
            ta6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                ta6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), ta6Var);
            }
            lf6Var.k();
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
                int M = ul.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, ul.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(svb.r1(0.45f, svb.w0(svb.y6, ((js0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + ul.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + ul.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = ul.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, ul.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(svb.r1(0.45f, svb.w0(svb.y6, (nvb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + ul.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + ul.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = svb.z6;
                z86 z86Var = ((x86) obj).e;
                int i2 = z86.N2;
                paint3.setColor(svb.r1(0.8f, svb.w0(i, z86Var.H0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - ul.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + ul.M(8.0f), height, getWidth(), height, paint3);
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
                ((hw5) obj).h.draw(canvas);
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
                ((lf6) this.c).b = -1L;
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
                    RectF rectF = ul.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((mf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((sp2) obj).getThemedColor(svb.Di));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - ul.M(14.0f), getWidth(), ul.M(14.0f) + (getHeight() / 2.0f), ul.M(14.0f), ul.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(svb.w0(svb.Di, ((t03) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - ul.M(14.0f), getWidth(), (getHeight() / 2.0f) + ul.M(14.0f), ul.M(14.0f), ul.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                irc ircVar = (irc) obj;
                ircVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, ul.M(16.0f), ul.M(16.0f), ircVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = ul.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((mf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = ul.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                wu8 wu8Var = (wu8) obj;
                paintArr[wu8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, ul.M(6.0f), ul.M(6.0f), paintArr[wu8Var.y]);
                float f = wu8Var.x;
                if (f > 0.0f && (i = wu8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, ul.M(6.0f), ul.M(6.0f), paintArr[wu8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                ql0 ql0Var = ((kt9) obj).y;
                if (ql0Var != null && ql0Var.c > 0 && ql0Var.d == 0 && !ql0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), ul.O(4.3f) / 2.0f, paint3);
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
                if (View.MeasureSpec.getSize(i) > ul.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(320.0f), 1073741824), i2);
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
                super.setTextColor(svb.r1(0.2f, i));
                ((lf6) this.c).g(svb.r1(0.03f, i), svb.r1(0.175f, i), svb.r1(0.2f, i), svb.r1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public v8(wu8 wu8Var, Context context) {
        super(context);
        this.c = wu8Var;
        this.b = new Paint[wu8Var.f.length];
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

    public v8(kt9 kt9Var, Context context) {
        super(context);
        this.c = kt9Var;
        this.b = new Paint(1);
    }

    public v8(t03 t03Var, Context context) {
        super(context);
        this.c = t03Var;
        this.b = new Paint(1);
    }

    public v8(sp2 sp2Var, Context context) {
        super(context);
        this.c = sp2Var;
        this.b = new Paint(1);
    }

    public v8(hw5 hw5Var, Context context) {
        super(context);
        this.c = hw5Var;
        mf1 mf1Var = new mf1();
        this.b = mf1Var;
        mf1Var.k = false;
        mf1Var.m = 2.0f;
    }

    public v8(w8 w8Var, Context context) {
        super(context);
        this.c = w8Var;
        mf1 mf1Var = new mf1();
        this.b = mf1Var;
        mf1Var.k = false;
        mf1Var.m = 2.0f;
    }

    public v8(js0 js0Var, Context context) {
        super(context);
        this.c = js0Var;
        this.b = new Paint(1);
    }

    public v8(Context context) {
        super(context);
        ta6 ta6Var = new ta6(true);
        this.b = ta6Var;
        lf6 lf6Var = new lf6();
        this.c = lf6Var;
        lf6Var.l(ta6Var);
        lf6Var.u = 0.65f;
        lf6Var.j(4.0f);
        setBackground(lf6Var);
    }

    public v8(Context context, nvb nvbVar) {
        super(context);
        this.c = nvbVar;
        this.b = new Paint(1);
    }

    public v8(x86 x86Var, Context context) {
        super(context);
        this.c = x86Var;
        this.b = new Paint(1);
    }
}
