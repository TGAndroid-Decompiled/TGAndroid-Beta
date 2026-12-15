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
public final class oyc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final yxb a;
    public final oy1 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final io n;
    public final go8 r;
    public LinearGradient s;
    public final Matrix w;
    public final gn x;
    public final gn y;

    public oyc(Context context, yxb yxbVar, oy1 oy1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        f73 f73Var = f73.h;
        this.x = new gn(this, 0L, 420L, f73Var);
        this.y = new gn(this, 0L, 200L, f73Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = yxbVar;
        this.b = oy1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        io ioVar = new io(false, false, false);
        this.n = ioVar;
        ioVar.n(0.35f, 260L, f73Var);
        ioVar.setCallback(this);
        ioVar.w(bm.M(14.0f));
        ioVar.x(bm.q1("fonts/rmedium.ttf"));
        ioVar.N = bm.q.x;
        go8 go8Var = new go8(10);
        this.r = go8Var;
        go8Var.f = this;
        go8Var.setCallback(this);
        go8Var.h = 260.0f;
        textPaint.setTextSize(bm.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, goa.S0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(268435456);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(bm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, h3f.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int u0 = cyb.u0(cyb.Je, yxbVar);
        int i = cyb.Fe;
        n7Var.setTextColor(cyb.u0(i, yxbVar));
        n7Var.setHintTextColor(cyb.u0(cyb.Ge, yxbVar));
        n7Var.setCursorColor(u0);
        n7Var.setHandlesColor(u0);
        n7Var.setHighlightColor(cyb.p1(0.25f, u0));
        textPaint.setColor(cyb.p1(0.5f, cyb.u0(i, yxbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(bm.M(44.0f));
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
        RectF rectF = bm.P;
        rectF.set(this.H);
        rectF.inset(-bm.M(6.0f), -bm.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = bm.h0(Math.max(1, i), false, false);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTypeface(bm.q1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        boolean z;
        xe9 xe9Var;
        int i = cyb.Je;
        yxb yxbVar = this.a;
        int u0 = cyb.u0(i, yxbVar);
        gn gnVar = this.x;
        gnVar.getClass();
        float e = gnVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        if (n7Var.getVisibility() == 0) {
            M = bm.M(11.0f) + n7Var.getBottom();
        } else {
            M = bm.M(44.0f);
        }
        if (M > bm.M(44.0f) + 1) {
            f = Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - bm.M(44.0f)) / (M - bm.M(44.0f))));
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
        float measureText = paint.measureText(str) + bm.M(36.0f);
        float M2 = bm.M(8.0f);
        float M3 = bm.M(26.0f) / 2.0f;
        float U1 = bm.U1(bm.M(22.0f), bm.M(8.0f) + M3, e) + a;
        float f3 = measureText + M2;
        RectF rectF = this.H;
        rectF.set(M2, U1 - M3, f3, U1 + M3);
        float U12 = (1.0f - (d * 0.06f)) * bm.U1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(U12, U12, rectF.left, rectF.centerY());
        boolean z3 = this.E;
        float f4 = this.G;
        if (z3) {
            f4 *= f4;
        }
        int p1 = cyb.p1(0.12f * f4, u0);
        Paint paint2 = this.d;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        int M4 = bm.M(10.0f);
        oy1 oy1Var = this.b;
        if (oy1Var != null && (xe9Var = oy1Var.a.i1) != null && xe9Var.g()) {
            z = true;
        } else {
            z = false;
        }
        go8 go8Var = this.r;
        go8Var.a(z, true);
        go8Var.a.setColor(u0);
        go8Var.g = (int) (f4 * 255.0f);
        float f5 = M4 / 2.0f;
        go8Var.setBounds((int) (rectF.left + bm.M(10.0f)), (int) (U1 - f5), ((int) (rectF.left + bm.M(10.0f))) + M4, (int) (f5 + U1));
        go8Var.draw(canvas);
        paint.setColor(cyb.p1(f4, u0));
        canvas.drawText(this.J, rectF.left + bm.M(26.0f), U1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float M5 = f3 + bm.M(12.0f);
            float width = getWidth() - bm.M(12.0f);
            float f7 = (-bm.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = cyb.Fe;
            paint3.setColor(cyb.p1(0.5f * f6, cyb.u0(i2, yxbVar)));
            canvas.drawText("Transcribing…", M5, bm.M(19.0f) + a + f7, paint3);
            float M6 = a + bm.M(28.0f) + f7;
            int u02 = cyb.u0(i2, yxbVar);
            int p12 = cyb.p1(0.08f * f6, u02);
            Paint paint4 = this.e;
            paint4.setColor(p12);
            RectF rectF2 = bm.P;
            rectF2.set(M5, M6, width, bm.M(6.0f) + M6);
            canvas.drawRoundRect(rectF2, bm.M(3.0f), bm.M(3.0f), paint4);
            float f8 = width - M5;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(90.0f), 0.0f, new int[]{0, cyb.p1(0.14f, u02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float M7 = f8 + bm.M(90.0f);
                f73 f73Var = f73.j;
                Matrix matrix = this.w;
                matrix.setTranslate((f73Var.getInterpolation(((float) (SystemClock.elapsedRealtime() % 1300)) / 1300.0f) * M7) + (M5 - bm.M(90.0f)), 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, bm.M(3.0f), bm.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), bm.M(44.0f));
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
                xe9 xe9Var = chatActivityEnterView.i1;
                if (xe9Var != null) {
                    xe9Var.setPlaying(!xe9Var.g());
                }
                oyc oycVar = chatActivityEnterView.S1;
                if (oycVar != null) {
                    oycVar.invalidate();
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
