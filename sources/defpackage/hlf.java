package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hlf extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public final RectF K;
    public boolean L;
    public String M;
    public final TextPaint N;
    public final wie a;
    public final iy1 b;
    public final l7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final uo n;
    public final xn8 r;
    public LinearGradient s;
    public final Matrix w;
    public final sn x;
    public final sn y;

    public hlf(Context context, wie wieVar, iy1 iy1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        h63 h63Var = h63.h;
        this.x = new sn(this, 0L, 420L, h63Var);
        this.y = new sn(this, 0L, 200L, h63Var);
        this.I = -1.0f;
        this.J = 1.0f;
        this.K = new RectF();
        this.M = "0:01";
        this.N = new TextPaint(1);
        this.a = wieVar;
        this.b = iy1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        uo uoVar = new uo(false, false, false);
        this.n = uoVar;
        uoVar.n(0.35f, 260L, h63Var);
        uoVar.setCallback(this);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.r1("fonts/rmedium.ttf"));
        uoVar.N = nm.q.x;
        xn8 xn8Var = new xn8(10);
        this.r = xn8Var;
        xn8Var.f = this;
        xn8Var.setCallback(this);
        xn8Var.h = 260.0f;
        textPaint.setTextSize(nm.M(15.0f));
        l7 l7Var = new l7((byte) 11, context, this);
        this.c = l7Var;
        l7Var.setBackground(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setTextSize(1, fna.S0);
        l7Var.setMaxLines(6);
        l7Var.setGravity(51);
        l7Var.setImeOptions(268435456);
        l7Var.setInputType(147457);
        l7Var.setCursorSize(nm.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setHint("Nothing recognised — type here");
        l7Var.setVisibility(8);
        l7Var.setAlpha(0.0f);
        addView(l7Var, nqh.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int u0 = aje.u0(aje.Je, wieVar);
        int i = aje.Fe;
        l7Var.setTextColor(aje.u0(i, wieVar));
        l7Var.setHintTextColor(aje.u0(aje.Ge, wieVar));
        l7Var.setCursorColor(u0);
        l7Var.setHandlesColor(u0);
        l7Var.setHighlightColor(aje.q1(0.25f, u0));
        textPaint.setColor(aje.q1(0.5f, aje.u0(i, wieVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(nm.M(44.0f));
    }

    public final float a() {
        iy1 iy1Var = this.b;
        if (iy1Var != null) {
            ChatActivityEnterView chatActivityEnterView = iy1Var.a;
            float f = ChatActivityEnterView.s9;
            float k1 = chatActivityEnterView.k1(this);
            if (!Float.isNaN(k1)) {
                return k1;
            }
        }
        if (this.I <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.I;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = nm.P;
        rectF.set(this.K);
        rectF.inset(-nm.M(6.0f), -nm.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.M = nm.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setTypeface(nm.r1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        fe9 fe9Var;
        int i = aje.Je;
        wie wieVar = this.a;
        int u0 = aje.u0(i, wieVar);
        sn snVar = this.x;
        snVar.getClass();
        float f2 = snVar.f(false, 0.0f);
        float a = a();
        float e = this.y.e(this.L);
        l7 l7Var = this.c;
        l7Var.setTranslationY(a);
        if (l7Var.getVisibility() == 0) {
            M = nm.M(11.0f) + l7Var.getBottom();
        } else {
            M = nm.M(44.0f);
        }
        if (M > nm.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - nm.M(44.0f)) / (M - nm.M(44.0f))));
        } else {
            f = 1.0f;
        }
        boolean z2 = this.H;
        float f3 = this.J;
        if (z2) {
            f3 *= f3 * f3;
        }
        l7Var.setAlpha(Math.min(f2, f * f) * f3);
        String str = this.M;
        Paint paint = this.N;
        float measureText = paint.measureText(str) + nm.M(36.0f);
        float M2 = nm.M(8.0f);
        float M3 = nm.M(26.0f) / 2.0f;
        float V1 = nm.V1(nm.M(22.0f), nm.M(8.0f) + M3, f2) + a;
        float f4 = measureText + M2;
        RectF rectF = this.K;
        rectF.set(M2, V1 - M3, f4, V1 + M3);
        float V12 = (1.0f - (e * 0.06f)) * nm.V1(0.7f, 1.0f, this.J);
        canvas.save();
        canvas.scale(V12, V12, rectF.left, rectF.centerY());
        boolean z3 = this.H;
        float f5 = this.J;
        if (z3) {
            f5 *= f5;
        }
        int q1 = aje.q1(0.12f * f5, u0);
        Paint paint2 = this.d;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = nm.M(10.0f);
        iy1 iy1Var = this.b;
        if (iy1Var != null && (fe9Var = iy1Var.a.l1) != null && fe9Var.g()) {
            z = true;
        } else {
            z = false;
        }
        xn8 xn8Var = this.r;
        xn8Var.a(z, true);
        xn8Var.a.setColor(u0);
        xn8Var.g = (int) (f5 * 255.0f);
        float f6 = M4 / 2.0f;
        xn8Var.setBounds((int) (rectF.left + nm.M(10.0f)), (int) (V1 - f6), ((int) (rectF.left + nm.M(10.0f))) + M4, (int) (f6 + V1));
        xn8Var.draw(canvas);
        paint.setColor(aje.q1(f5, u0));
        canvas.drawText(this.M, rectF.left + nm.M(26.0f), V1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f7 = (1.0f - f2) * this.J;
        if (f7 > 0.0f) {
            float M5 = f4 + nm.M(12.0f);
            float width = getWidth() - nm.M(12.0f);
            float f8 = (-nm.M(6.0f)) * f2;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f7));
            int i2 = aje.Fe;
            paint3.setColor(aje.q1(0.5f * f7, aje.u0(i2, wieVar)));
            canvas.drawText("Transcribing…", M5, nm.M(19.0f) + a + f8, paint3);
            float M6 = a + nm.M(28.0f) + f8;
            int u02 = aje.u0(i2, wieVar);
            int q12 = aje.q1(0.08f * f7, u02);
            Paint paint4 = this.e;
            paint4.setColor(q12);
            RectF rectF2 = nm.P;
            rectF2.set(M5, M6, width, nm.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, nm.M(3.0f), nm.M(3.0f), paint4);
            float f9 = width - M5;
            if (f9 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, nm.M(90.0f), 0.0f, new int[]{0, aje.q1(0.14f, u02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f9 + nm.M(90.0f);
                h63 h63Var = h63.j;
                Matrix matrix = this.w;
                matrix.setTranslate((h63Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - nm.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f7 * 255.0f));
                canvas.drawRoundRect(rectF2, nm.M(3.0f), nm.M(3.0f), paint5);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    public String getText() {
        l7 l7Var = this.c;
        if (l7Var.getText() == null) {
            return "";
        }
        return l7Var.getText().toString();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && b(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c.setTranslationY(a());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), nm.M(44.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iy1 iy1Var;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (!b(motionEvent)) {
                return false;
            }
            this.L = true;
            invalidate();
            return true;
        } else if ((actionMasked == 1 || actionMasked == 3) && this.L) {
            this.L = false;
            if (actionMasked == 1 && (iy1Var = this.b) != null) {
                ChatActivityEnterView chatActivityEnterView = iy1Var.a;
                fe9 fe9Var = chatActivityEnterView.l1;
                if (fe9Var != null) {
                    fe9Var.setPlaying(!fe9Var.g());
                }
                hlf hlfVar = chatActivityEnterView.V1;
                if (hlfVar != null) {
                    hlfVar.invalidate();
                }
            }
            invalidate();
            return true;
        } else {
            return this.L;
        }
    }

    public void setCollapsing(boolean z) {
        if (this.H != z) {
            this.H = z;
            requestLayout();
        }
    }

    public void setModeProgress(float f) {
        this.J = f;
        invalidate();
    }

    public void setVisibleHeight(float f) {
        if (this.I != f) {
            this.I = f;
            this.c.setTranslationY(a());
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.n && drawable != this.r && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
