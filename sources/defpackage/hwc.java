package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hwc extends FrameLayout {
    public boolean E;
    public boolean F;
    public final View a;
    public final EditTextBoldCursor b;
    public final View c;
    public final kqb d;
    public final zrc e;
    public final zrc f;
    public final Paint h;
    public final TextPaint n;
    public final RectF r;
    public ValueAnimator s;
    public float w;
    public float x;
    public jl0 y;

    public hwc(Context context, View view, kqb kqbVar, zrc zrcVar, zrc zrcVar2, zrc zrcVar3) {
        super(context);
        this.h = new Paint(1);
        this.n = new TextPaint(1);
        this.r = new RectF();
        this.x = 1.0f;
        this.a = view;
        this.d = kqbVar;
        this.e = zrcVar;
        this.f = zrcVar3;
        setWillNotDraw(false);
        addView(view, que.e(-2, 40, 51));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setTextSize(15.0f);
        int i = pqb.G6;
        nrb.X(editTextBoldCursor, i, kqbVar);
        nrb.D(editTextBoldCursor, pqb.H6, kqbVar);
        nrb.l(editTextBoldCursor, 30, i, kqbVar);
        editTextBoldCursor.setHint(sc6.M0(2131742649, null));
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setGravity(16);
        editTextBoldCursor.setImeOptions(3);
        editTextBoldCursor.setVisibility(4);
        editTextBoldCursor.setEnabled(false);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 29));
        editTextBoldCursor.addTextChangedListener(new si6(zrcVar2, (byte) 25));
        addView(editTextBoldCursor, que.d(-1, 40.0f, 48, 40.0f, 0.0f, 44.0f, 0.0f));
        View view2 = new View(context);
        this.c = view2;
        view2.setContentDescription(sc6.M0(2131745556, null));
        int i2 = pqb.i6;
        Drawable f0 = pqb.f0(pqb.v0(i2, kqbVar), 1, -1);
        jrb M = nrb.M(i2);
        view2.setBackground(f0);
        nrb.j(view2, f0, null, M, kqbVar);
        view2.setOnClickListener(new ava(this, (byte) 27));
        addView(view2, que.e(40, 40, 53));
    }

    public static float c(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(1.0f, (f3 - f) / (f2 - f)));
        return mqb.B(max, 2.0f, 3.0f, max * max);
    }

    public final void a() {
        if (!this.E) {
            return;
        }
        this.F = true;
        EditTextBoldCursor editTextBoldCursor = this.b;
        gl.u1(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void b(boolean z) {
        int i;
        float f;
        long j;
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.F = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setEnabled(z);
        editTextBoldCursor.setVisibility(0);
        if (z) {
            i = 2131751998;
        } else {
            i = 2131745556;
        }
        this.c.setContentDescription(sc6.M0(i, null));
        if (!z) {
            gl.u1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
            editTextBoldCursor.setText("");
        }
        this.e.a(Boolean.valueOf(z));
        float f2 = this.w;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.s = ofFloat;
        if (z) {
            j = 380;
        } else {
            j = 300;
        }
        ofFloat.setDuration(j);
        this.s.setInterpolator(t43.h);
        this.a.setVisibility(0);
        this.s.addUpdateListener(new h2c(this, (byte) 16));
        this.s.addListener(new epb(this, (byte) 29));
        this.s.start();
    }

    @Override
    public final void onDetachedFromWindow() {
        float f;
        float f2;
        float f3;
        int i;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        float f4 = 1.0f;
        if (this.E) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.w = f;
        this.f.a(Float.valueOf(f));
        if (this.E) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        View view = this.a;
        view.setAlpha(f2);
        if (this.E) {
            f3 = 0.94f;
        } else {
            f3 = 1.0f;
        }
        view.setScaleX(f3);
        int i2 = 0;
        if (this.E) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (!this.E) {
            f4 = 0.0f;
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setAlpha(f4);
        editTextBoldCursor.setTranslationX(0.0f);
        if (!this.E) {
            i2 = 4;
        }
        editTextBoldCursor.setVisibility(i2);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float max = Math.max(this.x, this.w);
        if (max > 0.0f) {
            int i = (max > 1.0f ? 1 : (max == 1.0f ? 0 : -1));
            if (i < 0) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(max * 255.0f));
                float f = (max * 0.2f) + 0.8f;
                float M = gl.M(40.0f) / 2.0f;
                canvas.scale(f, f, getWidth() - M, M);
            }
            float M2 = gl.M(40.0f);
            float f2 = M2 / 2.0f;
            float width = getWidth() - f2;
            float f3 = 1.0f - this.w;
            RectF rectF = this.r;
            rectF.set(f3 * (getWidth() - M2), 0.0f, getWidth(), M2);
            jl0 jl0Var = this.y;
            kqb kqbVar = this.d;
            Paint paint = this.h;
            if (jl0Var != null) {
                jl0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y.draw(canvas);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(pqb.v0(pqb.d6, kqbVar));
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            paint.setColor(pqb.v0(pqb.G6, kqbVar));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(1.9f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float c = c(0.08f, 0.85f, this.w);
            float f4 = 1.0f - c;
            float M3 = gl.M(6.0f) * f4;
            if (M3 > 0.3f) {
                canvas.drawCircle(width - (gl.M(1.5f) * f4), f2 - (gl.M(1.5f) * f4), M3, paint);
            }
            float M4 = (gl.M(2.6f) * f4) - (gl.M(5.0f) * c);
            float M5 = (gl.M(5.0f) * c) + (gl.M(6.5f) * f4);
            canvas.drawLine(width + M4, M4 + f2, width + M5, M5 + f2, paint);
            float M6 = gl.M(5.0f) * c;
            if (M6 > 0.3f) {
                canvas.drawLine(width + M6, f2 - M6, width - M6, f2 + M6, paint);
            }
            paint.setAlpha(Math.round(c(0.3f, 0.9f, this.w) * 255.0f));
            float d = ((1.0f - this.w) * b00.d(80.0f, getWidth(), 0)) + gl.M(22.0f);
            canvas.drawCircle(d - gl.M(1.0f), f2 - gl.M(1.0f), gl.M(5.0f), paint);
            canvas.drawLine(gl.M(3.0f) + d, gl.M(3.0f) + f2, d + gl.M(7.0f), f2 + gl.M(7.0f), paint);
            paint.setAlpha(255);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.n;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setTypeface(gl.o());
        int M = gl.M(62.0f) + ((int) Math.ceil(textPaint.measureText(sc6.M0(2131742605, null)))) + ((int) Math.ceil(textPaint.measureText(sc6.M0(2131742813, null))));
        int size = View.MeasureSpec.getSize(i);
        int min = Math.min(M, Math.max(0, size - gl.M(48.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = min;
        layoutParams.leftMargin = Math.max(0, Math.min((size - min) / 2, (size - gl.M(48.0f)) - min));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
