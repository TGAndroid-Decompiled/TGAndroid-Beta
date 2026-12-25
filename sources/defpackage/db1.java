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
public final class db1 extends FrameLayout implements fg4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public db1(z6c z6cVar, Context context, boolean z) {
        super(context);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(23.0f));
        addView(yg0Var, eff.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new bs2(context, z6cVar), eff.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        k09.w(textView, 1, 16.0f);
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, eff.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, d7c.t6, z6cVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, eff.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    public final void a(TextView textView, boolean z) {
        float f;
        gg4 gg4Var = (gg4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + cn.M(32.0f);
        if (z && gg4Var.f > 0.0f) {
            gg4Var.a(M);
            return;
        }
        gg4Var.c(M);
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
                ap5 ap5Var = (ap5) this.c;
                paint.setColor(ap5Var.getThemedColor(d7c.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                ap5Var.v0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                o29 o29Var = (o29) this.c;
                float width = ((getWidth() - (cn.O(5.0f) * 2.0f)) - cn.O((o29Var.b - 1) << 1)) / o29Var.b;
                float O = cn.O(5.0f);
                for (int i3 = 0; i3 < o29Var.b; i3++) {
                    rectF2.set(O, cn.O(8.0f), O + width, cn.O(10.0f));
                    if (i3 < o29Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, cn.O(1.0f), cn.O(1.0f), paint2);
                    O += cn.O(2.0f) + width;
                }
                return;
            case 11:
                xkc xkcVar = (xkc) this.d;
                jp jpVar = xkcVar.f;
                float i4 = jpVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float V1 = cn.V1(0.5f, 1.0f, i4) * xkcVar.P;
                float M = cn.M(10.0f);
                float M2 = cn.M(8.33f);
                float width2 = (getWidth() / 2.0f) + cn.M(12.0f);
                float M3 = cn.M(12.0f);
                float max = Math.max(M2 + M2, jpVar.c() + cn.M(10.0f));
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
                    RectF rectF3 = cn.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - cn.M(1.33f), f5 - f, f6 + f2 + cn.M(1.33f), f5 + f);
                    cn.i3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(V1, V1, f2, f5);
                    RectF rectF4 = cn.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    to toVar = (to) this.c;
                    toVar.setColor(d7c.q1(i4, toVar.b.a(d7c.u0(xkcVar.J, toVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, toVar);
                    jpVar.p(rectF4);
                    jpVar.C = (int) (i4 * 255.0f);
                    jpVar.draw(canvas2);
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
                fd5 fd5Var = (fd5) this.b;
                fd5 fd5Var2 = (fd5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                os2 os2Var = (os2) this.d;
                if (view == os2Var.e) {
                    int i = d7c.U6;
                    fd5Var.b(os2Var.getThemedColor(i));
                    fd5Var.setBounds(0, 0, getWidth(), cn.m);
                    fd5Var.draw(canvas);
                    float T0 = cn.T0(cn.n);
                    if (T0 > 0.0f) {
                        fd5Var2.setAlpha((int) (T0 * 255.0f));
                        fd5Var2.b(os2Var.getThemedColor(i));
                        fd5Var2.setBounds(0, getHeight() - cn.n, getWidth(), getHeight());
                        fd5Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((yhb) this.d).e > 1) {
                    paint.setColor(d7c.u0(d7c.X5, (z6c) this.c));
                    RectF rectF = cn.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-cn.M(1.66f), -cn.M(1.66f));
                    canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                krb krbVar = ((mrb) this.d).f;
                if (view == krbVar) {
                    canvas.save();
                    canvas.translate(((io) this.b).f(false, view.getX()), ((io) this.c).f(false, view.getY()));
                    krbVar.a(canvas);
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
                float min = Math.min(((gg4) this.c).f, getWidth() - cn.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (cn.M(38.0f) / 2.0f), width + f, (cn.M(38.0f) / 2.0f) + height);
                int M = cn.M(6.0f);
                ho0 ho0Var = (ho0) this.b;
                ho0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                ho0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(d7c.v0(null, d7c.j7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - cn.M(8.0f), cn.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-cn.M(6.0f), -cn.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + cn.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - cn.O(2.0f), textPaint);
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
                if (((xkc) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        invalidate();
    }

    @Override
    public final void u0(float f, int i) {
    }

    public db1(Context context) {
        super(context);
    }

    public db1(o29 o29Var, Context context) {
        super(context);
        this.c = o29Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public db1(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public db1(mrb mrbVar, Context context) {
        super(context);
        this.d = mrbVar;
        k93 k93Var = k93.h;
        this.b = new io(this, 0L, 350L, k93Var);
        this.c = new io(this, 0L, 350L, k93Var);
    }

    public db1(os2 os2Var, Context context) {
        super(context);
        this.d = os2Var;
        this.b = new fd5(2);
        this.c = new fd5(8);
    }

    public db1(wkb wkbVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        f8c.s(imageView, d7c.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(cn.o());
        f8c.X(textView, d7c.A6, wkbVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, eff.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        f8c.X(textView2, d7c.s6, wkbVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, eff.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public db1(mb1 mb1Var, Context context) {
        super(context);
        z6c z6cVar;
        this.c = new gg4(0, this, k93.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        ho0 c = mb1Var.getBaseSimpleGlass().c.c(this, null, false);
        z6cVar = ((e) mb1Var).resourceProvider;
        c.q(che.m(z6cVar));
        c.r(cn.M(6.0f));
        c.s(cn.M(19.0f));
        this.b = c;
    }

    public db1(ni6 ni6Var, Context context) {
        super(context);
        this.d = ni6Var;
        li6 li6Var = new li6(this, context);
        this.c = li6Var;
        LinearLayout j = hd9.j(context, 0);
        addView(j, eff.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        j.addView(li6Var, eff.o(-2, -1));
        j.addView(textView, eff.r(-2, -2, 16));
        setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        li6Var.a(false);
    }

    public db1(ap5 ap5Var, Context context) {
        super(context);
        this.c = ap5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public db1(xkc xkcVar, Context context, z6c z6cVar) {
        super(context);
        this.d = xkcVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new to(this, z6cVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        xkcVar.f.setCallback(this);
    }

    public db1(yhb yhbVar, Context context, z6c z6cVar) {
        super(context);
        this.d = yhbVar;
        this.c = z6cVar;
        this.b = new Paint(1);
    }
}
