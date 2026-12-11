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
public final class mwc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final ewb a;
    public final oy1 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final ho n;
    public final dn8 r;
    public LinearGradient s;
    public final Matrix w;
    public final fn x;
    public final fn y;

    public mwc(Context context, ewb ewbVar, oy1 oy1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        r63 r63Var = r63.h;
        this.x = new fn(this, 0L, 420L, r63Var);
        this.y = new fn(this, 0L, 200L, r63Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = ewbVar;
        this.b = oy1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        ho hoVar = new ho(false, false, false);
        this.n = hoVar;
        hoVar.n(0.35f, 260L, r63Var);
        hoVar.setCallback(this);
        hoVar.w(am.M(14.0f));
        hoVar.x(am.q1("fonts/rmedium.ttf"));
        hoVar.N = am.q.x;
        dn8 dn8Var = new dn8(10);
        this.r = dn8Var;
        dn8Var.f = this;
        dn8Var.setCallback(this);
        dn8Var.h = 260.0f;
        textPaint.setTextSize(am.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, uma.R0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(268435456);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(am.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, b1f.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int w0 = jwb.w0(jwb.Pe, ewbVar);
        int i = jwb.Le;
        n7Var.setTextColor(jwb.w0(i, ewbVar));
        n7Var.setHintTextColor(jwb.w0(jwb.Me, ewbVar));
        n7Var.setCursorColor(w0);
        n7Var.setHandlesColor(w0);
        n7Var.setHighlightColor(jwb.r1(0.25f, w0));
        textPaint.setColor(jwb.r1(0.5f, jwb.w0(i, ewbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(am.M(44.0f));
    }

    public final float a() {
        oy1 oy1Var = this.b;
        if (oy1Var != null) {
            float d1 = oy1Var.a.d1(this);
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
        RectF rectF = am.P;
        rectF.set(this.H);
        rectF.inset(-am.M(6.0f), -am.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = am.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(am.M(14.0f));
        textPaint.setTypeface(am.q1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        sd9 sd9Var;
        int i = jwb.Pe;
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
        fn fnVar = this.x;
        fnVar.getClass();
        float e = fnVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        if (n7Var.getVisibility() == 0) {
            M = am.M(11.0f) + n7Var.getBottom();
        } else {
            M = am.M(44.0f);
        }
        if (M > am.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - am.M(44.0f)) / (M - am.M(44.0f))));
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
        float measureText = paint.measureText(str) + am.M(36.0f);
        float M2 = am.M(8.0f);
        float M3 = am.M(26.0f) / 2.0f;
        float U1 = am.U1(am.M(22.0f), am.M(8.0f) + M3, e) + a;
        float f3 = measureText + M2;
        RectF rectF = this.H;
        rectF.set(M2, U1 - M3, f3, U1 + M3);
        float U12 = (1.0f - (d * 0.06f)) * am.U1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(U12, U12, rectF.left, rectF.centerY());
        boolean z3 = this.E;
        float f4 = this.G;
        if (z3) {
            f4 *= f4;
        }
        int r1 = jwb.r1(0.12f * f4, w0);
        Paint paint2 = this.d;
        paint2.setColor(r1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = am.M(10.0f);
        oy1 oy1Var = this.b;
        if (oy1Var != null && (sd9Var = oy1Var.a.i1) != null && sd9Var.g()) {
            z = true;
        } else {
            z = false;
        }
        dn8 dn8Var = this.r;
        dn8Var.a(z, true);
        dn8Var.a.setColor(w0);
        dn8Var.g = (int) (f4 * 255.0f);
        float f5 = M4 / 2.0f;
        dn8Var.setBounds((int) (rectF.left + am.M(10.0f)), (int) (U1 - f5), ((int) (rectF.left + am.M(10.0f))) + M4, (int) (f5 + U1));
        dn8Var.draw(canvas);
        paint.setColor(jwb.r1(f4, w0));
        canvas.drawText(this.J, rectF.left + am.M(26.0f), U1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float M5 = f3 + am.M(12.0f);
            float width = getWidth() - am.M(12.0f);
            float f7 = (-am.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = jwb.Le;
            paint3.setColor(jwb.r1(0.5f * f6, jwb.w0(i2, ewbVar)));
            canvas.drawText("Transcribing…", M5, am.M(19.0f) + a + f7, paint3);
            float M6 = a + am.M(28.0f) + f7;
            int w02 = jwb.w0(i2, ewbVar);
            int r12 = jwb.r1(0.08f * f6, w02);
            Paint paint4 = this.e;
            paint4.setColor(r12);
            RectF rectF2 = am.P;
            rectF2.set(M5, M6, width, am.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, am.M(3.0f), am.M(3.0f), paint4);
            float f8 = width - M5;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, am.M(90.0f), 0.0f, new int[]{0, jwb.r1(0.14f, w02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f8 + am.M(90.0f);
                r63 r63Var = r63.j;
                Matrix matrix = this.w;
                matrix.setTranslate((r63Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - am.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, am.M(3.0f), am.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), am.M(44.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oy1 oy1Var;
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
            if (actionMasked == 1 && (oy1Var = this.b) != null) {
                ChatActivityEnterView chatActivityEnterView = oy1Var.a;
                sd9 sd9Var = chatActivityEnterView.i1;
                if (sd9Var != null) {
                    sd9Var.setPlaying(!sd9Var.g());
                }
                mwc mwcVar = chatActivityEnterView.S1;
                if (mwcVar != null) {
                    mwcVar.invalidate();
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
