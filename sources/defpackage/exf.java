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
public final class exf extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public final RectF K;
    public boolean L;
    public String M;
    public final TextPaint N;
    public final wue a;
    public final ix1 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final wo n;
    public final vk8 r;
    public LinearGradient s;
    public final Matrix w;
    public final un x;
    public final un y;

    public exf(Context context, wue wueVar, ix1 ix1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        t43 t43Var = t43.h;
        this.x = new un(this, 0L, 420L, t43Var);
        this.y = new un(this, 0L, 200L, t43Var);
        this.I = -1.0f;
        this.J = 1.0f;
        this.K = new RectF();
        this.M = "0:01";
        this.N = new TextPaint(1);
        this.a = wueVar;
        this.b = ix1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        wo woVar = new wo(false, false, false);
        this.n = woVar;
        woVar.n(0.35f, 260L, t43Var);
        woVar.setCallback(this);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.r1("fonts/rmedium.ttf"));
        woVar.N = pm.q.x;
        vk8 vk8Var = new vk8(10);
        this.r = vk8Var;
        vk8Var.f = this;
        vk8Var.setCallback(this);
        vk8Var.h = 260.0f;
        textPaint.setTextSize(pm.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, oia.S0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(268435456);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(pm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, g2i.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int u0 = ave.u0(ave.Je, wueVar);
        int i = ave.Fe;
        n7Var.setTextColor(ave.u0(i, wueVar));
        n7Var.setHintTextColor(ave.u0(ave.Ge, wueVar));
        n7Var.setCursorColor(u0);
        n7Var.setHandlesColor(u0);
        n7Var.setHighlightColor(ave.q1(0.25f, u0));
        textPaint.setColor(ave.q1(0.5f, ave.u0(i, wueVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(pm.M(44.0f));
    }

    public final float a() {
        ix1 ix1Var = this.b;
        if (ix1Var != null) {
            ChatActivityEnterView chatActivityEnterView = ix1Var.a;
            float f = ChatActivityEnterView.s9;
            float l1 = chatActivityEnterView.l1(this);
            if (!Float.isNaN(l1)) {
                return l1;
            }
        }
        if (this.I <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.I;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = pm.P;
        rectF.set(this.K);
        rectF.inset(-pm.M(6.0f), -pm.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.M = pm.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setTypeface(pm.r1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        ma9 ma9Var;
        int i = ave.Je;
        wue wueVar = this.a;
        int u0 = ave.u0(i, wueVar);
        un unVar = this.x;
        unVar.getClass();
        float f2 = unVar.f(false, 0.0f);
        float a = a();
        float e = this.y.e(this.L);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        if (n7Var.getVisibility() == 0) {
            M = pm.M(11.0f) + n7Var.getBottom();
        } else {
            M = pm.M(44.0f);
        }
        if (M > pm.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - pm.M(44.0f)) / (M - pm.M(44.0f))));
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
        float measureText = paint.measureText(str) + pm.M(36.0f);
        float M2 = pm.M(8.0f);
        float M3 = pm.M(26.0f) / 2.0f;
        float V1 = pm.V1(pm.M(22.0f), pm.M(8.0f) + M3, f2) + a;
        float f4 = measureText + M2;
        RectF rectF = this.K;
        rectF.set(M2, V1 - M3, f4, V1 + M3);
        float V12 = (1.0f - (e * 0.06f)) * pm.V1(0.7f, 1.0f, this.J);
        canvas.save();
        canvas.scale(V12, V12, rectF.left, rectF.centerY());
        boolean z3 = this.H;
        float f5 = this.J;
        if (z3) {
            f5 *= f5;
        }
        int q1 = ave.q1(0.12f * f5, u0);
        Paint paint2 = this.d;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = pm.M(10.0f);
        ix1 ix1Var = this.b;
        if (ix1Var != null && (ma9Var = ix1Var.a.l1) != null && ma9Var.g()) {
            z = true;
        } else {
            z = false;
        }
        vk8 vk8Var = this.r;
        vk8Var.a(z, true);
        vk8Var.a.setColor(u0);
        vk8Var.g = (int) (f5 * 255.0f);
        float f6 = M4 / 2.0f;
        vk8Var.setBounds((int) (rectF.left + pm.M(10.0f)), (int) (V1 - f6), ((int) (rectF.left + pm.M(10.0f))) + M4, (int) (f6 + V1));
        vk8Var.draw(canvas);
        paint.setColor(ave.q1(f5, u0));
        canvas.drawText(this.M, rectF.left + pm.M(26.0f), V1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f7 = (1.0f - f2) * this.J;
        if (f7 > 0.0f) {
            float M5 = f4 + pm.M(12.0f);
            float width = getWidth() - pm.M(12.0f);
            float f8 = (-pm.M(6.0f)) * f2;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f7));
            int i2 = ave.Fe;
            paint3.setColor(ave.q1(0.5f * f7, ave.u0(i2, wueVar)));
            canvas.drawText("Transcribing…", M5, pm.M(19.0f) + a + f8, paint3);
            float M6 = a + pm.M(28.0f) + f8;
            int u02 = ave.u0(i2, wueVar);
            int q12 = ave.q1(0.08f * f7, u02);
            Paint paint4 = this.e;
            paint4.setColor(q12);
            RectF rectF2 = pm.P;
            rectF2.set(M5, M6, width, pm.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, pm.M(3.0f), pm.M(3.0f), paint4);
            float f9 = width - M5;
            if (f9 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pm.M(90.0f), 0.0f, new int[]{0, ave.q1(0.14f, u02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f9 + pm.M(90.0f);
                t43 t43Var = t43.j;
                Matrix matrix = this.w;
                matrix.setTranslate((t43Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - pm.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f7 * 255.0f));
                canvas.drawRoundRect(rectF2, pm.M(3.0f), pm.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), pm.M(44.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ix1 ix1Var;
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
            if (actionMasked == 1 && (ix1Var = this.b) != null) {
                ChatActivityEnterView chatActivityEnterView = ix1Var.a;
                ma9 ma9Var = chatActivityEnterView.l1;
                if (ma9Var != null) {
                    ma9Var.setPlaying(!ma9Var.g());
                }
                exf exfVar = chatActivityEnterView.V1;
                if (exfVar != null) {
                    exfVar.invalidate();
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
