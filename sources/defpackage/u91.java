package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class u91 extends FrameLayout implements kc4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public u91(wie wieVar, Context context, boolean z) {
        super(context);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, nqh.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new gp2(context, wieVar), nqh.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        vs8.w(textView, 1, 16.0f);
        cke.X(textView, aje.d5, wieVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, nqh.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.t6, wieVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, nqh.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        float f;
        lc4 lc4Var = (lc4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + nm.M(32.0f);
        if (z && lc4Var.f > 0.0f) {
            lc4Var.a(M);
            return;
        }
        lc4Var.c(M);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        int i2;
        Canvas canvas2;
        float f4;
        float f5;
        switch (this.a) {
            case 3:
                Paint paint = (Paint) this.b;
                jj5 jj5Var = (jj5) this.c;
                paint.setColor(jj5Var.getThemedColor(aje.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                jj5Var.v0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                xu8 xu8Var = (xu8) this.c;
                float width = ((getWidth() - (nm.O(5.0f) * 2.0f)) - nm.O((xu8Var.b - 1) << 1)) / xu8Var.b;
                float O = nm.O(5.0f);
                for (int i3 = 0; i3 < xu8Var.b; i3++) {
                    rectF2.set(O, nm.O(8.0f), O + width, nm.O(10.0f));
                    if (i3 < xu8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, nm.O(1.0f), nm.O(1.0f), paint2);
                    O += nm.O(2.0f) + width;
                }
                return;
            case 11:
                mwe mweVar = (mwe) this.d;
                uo uoVar = mweVar.f;
                float i4 = uoVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float V1 = nm.V1(0.5f, 1.0f, i4) * mweVar.P;
                float M = nm.M(10.0f);
                float M2 = nm.M(8.33f);
                float width2 = (getWidth() / 2.0f) + nm.M(12.0f);
                float M3 = nm.M(12.0f);
                float max = Math.max(M2 + M2, uoVar.c() + nm.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M2;
                    i2 = i5;
                    f5 = M3;
                    f2 = width2;
                    f = M;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                } else {
                    f = M;
                    f2 = width2;
                    f3 = 2.0f;
                    i2 = i5;
                    canvas2 = canvas;
                    f4 = M2;
                    f5 = M3;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF3 = nm.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - nm.M(1.33f), f5 - f, f6 + f2 + nm.M(1.33f), f5 + f);
                    nm.j3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(V1, V1, f2, f5);
                    RectF rectF4 = nm.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    eo eoVar = (eo) this.c;
                    eoVar.setColor(aje.q1(i4, eoVar.b.a(aje.u0(mweVar.J, eoVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, eoVar);
                    uoVar.p(rectF4);
                    uoVar.C = (int) (i4 * 255.0f);
                    uoVar.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() == 0 && !((RectF) this.d).contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                z85 z85Var = (z85) this.b;
                z85 z85Var2 = (z85) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                tp2 tp2Var = (tp2) this.d;
                if (view == tp2Var.e) {
                    int i = aje.U6;
                    z85Var.b(tp2Var.getThemedColor(i));
                    z85Var.setBounds(0, 0, getWidth(), nm.m);
                    z85Var.draw(canvas);
                    float T0 = nm.T0(nm.n);
                    if (T0 > 0.0f) {
                        z85Var2.setAlpha((int) (T0 * 255.0f));
                        z85Var2.b(tp2Var.getThemedColor(i));
                        z85Var2.setBounds(0, getHeight() - nm.n, getWidth(), getHeight());
                        z85Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((m7b) this.d).e > 1) {
                    paint.setColor(aje.u0(aje.X5, (wie) this.c));
                    RectF rectF = nm.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-nm.M(1.66f), -nm.M(1.66f));
                    canvas.drawRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                rgb rgbVar = ((tgb) this.d).f;
                if (view == rgbVar) {
                    canvas.save();
                    canvas.translate(((sn) this.b).f(false, view.getX()), ((sn) this.c).f(false, view.getY()));
                    rgbVar.a(canvas);
                    canvas.restore();
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                float min = Math.min(((lc4) this.c).f, getWidth() - nm.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (nm.M(38.0f) / 2.0f), width + f, (nm.M(38.0f) / 2.0f) + height);
                int M = nm.M(6.0f);
                in0 in0Var = (in0) this.b;
                in0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                in0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(aje.v0(null, aje.j7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - nm.M(8.0f), nm.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-nm.M(6.0f), -nm.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + nm.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - nm.O(2.0f), textPaint);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                if (((mwe) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void a0(float f, int i) {
    }

    public u91(Context context) {
        super(context);
    }

    public u91(xu8 xu8Var, Context context) {
        super(context);
        this.c = xu8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public u91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public u91(tgb tgbVar, Context context) {
        super(context);
        this.d = tgbVar;
        h63 h63Var = h63.h;
        this.b = new sn(this, 0L, 350L, h63Var);
        this.c = new sn(this, 0L, 350L, h63Var);
    }

    public u91(tp2 tp2Var, Context context) {
        super(context);
        this.d = tp2Var;
        this.b = new z85(2);
        this.c = new z85(8);
    }

    public u91(gab gabVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        cke.s(imageView, aje.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, nqh.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(nm.o());
        cke.X(textView, aje.A6, gabVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, nqh.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        cke.X(textView2, aje.s6, gabVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, nqh.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public u91(da1 da1Var, Context context) {
        super(context);
        wie wieVar;
        this.c = new lc4(0, this, h63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        in0 c = da1Var.getBaseSimpleGlass().c.c(this, null, false);
        wieVar = ((e) da1Var).resourceProvider;
        c.q(ksg.m(wieVar));
        c.r(nm.M(6.0f));
        c.s(nm.M(19.0f));
        this.b = c;
    }

    public u91(fc6 fc6Var, Context context) {
        super(context);
        this.d = fc6Var;
        dc6 dc6Var = new dc6(this, context);
        this.c = dc6Var;
        LinearLayout j = g59.j(context, 0);
        addView(j, nqh.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        j.addView(dc6Var, nqh.o(-2, -1));
        j.addView(textView, nqh.r(-2, -2, 16));
        setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        dc6Var.a(false);
    }

    public u91(jj5 jj5Var, Context context) {
        super(context);
        this.c = jj5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public u91(mwe mweVar, Context context, wie wieVar) {
        super(context);
        this.d = mweVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new eo(this, wieVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        mweVar.f.setCallback(this);
    }

    public u91(m7b m7bVar, Context context, wie wieVar) {
        super(context);
        this.d = m7bVar;
        this.c = wieVar;
        this.b = new Paint(1);
    }
}
