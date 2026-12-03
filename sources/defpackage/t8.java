package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
public final class t8 extends TextView {
    public final byte a = 5;
    public final Object b;
    public final Object c;

    public t8(Activity activity, mpc mpcVar) {
        super(activity);
        this.b = new RectF();
        this.c = mpcVar;
        mpcVar.a(this);
        setText(qf6.M0(2131742938, null));
        setContentDescription(qf6.M0(2131742938, null));
        setTextColor(-1);
        setTypeface(pl.o());
        setPadding(pl.M(14.0f), pl.M(4.0f), pl.M(14.0f), pl.M(4.0f));
    }

    public final void a() {
        we6 we6Var = (we6) this.c;
        ea6 ea6Var = (ea6) this.b;
        if (ea6Var != null && we6Var != null) {
            ea6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                ea6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), ea6Var);
            }
            we6Var.k();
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
                int M = pl.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, pl.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(wtb.p1(0.45f, wtb.v0(wtb.y6, ((es0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + pl.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + pl.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = pl.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, pl.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(wtb.p1(0.45f, wtb.v0(wtb.y6, (stb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + pl.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + pl.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = wtb.z6;
                k86 k86Var = ((i86) obj).e;
                int i2 = k86.N2;
                paint3.setColor(wtb.p1(0.8f, wtb.v0(i, k86Var.H0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - pl.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + pl.M(8.0f), height, getWidth(), height, paint3);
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
                ((u8) obj).b.draw(canvas);
                super.draw(canvas);
                return;
            case 6:
                ((uv5) obj).h.draw(canvas);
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
                ((we6) this.c).b = -1L;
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
                if (((u8) obj).x) {
                    RectF rectF = pl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((hf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((op2) obj).getThemedColor(wtb.Fi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pl.M(14.0f), getWidth(), pl.M(14.0f) + (getHeight() / 2.0f), pl.M(14.0f), pl.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(wtb.v0(wtb.Fi, ((p03) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pl.M(14.0f), getWidth(), (getHeight() / 2.0f) + pl.M(14.0f), pl.M(14.0f), pl.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                mpc mpcVar = (mpc) obj;
                mpcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, pl.M(16.0f), pl.M(16.0f), mpcVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = pl.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((hf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = pl.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                ht8 ht8Var = (ht8) obj;
                paintArr[ht8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, pl.M(6.0f), pl.M(6.0f), paintArr[ht8Var.y]);
                float f = ht8Var.x;
                if (f > 0.0f && (i = ht8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, pl.M(6.0f), pl.M(6.0f), paintArr[ht8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                kl0 kl0Var = ((ur9) obj).y;
                if (kl0Var != null && kl0Var.c > 0 && kl0Var.d == 0 && !kl0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), pl.O(4.3f) / 2.0f, paint3);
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
                if (View.MeasureSpec.getSize(i) > pl.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(320.0f), 1073741824), i2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t8.onSizeChanged(int, int, int, int):void");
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
                super.setTextColor(wtb.p1(0.2f, i));
                ((we6) this.c).g(wtb.p1(0.03f, i), wtb.p1(0.175f, i), wtb.p1(0.2f, i), wtb.p1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public t8(ht8 ht8Var, Context context) {
        super(context);
        this.c = ht8Var;
        this.b = new Paint[ht8Var.f.length];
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

    public t8(ur9 ur9Var, Context context) {
        super(context);
        this.c = ur9Var;
        this.b = new Paint(1);
    }

    public t8(p03 p03Var, Context context) {
        super(context);
        this.c = p03Var;
        this.b = new Paint(1);
    }

    public t8(op2 op2Var, Context context) {
        super(context);
        this.c = op2Var;
        this.b = new Paint(1);
    }

    public t8(uv5 uv5Var, Context context) {
        super(context);
        this.c = uv5Var;
        hf1 hf1Var = new hf1();
        this.b = hf1Var;
        hf1Var.k = false;
        hf1Var.m = 2.0f;
    }

    public t8(u8 u8Var, Context context) {
        super(context);
        this.c = u8Var;
        hf1 hf1Var = new hf1();
        this.b = hf1Var;
        hf1Var.k = false;
        hf1Var.m = 2.0f;
    }

    public t8(es0 es0Var, Context context) {
        super(context);
        this.c = es0Var;
        this.b = new Paint(1);
    }

    public t8(Context context) {
        super(context);
        ea6 ea6Var = new ea6(true);
        this.b = ea6Var;
        we6 we6Var = new we6();
        this.c = we6Var;
        we6Var.l(ea6Var);
        we6Var.u = 0.65f;
        we6Var.j(4.0f);
        setBackground(we6Var);
    }

    public t8(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        this.b = new Paint(1);
    }

    public t8(i86 i86Var, Context context) {
        super(context);
        this.c = i86Var;
        this.b = new Paint(1);
    }
}
