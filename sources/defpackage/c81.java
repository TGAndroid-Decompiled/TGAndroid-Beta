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
public final class c81 extends FrameLayout implements b94 {
    public final byte a = 9;
    public Object b;
    public Object c;
    public Object d;

    public c81(kqb kqbVar, Context context, boolean z) {
        super(context);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(23.0f));
        addView(de0Var, que.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new un2(context, kqbVar), que.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        km8.v(textView, 1, 16.0f);
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, que.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.z6, kqbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, que.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    public final void a(TextView textView, boolean z) {
        float f;
        c94 c94Var = (c94) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + gl.M(32.0f);
        if (z && c94Var.f > 0.0f) {
            c94Var.a(M);
            return;
        }
        c94Var.c(M);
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
                pd5 pd5Var = (pd5) this.c;
                paint.setColor(pd5Var.getThemedColor(pqb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                pd5Var.l0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                oo8 oo8Var = (oo8) this.c;
                float width = ((getWidth() - (gl.O(5.0f) * 2.0f)) - gl.O((oo8Var.b - 1) << 1)) / oo8Var.b;
                float O = gl.O(5.0f);
                for (int i3 = 0; i3 < oo8Var.b; i3++) {
                    rectF2.set(O, gl.O(8.0f), O + width, gl.O(10.0f));
                    if (i3 < oo8Var.b - 1) {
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
                b4c b4cVar = (b4c) this.d;
                gn gnVar = b4cVar.f;
                float i4 = gnVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float S1 = gl.S1(0.5f, 1.0f, i4) * b4cVar.M;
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
                    rmVar.setColor(pqb.p1(i4, rmVar.b.a(pqb.v0(b4cVar.G, rmVar.a), false)));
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
                k25 k25Var = (k25) this.b;
                k25 k25Var2 = (k25) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                go2 go2Var = (go2) this.d;
                if (view == go2Var.e) {
                    int i = pqb.a7;
                    k25Var.b(go2Var.getThemedColor(i));
                    k25Var.setBounds(0, 0, getWidth(), gl.m);
                    k25Var.draw(canvas);
                    float R0 = gl.R0(gl.n);
                    if (R0 > 0.0f) {
                        k25Var2.setAlpha((int) (R0 * 255.0f));
                        k25Var2.b(go2Var.getThemedColor(i));
                        k25Var2.setBounds(0, getHeight() - gl.n, getWidth(), getHeight());
                        k25Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((w1b) this.d).e > 1) {
                    paint.setColor(pqb.v0(pqb.d6, (kqb) this.c));
                    RectF rectF = gl.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-gl.M(1.66f), -gl.M(1.66f));
                    canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                yab yabVar = ((abb) this.d).f;
                if (view == yabVar) {
                    canvas.save();
                    canvas.translate(((lm) this.b).e(false, view.getX()), ((lm) this.c).e(false, view.getY()));
                    yabVar.a(canvas);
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
                float min = Math.min(((c94) this.c).f, getWidth() - gl.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (gl.M(38.0f) / 2.0f), width + f, (gl.M(38.0f) / 2.0f) + height);
                int M = gl.M(6.0f);
                jl0 jl0Var = (jl0) this.b;
                jl0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                jl0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(pqb.w0(null, pqb.p7, false));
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
    public final void t(int i, float f, float f2, c94 c94Var) {
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                if (((b4c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }

    public c81(Context context) {
        super(context);
    }

    public c81(oo8 oo8Var, Context context) {
        super(context);
        this.c = oo8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public c81(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public c81(abb abbVar, Context context) {
        super(context);
        this.d = abbVar;
        t43 t43Var = t43.h;
        this.b = new lm(this, 0L, 350L, t43Var);
        this.c = new lm(this, 0L, 350L, t43Var);
    }

    public c81(go2 go2Var, Context context) {
        super(context);
        this.d = go2Var;
        this.b = new k25(2);
        this.c = new k25(8);
    }

    public c81(u4b u4bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        nrb.s(imageView, pqb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, que.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(gl.o());
        nrb.X(textView, pqb.G6, u4bVar.J0);
        textView.setTextSize(1, 14.0f);
        addView(textView, que.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        nrb.X(textView2, pqb.y6, u4bVar.J0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, que.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public c81(l66 l66Var, Context context) {
        super(context);
        this.d = l66Var;
        j66 j66Var = new j66(this, context);
        this.c = j66Var;
        LinearLayout j = ck9.j(context, 0);
        addView(j, que.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        j.addView(j66Var, que.o(-2, -1));
        j.addView(textView, que.r(-2, -2, 16));
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        j66Var.a(false);
    }

    public c81(l81 l81Var, Context context) {
        super(context);
        kqb kqbVar;
        this.c = new c94(0, this, t43.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        jl0 c = l81Var.getBaseSimpleGlass().c.c(this, null, false);
        kqbVar = ((e) l81Var).resourceProvider;
        c.q(awd.l(kqbVar));
        c.r(gl.M(6.0f));
        c.s(gl.M(19.0f));
        this.b = c;
    }

    public c81(pd5 pd5Var, Context context) {
        super(context);
        this.c = pd5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public c81(b4c b4cVar, Context context, kqb kqbVar) {
        super(context);
        this.d = b4cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new rm(this, kqbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        b4cVar.f.setCallback(this);
    }

    public c81(w1b w1bVar, Context context, kqb kqbVar) {
        super(context);
        this.d = w1bVar;
        this.c = kqbVar;
        this.b = new Paint(1);
    }
}
