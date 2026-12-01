package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class olb extends FrameLayout implements xsb {
    public int E;
    public final w69[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public pbb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final nlb h;
    public final String[] n;
    public final int[] r;
    public final t69[] s;
    public final t69[] w;
    public final int[] x;
    public final int[] y;

    public olb(Context context, int i) {
        super(context);
        int i2;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = r7;
        this.r = r8;
        this.s = new t69[6];
        this.w = new t69[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new w69[2];
        this.H = 1.0f;
        String[] strArr = {ue6.M0(2131743958, null), ue6.M0(2131743957, null), ue6.M0(2131743962, null), ue6.M0(2131743959, null), ue6.M0(2131743961, null), ue6.M0(2131743960, null)};
        int i3 = etb.c9;
        int[] iArr = {i3, i3, i3, i3, etb.Y5, etb.d9};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(gl.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(gl.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(gl.M(2.0f));
        nlb nlbVar = new nlb(this, context);
        this.h = nlbVar;
        this.a = etb.w0(null, etb.j5, false);
        nlbVar.setMinValue(0);
        nlbVar.setDrawDividers(false);
        boolean isEmpty = fg7.s1(i).G0.isEmpty();
        nlbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        nlbVar.setAllItemsCount(i2);
        nlbVar.setWrapSelectorWheel(true);
        nlbVar.setFormatter(new mlb(this));
        nlbVar.setOnValueChangedListener(new mlb(this));
        nlbVar.setImportantForAccessibility(2);
        nlbVar.setValue(wja.m(i));
        addView(nlbVar, vxe.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], vxe.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        t69 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.H(a.e[0] - 1);
        }
        gl.U3(this.F[0], true, 0.5f, true, false);
        gl.U3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final t69 a(int i) {
        int i2;
        t69[] t69VarArr = this.s;
        if (t69VarArr[i] == null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                i2 = 2131624243;
                            } else {
                                i2 = 2131624241;
                            }
                        } else {
                            i2 = 2131624240;
                        }
                    } else {
                        i2 = 2131624242;
                    }
                } else {
                    i2 = 2131623978;
                }
            } else {
                i2 = 2131624244;
            }
            t69VarArr[i] = new t69(i2, gl.M(28.0f), gl.M(28.0f), true, null);
            c(i);
        }
        return t69VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            t69 a = a(value);
            w69[] w69VarArr = this.F;
            if (a != null) {
                if (w69VarArr[i].getVisibility() != 0) {
                    a.I(0, false, false);
                }
                w69VarArr[i].setAnimation(a);
                w69VarArr[i].d();
            } else {
                w69VarArr[i].a();
            }
            gl.U3(w69VarArr[this.E], false, 0.5f, true, true);
            gl.U3(w69VarArr[i], true, 0.5f, true, true);
            this.E = i;
            pbb pbbVar = new pbb(this, (byte) 16);
            this.L = pbbVar;
            gl.e3(pbbVar, 150L);
        }
    }

    public final void c(int i) {
        t69[] t69VarArr = this.s;
        if (t69VarArr[i] != null) {
            int f = yn2.f(0.9f, etb.w0(null, etb.d6, false), etb.w0(null, etb.c9, false));
            int i2 = etb.e9;
            int w0 = etb.w0(null, i2, false);
            t69 t69Var = t69VarArr[i];
            t69[] t69VarArr2 = this.w;
            t69 t69Var2 = t69VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (t69Var != t69Var2 || w0 != iArr2[i] || f != iArr[i]) {
                t69VarArr2[i] = t69Var;
                iArr2[i] = w0;
                iArr[i] = f;
                if (i == 2) {
                    t69VarArr[i].L(f, "Arrow");
                    t69VarArr[i].L(w0, "Box2");
                    t69VarArr[i].L(w0, "Box1");
                    return;
                }
                cub.x(this, t69VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int D;
        float f;
        super.onDraw(canvas);
        nlb nlbVar = this.h;
        if (nlbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        w69[] w69VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    w69VarArr[0].invalidate();
                    w69VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                w69VarArr[0].invalidate();
                w69VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = etb.M6;
        int w0 = etb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = etb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = zo8.B(16.0f, gl.M(21.0f) + gl.M(132.0f), getMeasuredWidth());
        int M = gl.M(21.0f);
        float f5 = M;
        float D2 = zo8.D(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, D2, B, getMeasuredHeight() - D);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[nlbVar.getValue()];
            this.H = 1.0f;
            this.I = yn2.f(0.9f, etb.w0(null, etb.d6, false), etb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[nlbVar.getValue()] != this.J) {
                this.I = yn2.f(this.H, this.I, yn2.f(0.9f, etb.w0(null, etb.d6, false), etb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[nlbVar.getValue()];
            }
        }
        float f6 = this.H;
        if (f6 != f) {
            float f7 = f6 + 0.16f;
            this.H = f7;
            if (f7 > f) {
                this.H = f;
            } else {
                invalidate();
            }
        }
        int i3 = this.I;
        int i4 = etb.d6;
        int f8 = yn2.f(this.H, i3, yn2.f(0.9f, etb.w0(null, i4, false), etb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint3.setColor(etb.w0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, D2, B - gl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-gl.M(1.0f), -gl.M(1.0f));
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(etb.w0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), gl.M(15.0f), paint3);
        float centerY = rectF.centerY() - gl.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + gl.M(23.0f) + 0.0f, centerY, rectF.right - gl.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + gl.M(6.0f);
        canvas.drawLine(rectF.left + gl.M(23.0f) + 0.0f, centerY2, rectF.right - gl.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            nlb nlbVar = this.h;
            int value = nlbVar.getValue() + 1;
            setContentDescription(this.n[(value > nlbVar.getMaxValue() || value < 0) ? 0 : 0]);
            nlbVar.a(true);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setContentDescription(this.n[this.h.getValue()]);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, null));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int w0 = etb.w0(null, etb.j5, false);
        this.a = w0;
        nlb nlbVar = this.h;
        nlbVar.setTextColor(w0);
        nlbVar.invalidate();
    }

    @Override
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
