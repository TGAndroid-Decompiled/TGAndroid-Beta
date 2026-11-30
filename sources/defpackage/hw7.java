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
public class hw7 extends FrameLayout implements hqb {
    public static final noa J;
    public static final noa K;
    public static final noa L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final kqb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final hsa e;
    public float f;
    public final hsa h;
    public float n;
    public final hsa r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        noa noaVar = new noa(new l07((byte) 25), new l07((byte) 26));
        noaVar.c = 100.0f;
        J = noaVar;
        noa noaVar2 = new noa(new l07((byte) 27), new l07((byte) 28));
        noaVar2.c = 100.0f;
        K = noaVar2;
        noa noaVar3 = new noa(new l07((byte) 29), new gw7((byte) 0));
        noaVar3.c = 100.0f;
        L = noaVar3;
    }

    public hw7(Context context, kqb kqbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new hsa(this, J);
        this.h = new hsa(this, K);
        this.r = new hsa(this, L);
        float max = Math.max(2, gl.M(0.5f));
        this.w = max;
        this.x = gl.M(1.6667f);
        this.H = kqbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(gl.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, gl.M(6.0f), 0, 0);
    }

    public static void d(hsa hsaVar, float f) {
        float f2 = f * 100.0f;
        isa isaVar = hsaVar.m;
        if (isaVar != null && f2 == ((float) isaVar.i)) {
            return;
        }
        hsaVar.d();
        isa isaVar2 = new isa(f2);
        isaVar2.b(500.0f);
        isaVar2.a(1.0f);
        isaVar2.i = f2;
        hsaVar.m = isaVar2;
        hsaVar.h();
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
        hashSet.add(Integer.valueOf(pqb.H6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.q7));
        hashSet.add(Integer.valueOf(pqb.k6));
        hashSet.add(Integer.valueOf(pqb.l6));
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
        int i = pqb.H6;
        kqb kqbVar = this.H;
        int v0 = pqb.v0(i, kqbVar);
        int v02 = pqb.v0(pqb.I6, kqbVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = en2.f(f, v0, v02);
        int i2 = pqb.q7;
        this.d.setColor(en2.f(this.s, f3, pqb.v0(i2, kqbVar)));
        int v03 = pqb.v0(pqb.k6, kqbVar);
        int v04 = pqb.v0(pqb.l6, kqbVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(en2.f(this.s, en2.f(f2, v03, v04), pqb.v0(i2, kqbVar)));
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
        int i = pqb.H6;
        kqb kqbVar = this.H;
        int v0 = pqb.v0(i, kqbVar);
        int v02 = pqb.v0(pqb.I6, kqbVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = en2.f(f, v0, v02);
        int i2 = pqb.q7;
        int f7 = en2.f(this.s, f6, pqb.v0(i2, kqbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int v03 = pqb.v0(pqb.k6, kqbVar);
        int v04 = pqb.v0(pqb.l6, kqbVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = en2.f(this.s, en2.f(f2, v03, v04), pqb.v0(i2, kqbVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - gl.M(1.75f));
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
            f11 = me4.A(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(gl.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - gl.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), paint);
        canvas.restore();
        float M = gl.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - gl.M(6.0f);
        float f13 = (measureText / 2.0f) + M;
        float M2 = ((M + measureText) + gl.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M2 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M3 = f13 + gl.M(4.0f);
        float f14 = M - M3;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M, paddingTop2, (f14 * f5) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, gl.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, gl.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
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
            yc4.g(e, true);
        }
    }
}
