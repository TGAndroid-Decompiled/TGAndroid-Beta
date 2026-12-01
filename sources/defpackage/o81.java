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
public final class o81 extends FrameLayout implements y94 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public o81(vsb vsbVar, Context context, boolean z) {
        super(context);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        addView(ne0Var, rxe.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new no2(context, vsbVar), rxe.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        vo8.v(textView, 1, 16.0f);
        xtb.X(textView, zsb.j5, vsbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, rxe.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        xtb.X(textView2, zsb.z6, vsbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, rxe.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    public final void a(TextView textView, boolean z) {
        float f;
        z94 z94Var = (z94) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + gl.M(32.0f);
        if (z && z94Var.f > 0.0f) {
            z94Var.a(M);
            return;
        }
        z94Var.c(M);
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
                rf5 rf5Var = (rf5) this.c;
                paint.setColor(rf5Var.getThemedColor(zsb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                rf5Var.m0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                xq8 xq8Var = (xq8) this.c;
                float width = ((getWidth() - (gl.O(5.0f) * 2.0f)) - gl.O((xq8Var.b - 1) << 1)) / xq8Var.b;
                float O = gl.O(5.0f);
                for (int i3 = 0; i3 < xq8Var.b; i3++) {
                    rectF2.set(O, gl.O(8.0f), O + width, gl.O(10.0f));
                    if (i3 < xq8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, gl.O(1.0f), gl.O(1.0f), paint2);
                    O += gl.O(2.0f) + width;
                }
                return;
            case 11:
                k6c k6cVar = (k6c) this.d;
                gn gnVar = k6cVar.f;
                float i4 = gnVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float S1 = gl.S1(0.5f, 1.0f, i4) * k6cVar.M;
                float M = gl.M(10.0f);
                float M2 = gl.M(8.33f);
                float width2 = (getWidth() / 2.0f) + gl.M(12.0f);
                float M3 = gl.M(12.0f);
                float max = Math.max(M2 + M2, gnVar.c() + gl.M(10.0f));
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
                    RectF rectF3 = gl.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - gl.M(1.33f), f5 - f, f6 + f2 + gl.M(1.33f), f5 + f);
                    gl.f3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(S1, S1, f2, f5);
                    RectF rectF4 = gl.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    rm rmVar = (rm) this.c;
                    rmVar.setColor(zsb.p1(i4, rmVar.b.a(zsb.v0(k6cVar.G, rmVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, rmVar);
                    gnVar.p(rectF4);
                    gnVar.C = (int) (i4 * 255.0f);
                    gnVar.draw(canvas2);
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
                c45 c45Var = (c45) this.b;
                c45 c45Var2 = (c45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                ap2 ap2Var = (ap2) this.d;
                if (view == ap2Var.e) {
                    int i = zsb.a7;
                    c45Var.b(ap2Var.getThemedColor(i));
                    c45Var.setBounds(0, 0, getWidth(), gl.m);
                    c45Var.draw(canvas);
                    float R0 = gl.R0(gl.n);
                    if (R0 > 0.0f) {
                        c45Var2.setAlpha((int) (R0 * 255.0f));
                        c45Var2.b(ap2Var.getThemedColor(i));
                        c45Var2.setBounds(0, getHeight() - gl.n, getWidth(), getHeight());
                        c45Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((d4b) this.d).e > 1) {
                    paint.setColor(zsb.v0(zsb.d6, (vsb) this.c));
                    RectF rectF = gl.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-gl.M(1.66f), -gl.M(1.66f));
                    canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                gdb gdbVar = ((idb) this.d).f;
                if (view == gdbVar) {
                    canvas.save();
                    canvas.translate(((lm) this.b).e(false, view.getX()), ((lm) this.c).e(false, view.getY()));
                    gdbVar.a(canvas);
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
                float min = Math.min(((z94) this.c).f, getWidth() - gl.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (gl.M(38.0f) / 2.0f), width + f, (gl.M(38.0f) / 2.0f) + height);
                int M = gl.M(6.0f);
                ul0 ul0Var = (ul0) this.b;
                ul0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                ul0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(zsb.w0(null, zsb.p7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - gl.M(8.0f), gl.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-gl.M(6.0f), -gl.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + gl.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - gl.O(2.0f), textPaint);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                if (((k6c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void D(float f, int i) {
    }

    public o81(Context context) {
        super(context);
    }

    public o81(xq8 xq8Var, Context context) {
        super(context);
        this.c = xq8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public o81(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public o81(idb idbVar, Context context) {
        super(context);
        this.d = idbVar;
        q53 q53Var = q53.h;
        this.b = new lm(this, 0L, 350L, q53Var);
        this.c = new lm(this, 0L, 350L, q53Var);
    }

    public o81(ap2 ap2Var, Context context) {
        super(context);
        this.d = ap2Var;
        this.b = new c45(2);
        this.c = new c45(8);
    }

    public o81(c7b c7bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        xtb.s(imageView, zsb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rxe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(gl.o());
        xtb.X(textView, zsb.G6, c7bVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, rxe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        xtb.X(textView2, zsb.y6, c7bVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, rxe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public o81(l86 l86Var, Context context) {
        super(context);
        this.d = l86Var;
        j86 j86Var = new j86(this, context);
        this.c = j86Var;
        LinearLayout i = jm9.i(context, 0);
        addView(i, rxe.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        i.addView(j86Var, rxe.o(-2, -1));
        i.addView(textView, rxe.r(-2, -2, 16));
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        j86Var.a(false);
    }

    public o81(x81 x81Var, Context context) {
        super(context);
        vsb vsbVar;
        this.c = new z94(0, this, q53.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        ul0 c = x81Var.getBaseSimpleGlass().c.c(this, null, false);
        vsbVar = ((e) x81Var).resourceProvider;
        c.q(ezd.l(vsbVar));
        c.r(gl.M(6.0f));
        c.s(gl.M(19.0f));
        this.b = c;
    }

    public o81(rf5 rf5Var, Context context) {
        super(context);
        this.c = rf5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public o81(k6c k6cVar, Context context, vsb vsbVar) {
        super(context);
        this.d = k6cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new rm(this, vsbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        k6cVar.f.setCallback(this);
    }

    public o81(d4b d4bVar, Context context, vsb vsbVar) {
        super(context);
        this.d = d4bVar;
        this.c = vsbVar;
        this.b = new Paint(1);
    }
}
