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
public final class fsc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final trb a;
    public final jx1 b;
    public final l7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final hn n;
    public final wi8 r;
    public LinearGradient s;
    public final Matrix w;
    public final mm x;
    public final mm y;

    public fsc(Context context, trb trbVar, jx1 jx1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        v43 v43Var = v43.h;
        this.x = new mm(this, 0L, 420L, v43Var);
        this.y = new mm(this, 0L, 200L, v43Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = trbVar;
        this.b = jx1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        hn hnVar = new hn(false, false, false);
        this.n = hnVar;
        hnVar.n(0.35f, 260L, v43Var);
        hnVar.setCallback(this);
        hnVar.w(hl.M(14.0f));
        hnVar.x(hl.o1("fonts/rmedium.ttf"));
        hnVar.N = hl.q.x;
        wi8 wi8Var = new wi8(10);
        this.r = wi8Var;
        wi8Var.f = this;
        wi8Var.setCallback(this);
        wi8Var.h = 260.0f;
        textPaint.setTextSize(hl.M(15.0f));
        l7 l7Var = new l7((byte) 11, context, this);
        this.c = l7Var;
        l7Var.setBackground(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setTextSize(1, qia.S0);
        l7Var.setMaxLines(6);
        l7Var.setGravity(51);
        l7Var.setImeOptions(268435456);
        l7Var.setInputType(147457);
        l7Var.setCursorSize(hl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setHint("Nothing recognised — type here");
        l7Var.setVisibility(8);
        l7Var.setAlpha(0.0f);
        addView(l7Var, rwe.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int v0 = xrb.v0(xrb.Pe, trbVar);
        int i = xrb.Le;
        l7Var.setTextColor(xrb.v0(i, trbVar));
        l7Var.setHintTextColor(xrb.v0(xrb.Me, trbVar));
        l7Var.setCursorColor(v0);
        l7Var.setHandlesColor(v0);
        l7Var.setHighlightColor(xrb.p1(0.25f, v0));
        textPaint.setColor(xrb.p1(0.5f, xrb.v0(i, trbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(hl.M(44.0f));
    }

    public final float a() {
        jx1 jx1Var = this.b;
        if (jx1Var != null) {
            float e1 = jx1Var.a.e1(this);
            if (!Float.isNaN(e1)) {
                return e1;
            }
        }
        if (this.F <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.F;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = hl.P;
        rectF.set(this.H);
        rectF.inset(-hl.M(6.0f), -hl.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = hl.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(hl.M(14.0f));
        textPaint.setTypeface(hl.o1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        l99 l99Var;
        int i = xrb.Pe;
        trb trbVar = this.a;
        int v0 = xrb.v0(i, trbVar);
        mm mmVar = this.x;
        mmVar.getClass();
        float e = mmVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        l7 l7Var = this.c;
        l7Var.setTranslationY(a);
        if (l7Var.getVisibility() == 0) {
            M = hl.M(11.0f) + l7Var.getBottom();
        } else {
            M = hl.M(44.0f);
        }
        if (M > hl.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - hl.M(44.0f)) / (M - hl.M(44.0f))));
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
        float measureText = paint.measureText(str) + hl.M(36.0f);
        float M2 = hl.M(8.0f);
        float M3 = hl.M(26.0f) / 2.0f;
        float S1 = hl.S1(hl.M(22.0f), hl.M(8.0f) + M3, e) + a;
        float f3 = measureText + M2;
        RectF rectF = this.H;
        rectF.set(M2, S1 - M3, f3, S1 + M3);
        float S12 = (1.0f - (d * 0.06f)) * hl.S1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(S12, S12, rectF.left, rectF.centerY());
        boolean z3 = this.E;
        float f4 = this.G;
        if (z3) {
            f4 *= f4;
        }
        int p1 = xrb.p1(0.12f * f4, v0);
        Paint paint2 = this.d;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = hl.M(10.0f);
        jx1 jx1Var = this.b;
        if (jx1Var != null && (l99Var = jx1Var.a.i1) != null && l99Var.g()) {
            z = true;
        } else {
            z = false;
        }
        wi8 wi8Var = this.r;
        wi8Var.a(z, true);
        wi8Var.a.setColor(v0);
        wi8Var.g = (int) (f4 * 255.0f);
        float f5 = M4 / 2.0f;
        wi8Var.setBounds((int) (rectF.left + hl.M(10.0f)), (int) (S1 - f5), ((int) (rectF.left + hl.M(10.0f))) + M4, (int) (f5 + S1));
        wi8Var.draw(canvas);
        paint.setColor(xrb.p1(f4, v0));
        canvas.drawText(this.J, rectF.left + hl.M(26.0f), S1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float M5 = f3 + hl.M(12.0f);
            float width = getWidth() - hl.M(12.0f);
            float f7 = (-hl.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = xrb.Le;
            paint3.setColor(xrb.p1(0.5f * f6, xrb.v0(i2, trbVar)));
            canvas.drawText("Transcribing…", M5, hl.M(19.0f) + a + f7, paint3);
            float M6 = a + hl.M(28.0f) + f7;
            int v02 = xrb.v0(i2, trbVar);
            int p12 = xrb.p1(0.08f * f6, v02);
            Paint paint4 = this.e;
            paint4.setColor(p12);
            RectF rectF2 = hl.P;
            rectF2.set(M5, M6, width, hl.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, hl.M(3.0f), hl.M(3.0f), paint4);
            float f8 = width - M5;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, hl.M(90.0f), 0.0f, new int[]{0, xrb.p1(0.14f, v02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f8 + hl.M(90.0f);
                v43 v43Var = v43.j;
                Matrix matrix = this.w;
                matrix.setTranslate((v43Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - hl.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, hl.M(3.0f), hl.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), hl.M(44.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jx1 jx1Var;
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
            if (actionMasked == 1 && (jx1Var = this.b) != null) {
                ChatActivityEnterView chatActivityEnterView = jx1Var.a;
                l99 l99Var = chatActivityEnterView.i1;
                if (l99Var != null) {
                    l99Var.setPlaying(!l99Var.g());
                }
                fsc fscVar = chatActivityEnterView.S1;
                if (fscVar != null) {
                    fscVar.invalidate();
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
