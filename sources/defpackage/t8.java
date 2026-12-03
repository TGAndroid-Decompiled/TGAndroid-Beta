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

    public t8(Activity activity, lpc lpcVar) {
        super(activity);
        this.b = new RectF();
        this.c = lpcVar;
        lpcVar.a(this);
        setText(of6.M0(2131742941, null));
        setContentDescription(of6.M0(2131742941, null));
        setTextColor(-1);
        setTypeface(ol.o());
        setPadding(ol.M(14.0f), ol.M(4.0f), ol.M(14.0f), ol.M(4.0f));
    }

    public final void a() {
        ue6 ue6Var = (ue6) this.c;
        ca6 ca6Var = (ca6) this.b;
        if (ca6Var != null && ue6Var != null) {
            ca6Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                ca6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), ca6Var);
            }
            ue6Var.k();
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
                int M = ol.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, ol.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(wtb.p1(0.45f, wtb.v0(wtb.y6, ((ds0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + ol.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + ol.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = ol.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, ol.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(wtb.p1(0.45f, wtb.v0(wtb.y6, (rtb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + ol.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + ol.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = wtb.z6;
                i86 i86Var = ((g86) obj).e;
                int i2 = i86.N2;
                paint3.setColor(wtb.p1(0.8f, wtb.v0(i, i86Var.H0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - ol.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + ol.M(8.0f), height, getWidth(), height, paint3);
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
                ((sv5) obj).h.draw(canvas);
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
                ((ue6) this.c).b = -1L;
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
                    RectF rectF = ol.P;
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
                paint.setColor(((np2) obj).getThemedColor(wtb.Fi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - ol.M(14.0f), getWidth(), ol.M(14.0f) + (getHeight() / 2.0f), ol.M(14.0f), ol.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(wtb.v0(wtb.Fi, ((o03) obj).H0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - ol.M(14.0f), getWidth(), (getHeight() / 2.0f) + ol.M(14.0f), ol.M(14.0f), ol.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                lpc lpcVar = (lpc) obj;
                lpcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, ol.M(16.0f), ol.M(16.0f), lpcVar.b());
                super.onDraw(canvas);
                return;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = ol.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 8:
                RectF rectF4 = ol.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                gt8 gt8Var = (gt8) obj;
                paintArr[gt8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, ol.M(6.0f), ol.M(6.0f), paintArr[gt8Var.y]);
                float f = gt8Var.x;
                if (f > 0.0f && (i = gt8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, ol.M(6.0f), ol.M(6.0f), paintArr[gt8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint3 = (Paint) obj2;
                jl0 jl0Var = ((tr9) obj).y;
                if (jl0Var != null && jl0Var.c > 0 && jl0Var.d == 0 && !jl0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), ol.O(4.3f) / 2.0f, paint3);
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
                if (View.MeasureSpec.getSize(i) > ol.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(320.0f), 1073741824), i2);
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
                ((ue6) this.c).g(wtb.p1(0.03f, i), wtb.p1(0.175f, i), wtb.p1(0.2f, i), wtb.p1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public t8(gt8 gt8Var, Context context) {
        super(context);
        this.c = gt8Var;
        this.b = new Paint[gt8Var.f.length];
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

    public t8(tr9 tr9Var, Context context) {
        super(context);
        this.c = tr9Var;
        this.b = new Paint(1);
    }

    public t8(o03 o03Var, Context context) {
        super(context);
        this.c = o03Var;
        this.b = new Paint(1);
    }

    public t8(np2 np2Var, Context context) {
        super(context);
        this.c = np2Var;
        this.b = new Paint(1);
    }

    public t8(sv5 sv5Var, Context context) {
        super(context);
        this.c = sv5Var;
        gf1 gf1Var = new gf1();
        this.b = gf1Var;
        gf1Var.k = false;
        gf1Var.m = 2.0f;
    }

    public t8(u8 u8Var, Context context) {
        super(context);
        this.c = u8Var;
        gf1 gf1Var = new gf1();
        this.b = gf1Var;
        gf1Var.k = false;
        gf1Var.m = 2.0f;
    }

    public t8(ds0 ds0Var, Context context) {
        super(context);
        this.c = ds0Var;
        this.b = new Paint(1);
    }

    public t8(Context context) {
        super(context);
        ca6 ca6Var = new ca6(true);
        this.b = ca6Var;
        ue6 ue6Var = new ue6();
        this.c = ue6Var;
        ue6Var.l(ca6Var);
        ue6Var.u = 0.65f;
        ue6Var.j(4.0f);
        setBackground(ue6Var);
    }

    public t8(Context context, rtb rtbVar) {
        super(context);
        this.c = rtbVar;
        this.b = new Paint(1);
    }

    public t8(g86 g86Var, Context context) {
        super(context);
        this.c = g86Var;
        this.b = new Paint(1);
    }
}
