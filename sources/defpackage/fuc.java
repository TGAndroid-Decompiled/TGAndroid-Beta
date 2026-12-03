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
public final class fuc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final stb a;
    public final jy1 b;
    public final l7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final un n;
    public final sk8 r;
    public LinearGradient s;
    public final Matrix w;
    public final um x;
    public final um y;

    public fuc(Context context, stb stbVar, jy1 jy1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        k63 k63Var = k63.h;
        this.x = new um(this, 0L, 420L, k63Var);
        this.y = new um(this, 0L, 200L, k63Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = stbVar;
        this.b = jy1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        un unVar = new un(false, false, false);
        this.n = unVar;
        unVar.n(0.35f, 260L, k63Var);
        unVar.setCallback(this);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.p1("fonts/rmedium.ttf"));
        unVar.N = pl.q.x;
        sk8 sk8Var = new sk8(10);
        this.r = sk8Var;
        sk8Var.f = this;
        sk8Var.setCallback(this);
        sk8Var.h = 260.0f;
        textPaint.setTextSize(pl.M(15.0f));
        l7 l7Var = new l7((byte) 11, context, this);
        this.c = l7Var;
        l7Var.setBackground(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setTextSize(1, mka.R0);
        l7Var.setMaxLines(6);
        l7Var.setGravity(51);
        l7Var.setImeOptions(268435456);
        l7Var.setInputType(147457);
        l7Var.setCursorSize(pl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setHint("Nothing recognised — type here");
        l7Var.setVisibility(8);
        l7Var.setAlpha(0.0f);
        addView(l7Var, sye.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int v0 = wtb.v0(wtb.Pe, stbVar);
        int i = wtb.Le;
        l7Var.setTextColor(wtb.v0(i, stbVar));
        l7Var.setHintTextColor(wtb.v0(wtb.Me, stbVar));
        l7Var.setCursorColor(v0);
        l7Var.setHandlesColor(v0);
        l7Var.setHighlightColor(wtb.p1(0.25f, v0));
        textPaint.setColor(wtb.p1(0.5f, wtb.v0(i, stbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(pl.M(44.0f));
    }

    public final float a() {
        jy1 jy1Var = this.b;
        if (jy1Var != null) {
            float d1 = jy1Var.a.d1(this);
            if (!Float.isNaN(d1)) {
                return d1;
            }
        }
        if (this.F <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.F;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = pl.P;
        rectF.set(this.H);
        rectF.inset(-pl.M(6.0f), -pl.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = pl.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setTypeface(pl.p1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        gb9 gb9Var;
        int i = wtb.Pe;
        stb stbVar = this.a;
        int v0 = wtb.v0(i, stbVar);
        um umVar = this.x;
        umVar.getClass();
        float e = umVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        l7 l7Var = this.c;
        l7Var.setTranslationY(a);
        if (l7Var.getVisibility() == 0) {
            M = pl.M(11.0f) + l7Var.getBottom();
        } else {
            M = pl.M(44.0f);
        }
        if (M > pl.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - pl.M(44.0f)) / (M - pl.M(44.0f))));
        } else {
            f = 1.0f;
        }
        boolean z2 = this.E;
        float f2 = this.G;
        if (z2) {
            f2 *= f2 * f2;
        }
        l7Var.setAlpha(Math.min(e, f * f) * f2);
        String str = this.J;
        Paint paint = this.K;
        float measureText = paint.measureText(str) + pl.M(36.0f);
        float M2 = pl.M(8.0f);
        float M3 = pl.M(26.0f) / 2.0f;
        float T1 = pl.T1(pl.M(22.0f), pl.M(8.0f) + M3, e) + a;
        float f3 = measureText + M2;
        RectF rectF = this.H;
        rectF.set(M2, T1 - M3, f3, T1 + M3);
        float T12 = (1.0f - (d * 0.06f)) * pl.T1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(T12, T12, rectF.left, rectF.centerY());
        boolean z3 = this.E;
        float f4 = this.G;
        if (z3) {
            f4 *= f4;
        }
        int p1 = wtb.p1(0.12f * f4, v0);
        Paint paint2 = this.d;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = pl.M(10.0f);
        jy1 jy1Var = this.b;
        if (jy1Var != null && (gb9Var = jy1Var.a.i1) != null && gb9Var.g()) {
            z = true;
        } else {
            z = false;
        }
        sk8 sk8Var = this.r;
        sk8Var.a(z, true);
        sk8Var.a.setColor(v0);
        sk8Var.g = (int) (f4 * 255.0f);
        float f5 = M4 / 2.0f;
        sk8Var.setBounds((int) (rectF.left + pl.M(10.0f)), (int) (T1 - f5), ((int) (rectF.left + pl.M(10.0f))) + M4, (int) (f5 + T1));
        sk8Var.draw(canvas);
        paint.setColor(wtb.p1(f4, v0));
        canvas.drawText(this.J, rectF.left + pl.M(26.0f), T1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float M5 = f3 + pl.M(12.0f);
            float width = getWidth() - pl.M(12.0f);
            float f7 = (-pl.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = wtb.Le;
            paint3.setColor(wtb.p1(0.5f * f6, wtb.v0(i2, stbVar)));
            canvas.drawText("Transcribing…", M5, pl.M(19.0f) + a + f7, paint3);
            float M6 = a + pl.M(28.0f) + f7;
            int v02 = wtb.v0(i2, stbVar);
            int p12 = wtb.p1(0.08f * f6, v02);
            Paint paint4 = this.e;
            paint4.setColor(p12);
            RectF rectF2 = pl.P;
            rectF2.set(M5, M6, width, pl.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, pl.M(3.0f), pl.M(3.0f), paint4);
            float f8 = width - M5;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pl.M(90.0f), 0.0f, new int[]{0, wtb.p1(0.14f, v02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f8 + pl.M(90.0f);
                k63 k63Var = k63.j;
                Matrix matrix = this.w;
                matrix.setTranslate((k63Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - pl.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, pl.M(3.0f), pl.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), pl.M(44.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jy1 jy1Var;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (!b(motionEvent)) {
                return false;
            }
            this.I = true;
            invalidate();
            return true;
        } else if ((actionMasked == 1 || actionMasked == 3) && this.I) {
            this.I = false;
            if (actionMasked == 1 && (jy1Var = this.b) != null) {
                ChatActivityEnterView chatActivityEnterView = jy1Var.a;
                gb9 gb9Var = chatActivityEnterView.i1;
                if (gb9Var != null) {
                    gb9Var.setPlaying(!gb9Var.g());
                }
                fuc fucVar = chatActivityEnterView.S1;
                if (fucVar != null) {
                    fucVar.invalidate();
                }
            }
            invalidate();
            return true;
        } else {
            return this.I;
        }
    }

    public void setCollapsing(boolean z) {
        if (this.E != z) {
            this.E = z;
            requestLayout();
        }
    }

    public void setModeProgress(float f) {
        this.G = f;
        invalidate();
    }

    public void setVisibleHeight(float f) {
        if (this.F != f) {
            this.F = f;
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
