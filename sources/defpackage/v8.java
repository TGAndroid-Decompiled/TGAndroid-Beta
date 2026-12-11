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

    public v8(Activity activity, rrc rrcVar) {
        super(activity);
        this.b = new RectF();
        this.c = rrcVar;
        rrcVar.a(this);
        setText(jh6.M0(2131742874, null));
        setContentDescription(jh6.M0(2131742874, null));
        setTextColor(-1);
        setTypeface(am.o());
        setPadding(am.M(14.0f), am.M(4.0f), am.M(14.0f), am.M(4.0f));
    }

    public final void a() {
        pg6 pg6Var = (pg6) this.c;
        xb6 xb6Var = (xb6) this.b;
        if (xb6Var != null && pg6Var != null) {
            xb6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                xb6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), xb6Var);
            }
            pg6Var.k();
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
                int M = am.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, am.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(jwb.r1(0.45f, jwb.w0(jwb.y6, ((ps0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + am.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + am.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = am.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, am.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(jwb.r1(0.45f, jwb.w0(jwb.y6, (ewb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + am.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + am.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = jwb.z6;
                da6 da6Var = ((ba6) obj).e;
                int i2 = da6.N2;
                paint3.setColor(jwb.r1(0.8f, jwb.w0(i, da6Var.H0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - am.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + am.M(8.0f), height, getWidth(), height, paint3);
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
                ((kx5) obj).h.draw(canvas);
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
                ((pg6) this.c).b = -1L;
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
                    RectF rectF = am.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((pf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((wp2) obj).getThemedColor(jwb.Di));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - am.M(14.0f), getWidth(), am.M(14.0f) + (getHeight() / 2.0f), am.M(14.0f), am.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(jwb.w0(jwb.Di, ((v03) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - am.M(14.0f), getWidth(), (getHeight() / 2.0f) + am.M(14.0f), am.M(14.0f), am.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rrc rrcVar = (rrc) obj;
                rrcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, am.M(16.0f), am.M(16.0f), rrcVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = am.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((pf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = am.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                sv8 sv8Var = (sv8) obj;
                paintArr[sv8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, am.M(6.0f), am.M(6.0f), paintArr[sv8Var.y]);
                float f = sv8Var.x;
                if (f > 0.0f && (i = sv8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, am.M(6.0f), am.M(6.0f), paintArr[sv8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                wl0 wl0Var = ((xt9) obj).y;
                if (wl0Var != null && wl0Var.c > 0 && wl0Var.d == 0 && !wl0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), am.O(4.3f) / 2.0f, paint3);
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
                if (View.MeasureSpec.getSize(i) > am.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(320.0f), 1073741824), i2);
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
                super.setTextColor(jwb.r1(0.2f, i));
                ((pg6) this.c).g(jwb.r1(0.03f, i), jwb.r1(0.175f, i), jwb.r1(0.2f, i), jwb.r1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public v8(sv8 sv8Var, Context context) {
        super(context);
        this.c = sv8Var;
        this.b = new Paint[sv8Var.f.length];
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

    public v8(xt9 xt9Var, Context context) {
        super(context);
        this.c = xt9Var;
        this.b = new Paint(1);
    }

    public v8(v03 v03Var, Context context) {
        super(context);
        this.c = v03Var;
        this.b = new Paint(1);
    }

    public v8(wp2 wp2Var, Context context) {
        super(context);
        this.c = wp2Var;
        this.b = new Paint(1);
    }

    public v8(kx5 kx5Var, Context context) {
        super(context);
        this.c = kx5Var;
        pf1 pf1Var = new pf1();
        this.b = pf1Var;
        pf1Var.k = false;
        pf1Var.m = 2.0f;
    }

    public v8(w8 w8Var, Context context) {
        super(context);
        this.c = w8Var;
        pf1 pf1Var = new pf1();
        this.b = pf1Var;
        pf1Var.k = false;
        pf1Var.m = 2.0f;
    }

    public v8(ps0 ps0Var, Context context) {
        super(context);
        this.c = ps0Var;
        this.b = new Paint(1);
    }

    public v8(Context context) {
        super(context);
        xb6 xb6Var = new xb6(true);
        this.b = xb6Var;
        pg6 pg6Var = new pg6();
        this.c = pg6Var;
        pg6Var.l(xb6Var);
        pg6Var.u = 0.65f;
        pg6Var.j(4.0f);
        setBackground(pg6Var);
    }

    public v8(Context context, ewb ewbVar) {
        super(context);
        this.c = ewbVar;
        this.b = new Paint(1);
    }

    public v8(ba6 ba6Var, Context context) {
        super(context);
        this.c = ba6Var;
        this.b = new Paint(1);
    }
}
