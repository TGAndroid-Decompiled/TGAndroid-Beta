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
    public final byte a = 6;
    public final Object b;
    public final Object c;

    public t8(Activity activity, mmc mmcVar) {
        super(activity);
        this.b = new RectF();
        this.c = mmcVar;
        mmcVar.a(this);
        setText(nd6.M0(2131742923, null));
        setContentDescription(nd6.M0(2131742923, null));
        setTextColor(-1);
        setTypeface(hm.o());
        setPadding(hm.L(14.0f), hm.L(4.0f), hm.L(14.0f), hm.L(4.0f));
    }

    public final void a() {
        uc6 uc6Var = (uc6) this.c;
        d86 d86Var = (d86) this.b;
        if (d86Var != null && uc6Var != null) {
            d86Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                d86Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), d86Var);
            }
            uc6Var.k();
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
                int L = hm.L(1.0f) + (getHeight() / 2);
                int max = Math.max(1, hm.L(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(brb.p1(0.45f, brb.v0(brb.y6, ((gs0) obj).a0.c)));
                    float f = L;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + hm.L(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + hm.L(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int L2 = hm.L(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, hm.L(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(brb.p1(0.45f, brb.v0(brb.y6, (wqb) obj)));
                    float f5 = L2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + hm.L(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + hm.L(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 8:
                Paint paint3 = (Paint) obj2;
                int i = brb.z6;
                j66 j66Var = ((h66) obj).e;
                int i2 = j66.R2;
                paint3.setColor(brb.p1(0.8f, brb.v0(i, j66Var.J0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - hm.L(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + hm.L(8.0f), height, getWidth(), height, paint3);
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
            case 7:
                ((tt5) obj).h.draw(canvas);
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
            case 11:
                super.onDetachedFromWindow();
                ((uc6) this.c).b = -1L;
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
                    RectF rectF = hm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ff1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
                    invalidate();
                    return;
                }
                return;
            case 1:
            case 2:
            case 8:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                Paint paint = (Paint) obj2;
                paint.setColor(brb.v0(brb.Fi, ((o22) obj).J0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - hm.L(14.0f), getWidth(), hm.L(14.0f) + (getHeight() / 2.0f), hm.L(14.0f), hm.L(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(((dp2) obj).getThemedColor(brb.Fi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - hm.L(14.0f), getWidth(), hm.L(14.0f) + (getHeight() / 2.0f), hm.L(14.0f), hm.L(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                Paint paint3 = (Paint) obj2;
                paint3.setColor(brb.v0(brb.Fi, ((xz2) obj).J0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - hm.L(14.0f), getWidth(), (getHeight() / 2.0f) + hm.L(14.0f), hm.L(14.0f), hm.L(14.0f), paint3);
                super.onDraw(canvas);
                return;
            case 6:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                mmc mmcVar = (mmc) obj;
                mmcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, hm.L(16.0f), hm.L(16.0f), mmcVar.b());
                super.onDraw(canvas);
                return;
            case 7:
                super.onDraw(canvas);
                RectF rectF3 = hm.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((ff1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 9:
                RectF rectF4 = hm.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                mq8 mq8Var = (mq8) obj;
                paintArr[mq8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, hm.L(6.0f), hm.L(6.0f), paintArr[mq8Var.y]);
                float f = mq8Var.x;
                if (f > 0.0f && (i = mq8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, hm.L(6.0f), hm.L(6.0f), paintArr[mq8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 10:
                Paint paint4 = (Paint) obj2;
                ml0 ml0Var = ((cp9) obj).y;
                if (ml0Var != null && ml0Var.c > 0 && ml0Var.d == 0 && !ml0Var.e) {
                    paint4.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), hm.N(4.3f) / 2.0f, paint4);
                    return;
                }
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 7:
                if (View.MeasureSpec.getSize(i) > hm.L(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(320.0f), 1073741824), i2);
                    return;
                } else {
                    super.onMeasure(i, i2);
                    return;
                }
            case 11:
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
            case 11:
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
            case 11:
                super.setTextColor(brb.p1(0.2f, i));
                ((uc6) this.c).g(brb.p1(0.03f, i), brb.p1(0.175f, i), brb.p1(0.2f, i), brb.p1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public t8(mq8 mq8Var, Context context) {
        super(context);
        this.c = mq8Var;
        this.b = new Paint[mq8Var.f.length];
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

    public t8(cp9 cp9Var, Context context) {
        super(context);
        this.c = cp9Var;
        this.b = new Paint(1);
    }

    public t8(xz2 xz2Var, Context context) {
        super(context);
        this.c = xz2Var;
        this.b = new Paint(1);
    }

    public t8(dp2 dp2Var, Context context) {
        super(context);
        this.c = dp2Var;
        this.b = new Paint(1);
    }

    public t8(tt5 tt5Var, Context context) {
        super(context);
        this.c = tt5Var;
        ff1 ff1Var = new ff1();
        this.b = ff1Var;
        ff1Var.k = false;
        ff1Var.m = 2.0f;
    }

    public t8(u8 u8Var, Context context) {
        super(context);
        this.c = u8Var;
        ff1 ff1Var = new ff1();
        this.b = ff1Var;
        ff1Var.k = false;
        ff1Var.m = 2.0f;
    }

    public t8(gs0 gs0Var, Context context) {
        super(context);
        this.c = gs0Var;
        this.b = new Paint(1);
    }

    public t8(Context context) {
        super(context);
        d86 d86Var = new d86(true);
        this.b = d86Var;
        uc6 uc6Var = new uc6();
        this.c = uc6Var;
        uc6Var.l(d86Var);
        uc6Var.u = 0.65f;
        uc6Var.j(4.0f);
        setBackground(uc6Var);
    }

    public t8(Context context, wqb wqbVar) {
        super(context);
        this.c = wqbVar;
        this.b = new Paint(1);
    }

    public t8(h66 h66Var, Context context) {
        super(context);
        this.c = h66Var;
        this.b = new Paint(1);
    }

    public t8(o22 o22Var, Context context) {
        super(context);
        this.c = o22Var;
        this.b = new Paint(1);
    }
}
