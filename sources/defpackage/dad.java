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
public final class dad extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public final RectF K;
    public boolean L;
    public String M;
    public final TextPaint N;
    public final z6c a;
    public final i02 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final jp n;
    public final mv8 r;
    public LinearGradient s;
    public final Matrix w;
    public final io x;
    public final io y;

    public dad(Context context, z6c z6cVar, i02 i02Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        k93 k93Var = k93.h;
        this.x = new io(this, 0L, 420L, k93Var);
        this.y = new io(this, 0L, 200L, k93Var);
        this.I = -1.0f;
        this.J = 1.0f;
        this.K = new RectF();
        this.M = "0:01";
        this.N = new TextPaint(1);
        this.a = z6cVar;
        this.b = i02Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        jp jpVar = new jp(false, false, false);
        this.n = jpVar;
        jpVar.n(0.35f, 260L, k93Var);
        jpVar.setCallback(this);
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.r1("fonts/rmedium.ttf"));
        jpVar.N = cn.q.x;
        mv8 mv8Var = new mv8(10);
        this.r = mv8Var;
        mv8Var.f = this;
        mv8Var.setCallback(this);
        mv8Var.h = 260.0f;
        textPaint.setTextSize(cn.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, xwa.S0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(268435456);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(cn.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, eff.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int u0 = d7c.u0(d7c.Je, z6cVar);
        int i = d7c.Fe;
        n7Var.setTextColor(d7c.u0(i, z6cVar));
        n7Var.setHintTextColor(d7c.u0(d7c.Ge, z6cVar));
        n7Var.setCursorColor(u0);
        n7Var.setHandlesColor(u0);
        n7Var.setHighlightColor(d7c.q1(0.25f, u0));
        textPaint.setColor(d7c.q1(0.5f, d7c.u0(i, z6cVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(cn.M(44.0f));
    }

    public final float a() {
        i02 i02Var = this.b;
        if (i02Var != null) {
            ChatActivityEnterView chatActivityEnterView = i02Var.a;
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
        RectF rectF = cn.P;
        rectF.set(this.K);
        rectF.inset(-cn.M(6.0f), -cn.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.M = cn.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setTypeface(cn.r1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        pm9 pm9Var;
        int i = d7c.Je;
        z6c z6cVar = this.a;
        int u0 = d7c.u0(i, z6cVar);
        io ioVar = this.x;
        ioVar.getClass();
        float f2 = ioVar.f(false, 0.0f);
        float a = a();
        float e = this.y.e(this.L);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        if (n7Var.getVisibility() == 0) {
            M = cn.M(11.0f) + n7Var.getBottom();
        } else {
            M = cn.M(44.0f);
        }
        if (M > cn.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - cn.M(44.0f)) / (M - cn.M(44.0f))));
        } else {
            f = 1.0f;
        }
        boolean z2 = this.H;
        float f3 = this.J;
        if (z2) {
            f3 *= f3 * f3;
        }
        n7Var.setAlpha(Math.min(f2, f * f) * f3);
        String str = this.M;
        Paint paint = this.N;
        float measureText = paint.measureText(str) + cn.M(36.0f);
        float M2 = cn.M(8.0f);
        float M3 = cn.M(26.0f) / 2.0f;
        float V1 = cn.V1(cn.M(22.0f), cn.M(8.0f) + M3, f2) + a;
        float f4 = measureText + M2;
        RectF rectF = this.K;
        rectF.set(M2, V1 - M3, f4, V1 + M3);
        float V12 = (1.0f - (e * 0.06f)) * cn.V1(0.7f, 1.0f, this.J);
        canvas.save();
        canvas.scale(V12, V12, rectF.left, rectF.centerY());
        boolean z3 = this.H;
        float f5 = this.J;
        if (z3) {
            f5 *= f5;
        }
        int q1 = d7c.q1(0.12f * f5, u0);
        Paint paint2 = this.d;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = cn.M(10.0f);
        i02 i02Var = this.b;
        if (i02Var != null && (pm9Var = i02Var.a.l1) != null && pm9Var.g()) {
            z = true;
        } else {
            z = false;
        }
        mv8 mv8Var = this.r;
        mv8Var.a(z, true);
        mv8Var.a.setColor(u0);
        mv8Var.g = (int) (f5 * 255.0f);
        float f6 = M4 / 2.0f;
        mv8Var.setBounds((int) (rectF.left + cn.M(10.0f)), (int) (V1 - f6), ((int) (rectF.left + cn.M(10.0f))) + M4, (int) (f6 + V1));
        mv8Var.draw(canvas);
        paint.setColor(d7c.q1(f5, u0));
        canvas.drawText(this.M, rectF.left + cn.M(26.0f), V1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f7 = (1.0f - f2) * this.J;
        if (f7 > 0.0f) {
            float M5 = f4 + cn.M(12.0f);
            float width = getWidth() - cn.M(12.0f);
            float f8 = (-cn.M(6.0f)) * f2;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f7));
            int i2 = d7c.Fe;
            paint3.setColor(d7c.q1(0.5f * f7, d7c.u0(i2, z6cVar)));
            canvas.drawText("Transcribing…", M5, cn.M(19.0f) + a + f8, paint3);
            float M6 = a + cn.M(28.0f) + f8;
            int u02 = d7c.u0(i2, z6cVar);
            int q12 = d7c.q1(0.08f * f7, u02);
            Paint paint4 = this.e;
            paint4.setColor(q12);
            RectF rectF2 = cn.P;
            rectF2.set(M5, M6, width, cn.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, cn.M(3.0f), cn.M(3.0f), paint4);
            float f9 = width - M5;
            if (f9 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cn.M(90.0f), 0.0f, new int[]{0, d7c.q1(0.14f, u02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f9 + cn.M(90.0f);
                k93 k93Var = k93.j;
                Matrix matrix = this.w;
                matrix.setTranslate((k93Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - cn.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f7 * 255.0f));
                canvas.drawRoundRect(rectF2, cn.M(3.0f), cn.M(3.0f), paint5);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    public String getText() {
        n7 n7Var = this.c;
        if (n7Var.getText() == null) {
            return "";
        }
        return n7Var.getText().toString();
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
        setMeasuredDimension(getMeasuredWidth(), cn.M(44.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i02 i02Var;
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
            if (actionMasked == 1 && (i02Var = this.b) != null) {
                ChatActivityEnterView chatActivityEnterView = i02Var.a;
                pm9 pm9Var = chatActivityEnterView.l1;
                if (pm9Var != null) {
                    pm9Var.setPlaying(!pm9Var.g());
                }
                dad dadVar = chatActivityEnterView.V1;
                if (dadVar != null) {
                    dadVar.invalidate();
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
