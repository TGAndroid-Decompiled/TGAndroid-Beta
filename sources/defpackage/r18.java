package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Region;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public class r18 extends FrameLayout implements bwb {
    public static final hua J;
    public static final hua K;
    public static final hua L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final ewb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final zxa e;
    public float f;
    public final zxa h;
    public float n;
    public final zxa r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        hua huaVar = new hua(new mt7((byte) 9), new mt7((byte) 10));
        huaVar.c = 100.0f;
        J = huaVar;
        hua huaVar2 = new hua(new mt7((byte) 11), new mt7((byte) 12));
        huaVar2.c = 100.0f;
        K = huaVar2;
        hua huaVar3 = new hua(new mt7((byte) 13), new mt7((byte) 14));
        huaVar3.c = 100.0f;
        L = huaVar3;
    }

    public r18(Context context, ewb ewbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new zxa(this, J);
        this.h = new zxa(this, K);
        this.r = new zxa(this, L);
        float max = Math.max(2, am.M(0.5f));
        this.w = max;
        this.x = am.M(1.6667f);
        this.H = ewbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(am.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, am.M(6.0f), 0, 0);
    }

    public static void d(zxa zxaVar, float f) {
        float f2 = f * 100.0f;
        aya ayaVar = zxaVar.m;
        if (ayaVar != null && f2 == ((float) ayaVar.i)) {
            return;
        }
        zxaVar.d();
        aya ayaVar2 = new aya(f2);
        ayaVar2.b(500.0f);
        ayaVar2.a(1.0f);
        ayaVar2.i = f2;
        zxaVar.m = ayaVar2;
        zxaVar.h();
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.H6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.q7));
        hashSet.add(Integer.valueOf(jwb.k6));
        hashSet.add(Integer.valueOf(jwb.l6));
    }

    public final void b(float f, float f2, boolean z) {
        if (!z) {
            this.f = f;
            this.n = f2;
            if (!this.E) {
                float f3 = this.x;
                float f4 = this.w;
                this.c.setStrokeWidth(((f3 - f4) * f) + f4);
            }
            f();
            return;
        }
        d(this.e, f);
        d(this.h, f2);
    }

    public final void c(boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            f2 = 1.0f;
        }
        b(f, f2, true);
    }

    public final void e(EditTextBoldCursor editTextBoldCursor) {
        this.y = editTextBoldCursor;
        invalidate();
    }

    public final void f() {
        float f;
        int i = jwb.H6;
        ewb ewbVar = this.H;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.I6, ewbVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = vo2.f(f, w0, w02);
        int i2 = jwb.q7;
        this.d.setColor(vo2.f(this.s, f3, jwb.w0(i2, ewbVar)));
        int w03 = jwb.w0(jwb.k6, ewbVar);
        int w04 = jwb.w0(jwb.l6, ewbVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(vo2.f(this.s, vo2.f(f2, w03, w04), jwb.w0(i2, ewbVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        float f5;
        super.onDraw(canvas);
        int i = jwb.H6;
        ewb ewbVar = this.H;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.I6, ewbVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = vo2.f(f, w0, w02);
        int i2 = jwb.q7;
        int f7 = vo2.f(this.s, f6, jwb.w0(i2, ewbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int w03 = jwb.w0(jwb.k6, ewbVar);
        int w04 = jwb.w0(jwb.l6, ewbVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = vo2.f(this.s, vo2.f(f2, w03, w04), jwb.w0(i2, ewbVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - am.M(1.75f));
        float textSize = (textPaint.getTextSize() / 2.0f) + (getHeight() / 2.0f);
        EditTextBoldCursor editTextBoldCursor = this.y;
        if ((editTextBoldCursor == null || editTextBoldCursor.length() != 0 || !TextUtils.isEmpty(this.y.getHint())) && !this.E && !this.F) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = z;
        if (z2) {
            float f9 = 1.0f - this.n;
            paddingTop += (textSize - paddingTop) * f9;
            f3 = f9 * this.I;
        } else {
            f3 = 0.0f;
        }
        float f10 = paddingTop;
        float strokeWidth = paint.getStrokeWidth();
        float f11 = 0.75f;
        if (z2) {
            f11 = ah4.A(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(am.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - am.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, am.M(8.0f), am.M(8.0f), paint);
        canvas.restore();
        float M = am.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - am.M(6.0f);
        float f13 = (measureText / 2.0f) + M;
        float M2 = ((M + measureText) + am.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M2 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M3 = f13 + am.M(4.0f);
        float f14 = M - M3;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M, paddingTop2, (f14 * f5) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, am.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, am.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
        canvas.restore();
    }

    public void setForceForceUseCenter(boolean z) {
        this.E = z;
        this.G = z;
        invalidate();
    }

    public void setForceUseCenter(boolean z) {
        this.E = z;
        invalidate();
    }

    public void setForceUseCenter2(boolean z) {
        this.F = z;
    }

    public void setLeftPadding(float f) {
        this.I = f;
        invalidate();
    }

    public void setText(String str) {
        this.b = str;
        invalidate();
    }

    public void updateColors() {
        try {
            f();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
