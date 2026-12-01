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
public final class o81 extends FrameLayout implements z94 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public o81(ysb ysbVar, Context context, boolean z) {
        super(context);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        addView(ne0Var, uxe.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new no2(context, ysbVar), uxe.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        yo8.v(textView, 1, 16.0f);
        aub.X(textView, ctb.j5, ysbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, uxe.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        aub.X(textView2, ctb.z6, ysbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, uxe.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    public final void a(TextView textView, boolean z) {
        float f;
        aa4 aa4Var = (aa4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + gl.M(32.0f);
        if (z && aa4Var.f > 0.0f) {
            aa4Var.a(M);
            return;
        }
        aa4Var.c(M);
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
                sf5 sf5Var = (sf5) this.c;
                paint.setColor(sf5Var.getThemedColor(ctb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                sf5Var.m0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                ar8 ar8Var = (ar8) this.c;
                float width = ((getWidth() - (gl.O(5.0f) * 2.0f)) - gl.O((ar8Var.b - 1) << 1)) / ar8Var.b;
                float O = gl.O(5.0f);
                for (int i3 = 0; i3 < ar8Var.b; i3++) {
                    rectF2.set(O, gl.O(8.0f), O + width, gl.O(10.0f));
                    if (i3 < ar8Var.b - 1) {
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
                n6c n6cVar = (n6c) this.d;
                gn gnVar = n6cVar.f;
                float i4 = gnVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float S1 = gl.S1(0.5f, 1.0f, i4) * n6cVar.M;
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
                    rmVar.setColor(ctb.p1(i4, rmVar.b.a(ctb.v0(n6cVar.G, rmVar.a), false)));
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
                d45 d45Var = (d45) this.b;
                d45 d45Var2 = (d45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                ap2 ap2Var = (ap2) this.d;
                if (view == ap2Var.e) {
                    int i = ctb.a7;
                    d45Var.b(ap2Var.getThemedColor(i));
                    d45Var.setBounds(0, 0, getWidth(), gl.m);
                    d45Var.draw(canvas);
                    float R0 = gl.R0(gl.n);
                    if (R0 > 0.0f) {
                        d45Var2.setAlpha((int) (R0 * 255.0f));
                        d45Var2.b(ap2Var.getThemedColor(i));
                        d45Var2.setBounds(0, getHeight() - gl.n, getWidth(), getHeight());
                        d45Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((g4b) this.d).e > 1) {
                    paint.setColor(ctb.v0(ctb.d6, (ysb) this.c));
                    RectF rectF = gl.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-gl.M(1.66f), -gl.M(1.66f));
                    canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                jdb jdbVar = ((ldb) this.d).f;
                if (view == jdbVar) {
                    canvas.save();
                    canvas.translate(((lm) this.b).e(false, view.getX()), ((lm) this.c).e(false, view.getY()));
                    jdbVar.a(canvas);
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
                float min = Math.min(((aa4) this.c).f, getWidth() - gl.M(24.0f));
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
                paint.setColor(ctb.w0(null, ctb.p7, false));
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
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                if (((n6c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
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

    public o81(ar8 ar8Var, Context context) {
        super(context);
        this.c = ar8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public o81(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public o81(ldb ldbVar, Context context) {
        super(context);
        this.d = ldbVar;
        q53 q53Var = q53.h;
        this.b = new lm(this, 0L, 350L, q53Var);
        this.c = new lm(this, 0L, 350L, q53Var);
    }

    public o81(ap2 ap2Var, Context context) {
        super(context);
        this.d = ap2Var;
        this.b = new d45(2);
        this.c = new d45(8);
    }

    public o81(f7b f7bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        aub.s(imageView, ctb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, uxe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(gl.o());
        aub.X(textView, ctb.G6, f7bVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, uxe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        aub.X(textView2, ctb.y6, f7bVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, uxe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public o81(m86 m86Var, Context context) {
        super(context);
        this.d = m86Var;
        k86 k86Var = new k86(this, context);
        this.c = k86Var;
        LinearLayout i = mm9.i(context, 0);
        addView(i, uxe.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        i.addView(k86Var, uxe.o(-2, -1));
        i.addView(textView, uxe.r(-2, -2, 16));
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        k86Var.a(false);
    }

    public o81(x81 x81Var, Context context) {
        super(context);
        ysb ysbVar;
        this.c = new aa4(0, this, q53.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        ul0 c = x81Var.getBaseSimpleGlass().c.c(this, null, false);
        ysbVar = ((e) x81Var).resourceProvider;
        c.q(hzd.l(ysbVar));
        c.r(gl.M(6.0f));
        c.s(gl.M(19.0f));
        this.b = c;
    }

    public o81(sf5 sf5Var, Context context) {
        super(context);
        this.c = sf5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public o81(n6c n6cVar, Context context, ysb ysbVar) {
        super(context);
        this.d = n6cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new rm(this, ysbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        n6cVar.f.setCallback(this);
    }

    public o81(g4b g4bVar, Context context, ysb ysbVar) {
        super(context);
        this.d = g4bVar;
        this.c = ysbVar;
        this.b = new Paint(1);
    }
}
