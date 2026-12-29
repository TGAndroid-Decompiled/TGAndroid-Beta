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
public final class v91 extends FrameLayout implements lc4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public v91(ule uleVar, Context context, boolean z) {
        super(context);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, euh.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new hp2(context, uleVar), euh.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        nu8.w(textView, 1, 16.0f);
        ane.X(textView, yle.d5, uleVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, euh.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.t6, uleVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, euh.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        float f;
        mc4 mc4Var = (mc4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + nm.M(32.0f);
        if (z && mc4Var.f > 0.0f) {
            mc4Var.a(M);
            return;
        }
        mc4Var.c(M);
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
                lj5 lj5Var = (lj5) this.c;
                paint.setColor(lj5Var.getThemedColor(yle.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                lj5Var.v0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                qw8 qw8Var = (qw8) this.c;
                float width = ((getWidth() - (nm.O(5.0f) * 2.0f)) - nm.O((qw8Var.b - 1) << 1)) / qw8Var.b;
                float O = nm.O(5.0f);
                for (int i3 = 0; i3 < qw8Var.b; i3++) {
                    rectF2.set(O, nm.O(8.0f), O + width, nm.O(10.0f));
                    if (i3 < qw8Var.b - 1) {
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
                qze qzeVar = (qze) this.d;
                uo uoVar = qzeVar.f;
                float i4 = uoVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float V1 = nm.V1(0.5f, 1.0f, i4) * qzeVar.P;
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
                    eoVar.setColor(yle.q1(i4, eoVar.b.a(yle.u0(qzeVar.J, eoVar.a), false)));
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
                a95 a95Var = (a95) this.b;
                a95 a95Var2 = (a95) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                up2 up2Var = (up2) this.d;
                if (view == up2Var.e) {
                    int i = yle.U6;
                    a95Var.b(up2Var.getThemedColor(i));
                    a95Var.setBounds(0, 0, getWidth(), nm.m);
                    a95Var.draw(canvas);
                    float T0 = nm.T0(nm.n);
                    if (T0 > 0.0f) {
                        a95Var2.setAlpha((int) (T0 * 255.0f));
                        a95Var2.b(up2Var.getThemedColor(i));
                        a95Var2.setBounds(0, getHeight() - nm.n, getWidth(), getHeight());
                        a95Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((f9b) this.d).e > 1) {
                    paint.setColor(yle.u0(yle.X5, (ule) this.c));
                    RectF rectF = nm.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-nm.M(1.66f), -nm.M(1.66f));
                    canvas.drawRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                mib mibVar = ((oib) this.d).f;
                if (view == mibVar) {
                    canvas.save();
                    canvas.translate(((sn) this.b).f(false, view.getX()), ((sn) this.c).f(false, view.getY()));
                    mibVar.a(canvas);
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
                float min = Math.min(((mc4) this.c).f, getWidth() - nm.M(24.0f));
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
                paint.setColor(yle.v0(null, yle.j7, false));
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
                if (((qze) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void V(float f, int i) {
    }

    public v91(Context context) {
        super(context);
    }

    public v91(qw8 qw8Var, Context context) {
        super(context);
        this.c = qw8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public v91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public v91(oib oibVar, Context context) {
        super(context);
        this.d = oibVar;
        i63 i63Var = i63.h;
        this.b = new sn(this, 0L, 350L, i63Var);
        this.c = new sn(this, 0L, 350L, i63Var);
    }

    public v91(up2 up2Var, Context context) {
        super(context);
        this.d = up2Var;
        this.b = new a95(2);
        this.c = new a95(8);
    }

    public v91(zbb zbbVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ane.s(imageView, yle.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, euh.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(nm.o());
        ane.X(textView, yle.A6, zbbVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, euh.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        ane.X(textView2, yle.s6, zbbVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, euh.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public v91(ea1 ea1Var, Context context) {
        super(context);
        ule uleVar;
        this.c = new mc4(0, this, i63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        in0 c = ea1Var.getBaseSimpleGlass().c.c(this, null, false);
        uleVar = ((e) ea1Var).resourceProvider;
        c.q(awg.m(uleVar));
        c.r(nm.M(6.0f));
        c.s(nm.M(19.0f));
        this.b = c;
    }

    public v91(jc6 jc6Var, Context context) {
        super(context);
        this.d = jc6Var;
        hc6 hc6Var = new hc6(this, context);
        this.c = hc6Var;
        LinearLayout j = y69.j(context, 0);
        addView(j, euh.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        j.addView(hc6Var, euh.o(-2, -1));
        j.addView(textView, euh.r(-2, -2, 16));
        setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        hc6Var.a(false);
    }

    public v91(lj5 lj5Var, Context context) {
        super(context);
        this.c = lj5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public v91(qze qzeVar, Context context, ule uleVar) {
        super(context);
        this.d = qzeVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new eo(this, uleVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        qzeVar.f.setCallback(this);
    }

    public v91(f9b f9bVar, Context context, ule uleVar) {
        super(context);
        this.d = f9bVar;
        this.c = uleVar;
        this.b = new Paint(1);
    }
}
