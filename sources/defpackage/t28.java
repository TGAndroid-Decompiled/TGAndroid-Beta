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
public class t28 extends FrameLayout implements oxb {
    public static final pva J;
    public static final pva K;
    public static final pva L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final rxb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final jza e;
    public float f;
    public final jza h;
    public float n;
    public final jza r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        pva pvaVar = new pva(new ms7((byte) 10), new ms7((byte) 11));
        pvaVar.c = 100.0f;
        J = pvaVar;
        pva pvaVar2 = new pva(new ms7((byte) 12), new ms7((byte) 13));
        pvaVar2.c = 100.0f;
        K = pvaVar2;
        pva pvaVar3 = new pva(new ms7((byte) 14), new ms7((byte) 15));
        pvaVar3.c = 100.0f;
        L = pvaVar3;
    }

    public t28(Context context, rxb rxbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new jza(this, J);
        this.h = new jza(this, K);
        this.r = new jza(this, L);
        float max = Math.max(2, bm.M(0.5f));
        this.w = max;
        this.x = bm.M(1.6667f);
        this.H = rxbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(bm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, bm.M(6.0f), 0, 0);
    }

    public static void d(jza jzaVar, float f) {
        float f2 = f * 100.0f;
        kza kzaVar = jzaVar.m;
        if (kzaVar != null && f2 == ((float) kzaVar.i)) {
            return;
        }
        jzaVar.d();
        kza kzaVar2 = new kza(f2);
        kzaVar2.b(500.0f);
        kzaVar2.a(1.0f);
        kzaVar2.i = f2;
        jzaVar.m = kzaVar2;
        jzaVar.h();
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
        hashSet.add(Integer.valueOf(vxb.B6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.k7));
        hashSet.add(Integer.valueOf(vxb.e6));
        hashSet.add(Integer.valueOf(vxb.f6));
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
        int i = vxb.B6;
        rxb rxbVar = this.H;
        int u0 = vxb.u0(i, rxbVar);
        int u02 = vxb.u0(vxb.C6, rxbVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = hp2.f(f, u0, u02);
        int i2 = vxb.k7;
        this.d.setColor(hp2.f(this.s, f3, vxb.u0(i2, rxbVar)));
        int u03 = vxb.u0(vxb.e6, rxbVar);
        int u04 = vxb.u0(vxb.f6, rxbVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(hp2.f(this.s, hp2.f(f2, u03, u04), vxb.u0(i2, rxbVar)));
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
        int i = vxb.B6;
        rxb rxbVar = this.H;
        int u0 = vxb.u0(i, rxbVar);
        int u02 = vxb.u0(vxb.C6, rxbVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = hp2.f(f, u0, u02);
        int i2 = vxb.k7;
        int f7 = hp2.f(this.s, f6, vxb.u0(i2, rxbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int u03 = vxb.u0(vxb.e6, rxbVar);
        int u04 = vxb.u0(vxb.f6, rxbVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = hp2.f(this.s, hp2.f(f2, u03, u04), vxb.u0(i2, rxbVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - bm.M(1.75f));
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
            f11 = go4.z(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(bm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - bm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.restore();
        float M = bm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - bm.M(6.0f);
        float f13 = (measureText / 2.0f) + M;
        float M2 = ((M + measureText) + bm.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M2 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M3 = f13 + bm.M(4.0f);
        float f14 = M - M3;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M, paddingTop2, (f14 * f5) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, bm.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, bm.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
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
            zf4.g(e, true);
        }
    }
}
