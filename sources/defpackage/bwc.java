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
public final class bwc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final nvb a;
    public final ny1 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final zn n;
    public final gm8 r;
    public LinearGradient s;
    public final Matrix w;
    public final zm x;
    public final zm y;

    public bwc(Context context, nvb nvbVar, ny1 ny1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        n63 n63Var = n63.h;
        this.x = new zm(this, 0L, 420L, n63Var);
        this.y = new zm(this, 0L, 200L, n63Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = nvbVar;
        this.b = ny1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        zn znVar = new zn(false, false, false);
        this.n = znVar;
        znVar.n(0.35f, 260L, n63Var);
        znVar.setCallback(this);
        znVar.w(ul.M(14.0f));
        znVar.x(ul.p1("fonts/rmedium.ttf"));
        znVar.N = ul.q.x;
        gm8 gm8Var = new gm8(10);
        this.r = gm8Var;
        gm8Var.f = this;
        gm8Var.setCallback(this);
        gm8Var.h = 260.0f;
        textPaint.setTextSize(ul.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, fma.R0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(268435456);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(ul.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, n0f.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int w0 = svb.w0(svb.Pe, nvbVar);
        int i = svb.Le;
        n7Var.setTextColor(svb.w0(i, nvbVar));
        n7Var.setHintTextColor(svb.w0(svb.Me, nvbVar));
        n7Var.setCursorColor(w0);
        n7Var.setHandlesColor(w0);
        n7Var.setHighlightColor(svb.r1(0.25f, w0));
        textPaint.setColor(svb.r1(0.5f, svb.w0(i, nvbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(ul.M(44.0f));
    }

    public final float a() {
        ny1 ny1Var = this.b;
        if (ny1Var != null) {
            float d1 = ny1Var.a.d1(this);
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
        RectF rectF = ul.P;
        rectF.set(this.H);
        rectF.inset(-ul.M(6.0f), -ul.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = ul.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(ul.M(14.0f));
        textPaint.setTypeface(ul.p1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        wc9 wc9Var;
        int i = svb.Pe;
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        zm zmVar = this.x;
        zmVar.getClass();
        float e = zmVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        if (n7Var.getVisibility() == 0) {
            M = ul.M(11.0f) + n7Var.getBottom();
        } else {
            M = ul.M(44.0f);
        }
        if (M > ul.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - ul.M(44.0f)) / (M - ul.M(44.0f))));
        } else {
            f = 1.0f;
        }
        boolean z2 = this.E;
        float f2 = this.G;
        if (z2) {
            f2 *= f2 * f2;
        }
        n7Var.setAlpha(Math.min(e, f * f) * f2);
        String str = this.J;
        Paint paint = this.K;
        float measureText = paint.measureText(str) + ul.M(36.0f);
        float M2 = ul.M(8.0f);
        float M3 = ul.M(26.0f) / 2.0f;
        float T1 = ul.T1(ul.M(22.0f), ul.M(8.0f) + M3, e) + a;
        float f3 = measureText + M2;
        RectF rectF = this.H;
        rectF.set(M2, T1 - M3, f3, T1 + M3);
        float T12 = (1.0f - (d * 0.06f)) * ul.T1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(T12, T12, rectF.left, rectF.centerY());
        boolean z3 = this.E;
        float f4 = this.G;
        if (z3) {
            f4 *= f4;
        }
        int r1 = svb.r1(0.12f * f4, w0);
        Paint paint2 = this.d;
        paint2.setColor(r1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = ul.M(10.0f);
        ny1 ny1Var = this.b;
        if (ny1Var != null && (wc9Var = ny1Var.a.i1) != null && wc9Var.g()) {
            z = true;
        } else {
            z = false;
        }
        gm8 gm8Var = this.r;
        gm8Var.a(z, true);
        gm8Var.a.setColor(w0);
        gm8Var.g = (int) (f4 * 255.0f);
        float f5 = M4 / 2.0f;
        gm8Var.setBounds((int) (rectF.left + ul.M(10.0f)), (int) (T1 - f5), ((int) (rectF.left + ul.M(10.0f))) + M4, (int) (f5 + T1));
        gm8Var.draw(canvas);
        paint.setColor(svb.r1(f4, w0));
        canvas.drawText(this.J, rectF.left + ul.M(26.0f), T1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float M5 = f3 + ul.M(12.0f);
            float width = getWidth() - ul.M(12.0f);
            float f7 = (-ul.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = svb.Le;
            paint3.setColor(svb.r1(0.5f * f6, svb.w0(i2, nvbVar)));
            canvas.drawText("Transcribing…", M5, ul.M(19.0f) + a + f7, paint3);
            float M6 = a + ul.M(28.0f) + f7;
            int w02 = svb.w0(i2, nvbVar);
            int r12 = svb.r1(0.08f * f6, w02);
            Paint paint4 = this.e;
            paint4.setColor(r12);
            RectF rectF2 = ul.P;
            rectF2.set(M5, M6, width, ul.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, ul.M(3.0f), ul.M(3.0f), paint4);
            float f8 = width - M5;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ul.M(90.0f), 0.0f, new int[]{0, svb.r1(0.14f, w02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f8 + ul.M(90.0f);
                n63 n63Var = n63.j;
                Matrix matrix = this.w;
                matrix.setTranslate((n63Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - ul.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, ul.M(3.0f), ul.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), ul.M(44.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ny1 ny1Var;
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
            if (actionMasked == 1 && (ny1Var = this.b) != null) {
                ChatActivityEnterView chatActivityEnterView = ny1Var.a;
                wc9 wc9Var = chatActivityEnterView.i1;
                if (wc9Var != null) {
                    wc9Var.setPlaying(!wc9Var.g());
                }
                bwc bwcVar = chatActivityEnterView.S1;
                if (bwcVar != null) {
                    bwcVar.invalidate();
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
