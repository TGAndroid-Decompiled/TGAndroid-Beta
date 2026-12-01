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
public class sy7 extends FrameLayout implements xsb {
    public static final bra J;
    public static final bra K;
    public static final bra L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final atb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final uua e;
    public float f;
    public final uua h;
    public float n;
    public final uua r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        bra braVar = new bra(new bt7((byte) 5), new bt7((byte) 6));
        braVar.c = 100.0f;
        J = braVar;
        bra braVar2 = new bra(new bt7((byte) 7), new bt7((byte) 8));
        braVar2.c = 100.0f;
        K = braVar2;
        bra braVar3 = new bra(new bt7((byte) 9), new bt7((byte) 10));
        braVar3.c = 100.0f;
        L = braVar3;
    }

    public sy7(Context context, atb atbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new uua(this, J);
        this.h = new uua(this, K);
        this.r = new uua(this, L);
        float max = Math.max(2, gl.M(0.5f));
        this.w = max;
        this.x = gl.M(1.6667f);
        this.H = atbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(gl.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, gl.M(6.0f), 0, 0);
    }

    public static void d(uua uuaVar, float f) {
        float f2 = f * 100.0f;
        vua vuaVar = uuaVar.m;
        if (vuaVar != null && f2 == ((float) vuaVar.i)) {
            return;
        }
        uuaVar.d();
        vua vuaVar2 = new vua(f2);
        vuaVar2.b(500.0f);
        vuaVar2.a(1.0f);
        vuaVar2.i = f2;
        uuaVar.m = vuaVar2;
        uuaVar.h();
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
        hashSet.add(Integer.valueOf(etb.H6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.q7));
        hashSet.add(Integer.valueOf(etb.k6));
        hashSet.add(Integer.valueOf(etb.l6));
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
        int i = etb.H6;
        atb atbVar = this.H;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.I6, atbVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = yn2.f(f, v0, v02);
        int i2 = etb.q7;
        this.d.setColor(yn2.f(this.s, f3, etb.v0(i2, atbVar)));
        int v03 = etb.v0(etb.k6, atbVar);
        int v04 = etb.v0(etb.l6, atbVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(yn2.f(this.s, yn2.f(f2, v03, v04), etb.v0(i2, atbVar)));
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
        int i = etb.H6;
        atb atbVar = this.H;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.I6, atbVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = yn2.f(f, v0, v02);
        int i2 = etb.q7;
        int f7 = yn2.f(this.s, f6, etb.v0(i2, atbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int v03 = etb.v0(etb.k6, atbVar);
        int v04 = etb.v0(etb.l6, atbVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = yn2.f(this.s, yn2.f(f2, v03, v04), etb.v0(i2, atbVar));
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
            f11 = nf4.A(1.0f, this.n, 0.25f, 0.75f);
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
            zd4.g(e, true);
        }
    }
}
