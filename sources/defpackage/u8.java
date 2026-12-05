package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
public final class u8 extends TextView {
    public final byte a = 5;
    public final Object b;
    public final Object c;

    public u8(Activity activity, brc brcVar) {
        super(activity);
        this.b = new RectF();
        this.c = brcVar;
        brcVar.a(this);
        setText(ag6.M0(2131742896, null));
        setContentDescription(ag6.M0(2131742896, null));
        setTextColor(-1);
        setTypeface(pl.o());
        setPadding(pl.M(14.0f), pl.M(4.0f), pl.M(14.0f), pl.M(4.0f));
    }

    public final void a() {
        gf6 gf6Var = (gf6) this.c;
        oa6 oa6Var = (oa6) this.b;
        if (oa6Var != null && gf6Var != null) {
            oa6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                oa6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), oa6Var);
            }
            gf6Var.k();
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
                    paint.setColor(lvb.p1(0.45f, lvb.v0(lvb.y6, ((es0) obj).a0.c)));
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
                    paint2.setColor(lvb.p1(0.45f, lvb.v0(lvb.y6, (hvb) obj)));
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
                int i = lvb.z6;
                u86 u86Var = ((s86) obj).e;
                int i2 = u86.N2;
                paint3.setColor(lvb.p1(0.8f, lvb.v0(i, u86Var.H0)));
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
                ((v8) obj).b.draw(canvas);
                super.draw(canvas);
                return;
            case 6:
                ((cw5) obj).h.draw(canvas);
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
                ((gf6) this.c).b = -1L;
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
                if (((v8) obj).x) {
                    RectF rectF = pl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((gf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((op2) obj).getThemedColor(lvb.Fi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pl.M(14.0f), getWidth(), pl.M(14.0f) + (getHeight() / 2.0f), pl.M(14.0f), pl.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(lvb.v0(lvb.Fi, ((o03) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pl.M(14.0f), getWidth(), (getHeight() / 2.0f) + pl.M(14.0f), pl.M(14.0f), pl.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                brc brcVar = (brc) obj;
                brcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, pl.M(16.0f), pl.M(16.0f), brcVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = pl.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = pl.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                qu8 qu8Var = (qu8) obj;
                paintArr[qu8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, pl.M(6.0f), pl.M(6.0f), paintArr[qu8Var.y]);
                float f = qu8Var.x;
                if (f > 0.0f && (i = qu8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, pl.M(6.0f), pl.M(6.0f), paintArr[qu8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                kl0 kl0Var = ((zs9) obj).y;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8.onSizeChanged(int, int, int, int):void");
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
                super.setTextColor(lvb.p1(0.2f, i));
                ((gf6) this.c).g(lvb.p1(0.03f, i), lvb.p1(0.175f, i), lvb.p1(0.2f, i), lvb.p1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public u8(qu8 qu8Var, Context context) {
        super(context);
        this.c = qu8Var;
        this.b = new Paint[qu8Var.f.length];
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

    public u8(zs9 zs9Var, Context context) {
        super(context);
        this.c = zs9Var;
        this.b = new Paint(1);
    }

    public u8(o03 o03Var, Context context) {
        super(context);
        this.c = o03Var;
        this.b = new Paint(1);
    }

    public u8(op2 op2Var, Context context) {
        super(context);
        this.c = op2Var;
        this.b = new Paint(1);
    }

    public u8(cw5 cw5Var, Context context) {
        super(context);
        this.c = cw5Var;
        gf1 gf1Var = new gf1();
        this.b = gf1Var;
        gf1Var.k = false;
        gf1Var.m = 2.0f;
    }

    public u8(v8 v8Var, Context context) {
        super(context);
        this.c = v8Var;
        gf1 gf1Var = new gf1();
        this.b = gf1Var;
        gf1Var.k = false;
        gf1Var.m = 2.0f;
    }

    public u8(es0 es0Var, Context context) {
        super(context);
        this.c = es0Var;
        this.b = new Paint(1);
    }

    public u8(Context context) {
        super(context);
        oa6 oa6Var = new oa6(true);
        this.b = oa6Var;
        gf6 gf6Var = new gf6();
        this.c = gf6Var;
        gf6Var.l(oa6Var);
        gf6Var.u = 0.65f;
        gf6Var.j(4.0f);
        setBackground(gf6Var);
    }

    public u8(Context context, hvb hvbVar) {
        super(context);
        this.c = hvbVar;
        this.b = new Paint(1);
    }

    public u8(s86 s86Var, Context context) {
        super(context);
        this.c = s86Var;
        this.b = new Paint(1);
    }
}
