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
public final class c81 extends FrameLayout implements d94 {
    public final byte a = 8;
    public Object b;
    public Object c;
    public Object d;

    public c81(trb trbVar, Context context, boolean z) {
        super(context);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(23.0f));
        addView(de0Var, rwe.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new vn2(context, trbVar), rwe.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        tn8.v(textView, 1, 16.0f);
        vsb.X(textView, xrb.j5, trbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, rwe.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.z6, trbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, rwe.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        float f;
        e94 e94Var = (e94) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + hl.M(32.0f);
        if (z && e94Var.f > 0.0f) {
            e94Var.a(M);
            return;
        }
        e94Var.c(M);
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
                te5 te5Var = (te5) this.c;
                paint.setColor(te5Var.getThemedColor(xrb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                te5Var.m0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                wp8 wp8Var = (wp8) this.c;
                float width = ((getWidth() - (hl.O(5.0f) * 2.0f)) - hl.O((wp8Var.b - 1) << 1)) / wp8Var.b;
                float O = hl.O(5.0f);
                for (int i3 = 0; i3 < wp8Var.b; i3++) {
                    rectF2.set(O, hl.O(8.0f), O + width, hl.O(10.0f));
                    if (i3 < wp8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, hl.O(1.0f), hl.O(1.0f), paint2);
                    O += hl.O(2.0f) + width;
                }
                return;
            case 11:
                i5c i5cVar = (i5c) this.d;
                hn hnVar = i5cVar.f;
                float i4 = hnVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float S1 = hl.S1(0.5f, 1.0f, i4) * i5cVar.M;
                float M = hl.M(10.0f);
                float M2 = hl.M(8.33f);
                float width2 = (getWidth() / 2.0f) + hl.M(12.0f);
                float M3 = hl.M(12.0f);
                float max = Math.max(M2 + M2, hnVar.c() + hl.M(10.0f));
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
                    RectF rectF3 = hl.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - hl.M(1.33f), f5 - f, f6 + f2 + hl.M(1.33f), f5 + f);
                    hl.f3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(S1, S1, f2, f5);
                    RectF rectF4 = hl.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    sm smVar = (sm) this.c;
                    smVar.setColor(xrb.p1(i4, smVar.b.a(xrb.v0(i5cVar.G, smVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, smVar);
                    hnVar.p(rectF4);
                    hnVar.C = (int) (i4 * 255.0f);
                    hnVar.draw(canvas2);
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
                f35 f35Var = (f35) this.b;
                f35 f35Var2 = (f35) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                ho2 ho2Var = (ho2) this.d;
                if (view == ho2Var.e) {
                    int i = xrb.a7;
                    f35Var.b(ho2Var.getThemedColor(i));
                    f35Var.setBounds(0, 0, getWidth(), hl.m);
                    f35Var.draw(canvas);
                    float R0 = hl.R0(hl.n);
                    if (R0 > 0.0f) {
                        f35Var2.setAlpha((int) (R0 * 255.0f));
                        f35Var2.b(ho2Var.getThemedColor(i));
                        f35Var2.setBounds(0, getHeight() - hl.n, getWidth(), getHeight());
                        f35Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((c3b) this.d).e > 1) {
                    paint.setColor(xrb.v0(xrb.d6, (trb) this.c));
                    RectF rectF = hl.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-hl.M(1.66f), -hl.M(1.66f));
                    canvas.drawRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                gcb gcbVar = ((icb) this.d).f;
                if (view == gcbVar) {
                    canvas.save();
                    canvas.translate(((mm) this.b).e(false, view.getX()), ((mm) this.c).e(false, view.getY()));
                    gcbVar.a(canvas);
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
                float min = Math.min(((e94) this.c).f, getWidth() - hl.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (hl.M(38.0f) / 2.0f), width + f, (hl.M(38.0f) / 2.0f) + height);
                int M = hl.M(6.0f);
                jl0 jl0Var = (jl0) this.b;
                jl0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                jl0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(xrb.w0(null, xrb.p7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - hl.M(8.0f), hl.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-hl.M(6.0f), -hl.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + hl.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - hl.O(2.0f), textPaint);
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
                if (((i5c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void X(float f, int i) {
    }

    public c81(Context context) {
        super(context);
    }

    public c81(wp8 wp8Var, Context context) {
        super(context);
        this.c = wp8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public c81(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public c81(icb icbVar, Context context) {
        super(context);
        this.d = icbVar;
        v43 v43Var = v43.h;
        this.b = new mm(this, 0L, 350L, v43Var);
        this.c = new mm(this, 0L, 350L, v43Var);
    }

    public c81(ho2 ho2Var, Context context) {
        super(context);
        this.d = ho2Var;
        this.b = new f35(2);
        this.c = new f35(8);
    }

    public c81(a6b a6bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        vsb.s(imageView, xrb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rwe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(hl.o());
        vsb.X(textView, xrb.G6, a6bVar.J0);
        textView.setTextSize(1, 14.0f);
        addView(textView, rwe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        vsb.X(textView2, xrb.y6, a6bVar.J0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, rwe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public c81(p76 p76Var, Context context) {
        super(context);
        this.d = p76Var;
        n76 n76Var = new n76(this, context);
        this.c = n76Var;
        LinearLayout i = jl9.i(context, 0);
        addView(i, rwe.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        i.addView(n76Var, rwe.o(-2, -1));
        i.addView(textView, rwe.r(-2, -2, 16));
        setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        n76Var.a(false);
    }

    public c81(l81 l81Var, Context context) {
        super(context);
        trb trbVar;
        this.c = new e94(0, this, v43.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        jl0 c = l81Var.getBaseSimpleGlass().c.c(this, null, false);
        trbVar = ((e) l81Var).resourceProvider;
        c.q(cyd.l(trbVar));
        c.r(hl.M(6.0f));
        c.s(hl.M(19.0f));
        this.b = c;
    }

    public c81(te5 te5Var, Context context) {
        super(context);
        this.c = te5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public c81(i5c i5cVar, Context context, trb trbVar) {
        super(context);
        this.d = i5cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new sm(this, trbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        i5cVar.f.setCallback(this);
    }

    public c81(c3b c3bVar, Context context, trb trbVar) {
        super(context);
        this.d = c3bVar;
        this.c = trbVar;
        this.b = new Paint(1);
    }
}
