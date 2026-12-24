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
public final class chd extends FrameLayout {
    public boolean H;
    public boolean I;
    public final View a;
    public final EditTextBoldCursor b;
    public final View c;
    public final h8c d;
    public final ucd e;
    public final ucd f;
    public final Paint h;
    public final TextPaint n;
    public final RectF r;
    public ValueAnimator s;
    public float w;
    public float x;
    public io0 y;

    public chd(Context context, View view, h8c h8cVar, ucd ucdVar, ucd ucdVar2, ucd ucdVar3) {
        super(context);
        this.h = new Paint(1);
        this.n = new TextPaint(1);
        this.r = new RectF();
        this.x = 1.0f;
        this.a = view;
        this.d = h8cVar;
        this.e = ucdVar;
        this.f = ucdVar3;
        setWillNotDraw(false);
        addView(view, mgf.e(-2, 40, 51));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setTextSize(15.0f);
        int i = l8c.A6;
        n9c.X(editTextBoldCursor, i, h8cVar);
        n9c.D(editTextBoldCursor, l8c.B6, h8cVar);
        n9c.l(editTextBoldCursor, 30, i, h8cVar);
        editTextBoldCursor.setHint(xo6.M0(2131742445, null));
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setGravity(16);
        editTextBoldCursor.setImeOptions(3);
        editTextBoldCursor.setVisibility(4);
        editTextBoldCursor.setEnabled(false);
        editTextBoldCursor.setOnEditorActionListener(new rsc(this, (byte) 2));
        editTextBoldCursor.addTextChangedListener(new os6(ucdVar2, (byte) 28));
        addView(editTextBoldCursor, mgf.d(-1, 40.0f, 48, 40.0f, 0.0f, 44.0f, 0.0f));
        View view2 = new View(context);
        this.c = view2;
        view2.setContentDescription(xo6.M0(2131745395, null));
        int i2 = l8c.c6;
        Drawable d0 = l8c.d0(l8c.u0(i2, h8cVar), 1, -1);
        j9c M = n9c.M(i2);
        view2.setBackground(d0);
        n9c.j(view2, d0, null, M, h8cVar);
        view2.setOnClickListener(new hpc(this, (byte) 5));
        addView(view2, mgf.e(40, 40, 53));
    }

    public static float c(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(1.0f, (f3 - f) / (f2 - f)));
        return xyb.B(max, 2.0f, 3.0f, max * max);
    }

    public final void a() {
        if (!this.H) {
            return;
        }
        this.I = true;
        EditTextBoldCursor editTextBoldCursor = this.b;
        cn.x1(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void b(boolean z) {
        int i;
        float f;
        long j;
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.I = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setEnabled(z);
        editTextBoldCursor.setVisibility(0);
        if (z) {
            i = 2131751964;
        } else {
            i = 2131745395;
        }
        this.c.setContentDescription(xo6.M0(i, null));
        if (!z) {
            cn.x1(editTextBoldCursor);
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
        this.s.setInterpolator(m93.h);
        this.a.setVisibility(0);
        this.s.addUpdateListener(new zgd(this, (byte) 1));
        this.s.addListener(new q9d(this, (byte) 10));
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
        if (this.H) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.w = f;
        this.f.a(Float.valueOf(f));
        if (this.H) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        View view = this.a;
        view.setAlpha(f2);
        if (this.H) {
            f3 = 0.94f;
        } else {
            f3 = 1.0f;
        }
        view.setScaleX(f3);
        int i2 = 0;
        if (this.H) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (!this.H) {
            f4 = 0.0f;
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setAlpha(f4);
        editTextBoldCursor.setTranslationX(0.0f);
        if (!this.H) {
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
                float M = cn.M(40.0f) / 2.0f;
                canvas.scale(f, f, getWidth() - M, M);
            }
            float M2 = cn.M(40.0f);
            float f2 = M2 / 2.0f;
            float width = getWidth() - f2;
            float f3 = 1.0f - this.w;
            RectF rectF = this.r;
            rectF.set(f3 * (getWidth() - M2), 0.0f, getWidth(), M2);
            io0 io0Var = this.y;
            h8c h8cVar = this.d;
            Paint paint = this.h;
            if (io0Var != null) {
                io0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y.draw(canvas);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(l8c.u0(l8c.X5, h8cVar));
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            paint.setColor(l8c.u0(l8c.A6, h8cVar));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.M(1.9f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float c = c(0.08f, 0.85f, this.w);
            float f4 = 1.0f - c;
            float M3 = cn.M(6.0f) * f4;
            if (M3 > 0.3f) {
                canvas.drawCircle(width - (cn.M(1.5f) * f4), f2 - (cn.M(1.5f) * f4), M3, paint);
            }
            float M4 = (cn.M(2.6f) * f4) - (cn.M(5.0f) * c);
            float M5 = (cn.M(5.0f) * c) + (cn.M(6.5f) * f4);
            canvas.drawLine(width + M4, M4 + f2, width + M5, M5 + f2, paint);
            float M6 = cn.M(5.0f) * c;
            if (M6 > 0.3f) {
                canvas.drawLine(width + M6, f2 - M6, width - M6, f2 + M6, paint);
            }
            paint.setAlpha(Math.round(c(0.3f, 0.9f, this.w) * 255.0f));
            float d = ((1.0f - this.w) * y50.d(80.0f, getWidth(), 0)) + cn.M(22.0f);
            canvas.drawCircle(d - cn.M(1.0f), f2 - cn.M(1.0f), cn.M(5.0f), paint);
            canvas.drawLine(cn.M(3.0f) + d, cn.M(3.0f) + f2, d + cn.M(7.0f), f2 + cn.M(7.0f), paint);
            paint.setAlpha(255);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.n;
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setTypeface(cn.o());
        int M = cn.M(62.0f) + ((int) Math.ceil(textPaint.measureText(xo6.M0(2131742339, null)))) + ((int) Math.ceil(textPaint.measureText(xo6.M0(2131742610, null))));
        int size = View.MeasureSpec.getSize(i);
        int min = Math.min(M, Math.max(0, size - cn.M(48.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = min;
        layoutParams.leftMargin = Math.max(0, Math.min((size - min) / 2, (size - cn.M(48.0f)) - min));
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
