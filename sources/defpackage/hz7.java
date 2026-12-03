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
public class hz7 extends FrameLayout implements otb {
    public static final qra J;
    public static final qra K;
    public static final qra L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final rtb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final mva e;
    public float f;
    public final mva h;
    public float n;
    public final mva r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        qra qraVar = new qra(new qt7((byte) 4), new qt7((byte) 5));
        qraVar.c = 100.0f;
        J = qraVar;
        qra qraVar2 = new qra(new qt7((byte) 6), new qt7((byte) 7));
        qraVar2.c = 100.0f;
        K = qraVar2;
        qra qraVar3 = new qra(new qt7((byte) 8), new qt7((byte) 9));
        qraVar3.c = 100.0f;
        L = qraVar3;
    }

    public hz7(Context context, rtb rtbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new mva(this, J);
        this.h = new mva(this, K);
        this.r = new mva(this, L);
        float max = Math.max(2, ol.M(0.5f));
        this.w = max;
        this.x = ol.M(1.6667f);
        this.H = rtbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(ol.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, ol.M(6.0f), 0, 0);
    }

    public static void d(mva mvaVar, float f) {
        float f2 = f * 100.0f;
        nva nvaVar = mvaVar.m;
        if (nvaVar != null && f2 == ((float) nvaVar.i)) {
            return;
        }
        mvaVar.d();
        nva nvaVar2 = new nva(f2);
        nvaVar2.b(500.0f);
        nvaVar2.a(1.0f);
        nvaVar2.i = f2;
        mvaVar.m = nvaVar2;
        mvaVar.h();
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
        hashSet.add(Integer.valueOf(wtb.H6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.q7));
        hashSet.add(Integer.valueOf(wtb.k6));
        hashSet.add(Integer.valueOf(wtb.l6));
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
        int i = wtb.H6;
        rtb rtbVar = this.H;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(wtb.I6, rtbVar);
        float f2 = 0.0f;
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f3 = lo2.f(f, v0, v02);
        int i2 = wtb.q7;
        this.d.setColor(lo2.f(this.s, f3, wtb.v0(i2, rtbVar)));
        int v03 = wtb.v0(wtb.k6, rtbVar);
        int v04 = wtb.v0(wtb.l6, rtbVar);
        if (!this.E || this.G) {
            f2 = this.f;
        }
        setColor(lo2.f(this.s, lo2.f(f2, v03, v04), wtb.v0(i2, rtbVar)));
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
        int i = wtb.H6;
        rtb rtbVar = this.H;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(wtb.I6, rtbVar);
        if (this.E && !this.G) {
            f = 0.0f;
        } else {
            f = this.n;
        }
        int f6 = lo2.f(f, v0, v02);
        int i2 = wtb.q7;
        int f7 = lo2.f(this.s, f6, wtb.v0(i2, rtbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f7);
        int v03 = wtb.v0(wtb.k6, rtbVar);
        int v04 = wtb.v0(wtb.l6, rtbVar);
        if (this.E && !this.G) {
            f2 = 0.0f;
        } else {
            f2 = this.f;
        }
        int f8 = lo2.f(this.s, lo2.f(f2, v03, v04), wtb.v0(i2, rtbVar));
        Paint paint = this.c;
        paint.setColor(f8);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - ol.M(1.75f));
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
            f11 = ig4.A(1.0f, this.n, 0.25f, 0.75f);
        }
        float f12 = f11;
        float measureText = textPaint.measureText(this.b) * f12;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(ol.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - ol.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint);
        canvas.restore();
        float M = ol.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float width = ((getWidth() - strokeWidth) - getPaddingRight()) - ol.M(6.0f);
        float f13 = (measureText / 2.0f) + M;
        float M2 = ((M + measureText) + ol.M(10.0f)) - f13;
        if (z2) {
            f4 = this.n;
        } else {
            f4 = 1.0f;
        }
        canvas.drawLine((M2 * f4) + f13, paddingTop2, width, paddingTop2, paint);
        float M3 = f13 + ol.M(4.0f);
        float f14 = M - M3;
        if (z2) {
            f5 = this.n;
        } else {
            f5 = 1.0f;
        }
        canvas.drawLine(M, paddingTop2, (f14 * f5) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(f12, f12, ol.M(18.0f) + getPaddingLeft(), f10);
        canvas.drawText(this.b, ol.M(14.0f) + getPaddingLeft() + f3, f10, textPaint);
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
            ue4.g(e, true);
        }
    }
}
