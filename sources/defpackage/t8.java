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

    public t8(Activity activity, jnc jncVar) {
        super(activity);
        this.b = new RectF();
        this.c = jncVar;
        jncVar.a(this);
        setText(xd6.M0(2131742947, null));
        setContentDescription(xd6.M0(2131742947, null));
        setTextColor(-1);
        setTypeface(hl.o());
        setPadding(hl.M(14.0f), hl.M(4.0f), hl.M(14.0f), hl.M(4.0f));
    }

    public final void a() {
        dd6 dd6Var = (dd6) this.c;
        l86 l86Var = (l86) this.b;
        if (l86Var != null && dd6Var != null) {
            l86Var.rewind();
            if (getLayout() != null && getLayout().getText() != null) {
                l86Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
                getLayout().getSelectionPath(0, getLayout().getText().length(), l86Var);
            }
            dd6Var.k();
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
                int M = hl.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, hl.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(xrb.p1(0.45f, xrb.v0(xrb.y6, ((gr0) obj).a0.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + hl.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + hl.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = hl.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, hl.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(xrb.p1(0.45f, xrb.v0(xrb.y6, (trb) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + hl.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + hl.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 8:
                Paint paint3 = (Paint) obj2;
                int i = xrb.z6;
                s66 s66Var = ((q66) obj).e;
                int i2 = s66.R2;
                paint3.setColor(xrb.p1(0.8f, xrb.v0(i, s66Var.J0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - hl.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + hl.M(8.0f), height, getWidth(), height, paint3);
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
                ((bu5) obj).h.draw(canvas);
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
                ((dd6) this.c).b = -1L;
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
                    RectF rectF = hl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((he1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(xrb.v0(xrb.Fi, ((s12) obj).J0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - hl.M(14.0f), getWidth(), hl.M(14.0f) + (getHeight() / 2.0f), hl.M(14.0f), hl.M(14.0f), paint);
                super.onDraw(canvas);
                return;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(((ho2) obj).getThemedColor(xrb.Fi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - hl.M(14.0f), getWidth(), hl.M(14.0f) + (getHeight() / 2.0f), hl.M(14.0f), hl.M(14.0f), paint2);
                super.onDraw(canvas);
                return;
            case 5:
                Paint paint3 = (Paint) obj2;
                paint3.setColor(xrb.v0(xrb.Fi, ((cz2) obj).J0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - hl.M(14.0f), getWidth(), (getHeight() / 2.0f) + hl.M(14.0f), hl.M(14.0f), hl.M(14.0f), paint3);
                super.onDraw(canvas);
                return;
            case 6:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                jnc jncVar = (jnc) obj;
                jncVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, hl.M(16.0f), hl.M(16.0f), jncVar.b());
                super.onDraw(canvas);
                return;
            case 7:
                super.onDraw(canvas);
                RectF rectF3 = hl.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((he1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                return;
            case 9:
                RectF rectF4 = hl.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                nr8 nr8Var = (nr8) obj;
                paintArr[nr8Var.y].setAlpha(255);
                canvas.drawRoundRect(rectF4, hl.M(6.0f), hl.M(6.0f), paintArr[nr8Var.y]);
                float f = nr8Var.x;
                if (f > 0.0f && (i = nr8Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, hl.M(6.0f), hl.M(6.0f), paintArr[nr8Var.y + 1]);
                }
                super.onDraw(canvas);
                return;
            case 10:
                Paint paint4 = (Paint) obj2;
                mk0 mk0Var = ((aq9) obj).y;
                if (mk0Var != null && mk0Var.c > 0 && mk0Var.d == 0 && !mk0Var.e) {
                    paint4.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), hl.O(4.3f) / 2.0f, paint4);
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
                if (View.MeasureSpec.getSize(i) > hl.M(260.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(320.0f), 1073741824), i2);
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
                super.setTextColor(xrb.p1(0.2f, i));
                ((dd6) this.c).g(xrb.p1(0.03f, i), xrb.p1(0.175f, i), xrb.p1(0.2f, i), xrb.p1(0.45f, i));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    public t8(nr8 nr8Var, Context context) {
        super(context);
        this.c = nr8Var;
        this.b = new Paint[nr8Var.f.length];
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

    public t8(aq9 aq9Var, Context context) {
        super(context);
        this.c = aq9Var;
        this.b = new Paint(1);
    }

    public t8(cz2 cz2Var, Context context) {
        super(context);
        this.c = cz2Var;
        this.b = new Paint(1);
    }

    public t8(ho2 ho2Var, Context context) {
        super(context);
        this.c = ho2Var;
        this.b = new Paint(1);
    }

    public t8(bu5 bu5Var, Context context) {
        super(context);
        this.c = bu5Var;
        he1 he1Var = new he1();
        this.b = he1Var;
        he1Var.k = false;
        he1Var.m = 2.0f;
    }

    public t8(u8 u8Var, Context context) {
        super(context);
        this.c = u8Var;
        he1 he1Var = new he1();
        this.b = he1Var;
        he1Var.k = false;
        he1Var.m = 2.0f;
    }

    public t8(gr0 gr0Var, Context context) {
        super(context);
        this.c = gr0Var;
        this.b = new Paint(1);
    }

    public t8(Context context) {
        super(context);
        l86 l86Var = new l86(true);
        this.b = l86Var;
        dd6 dd6Var = new dd6();
        this.c = dd6Var;
        dd6Var.l(l86Var);
        dd6Var.u = 0.65f;
        dd6Var.j(4.0f);
        setBackground(dd6Var);
    }

    public t8(Context context, trb trbVar) {
        super(context);
        this.c = trbVar;
        this.b = new Paint(1);
    }

    public t8(q66 q66Var, Context context) {
        super(context);
        this.c = q66Var;
        this.b = new Paint(1);
    }

    public t8(s12 s12Var, Context context) {
        super(context);
        this.c = s12Var;
        this.b = new Paint(1);
    }
}
