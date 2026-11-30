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
public final class bjb extends FrameLayout implements hqb {
    public int E;
    public final m49[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public ibb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final ajb h;
    public final String[] n;
    public final int[] r;
    public final j49[] s;
    public final j49[] w;
    public final int[] x;
    public final int[] y;

    public bjb(Context context, int i) {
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
        this.s = new j49[6];
        this.w = new j49[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new m49[2];
        this.H = 1.0f;
        String[] strArr = {sc6.M0(2131743960, null), sc6.M0(2131743959, null), sc6.M0(2131743964, null), sc6.M0(2131743961, null), sc6.M0(2131743963, null), sc6.M0(2131743962, null)};
        int i3 = pqb.c9;
        int[] iArr = {i3, i3, i3, i3, pqb.Y5, pqb.d9};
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
        ajb ajbVar = new ajb(this, context);
        this.h = ajbVar;
        this.a = pqb.w0(null, pqb.j5, false);
        ajbVar.setMinValue(0);
        ajbVar.setDrawDividers(false);
        boolean isEmpty = ce7.s1(i).G0.isEmpty();
        ajbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        ajbVar.setAllItemsCount(i2);
        ajbVar.setWrapSelectorWheel(true);
        ajbVar.setFormatter(new zib(this));
        ajbVar.setOnValueChangedListener(new zib(this));
        ajbVar.setImportantForAccessibility(2);
        ajbVar.setValue(kha.m(i));
        addView(ajbVar, que.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], que.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        j49 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.H(a.e[0] - 1);
        }
        gl.U3(this.F[0], true, 0.5f, true, false);
        gl.U3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final j49 a(int i) {
        int i2;
        j49[] j49VarArr = this.s;
        if (j49VarArr[i] == null) {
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
            j49VarArr[i] = new j49(i2, gl.M(28.0f), gl.M(28.0f), true, null);
            c(i);
        }
        return j49VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            j49 a = a(value);
            m49[] m49VarArr = this.F;
            if (a != null) {
                if (m49VarArr[i].getVisibility() != 0) {
                    a.I(0, false, false);
                }
                m49VarArr[i].setAnimation(a);
                m49VarArr[i].d();
            } else {
                m49VarArr[i].a();
            }
            gl.U3(m49VarArr[this.E], false, 0.5f, true, true);
            gl.U3(m49VarArr[i], true, 0.5f, true, true);
            this.E = i;
            ibb ibbVar = new ibb(this, (byte) 11);
            this.L = ibbVar;
            gl.e3(ibbVar, 150L);
        }
    }

    public final void c(int i) {
        j49[] j49VarArr = this.s;
        if (j49VarArr[i] != null) {
            int f = en2.f(0.9f, pqb.w0(null, pqb.d6, false), pqb.w0(null, pqb.c9, false));
            int i2 = pqb.e9;
            int w0 = pqb.w0(null, i2, false);
            j49 j49Var = j49VarArr[i];
            j49[] j49VarArr2 = this.w;
            j49 j49Var2 = j49VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (j49Var != j49Var2 || w0 != iArr2[i] || f != iArr[i]) {
                j49VarArr2[i] = j49Var;
                iArr2[i] = w0;
                iArr[i] = f;
                if (i == 2) {
                    j49VarArr[i].L(f, "Arrow");
                    j49VarArr[i].L(w0, "Box2");
                    j49VarArr[i].L(w0, "Box1");
                    return;
                }
                nrb.x(this, j49VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int D;
        float f;
        super.onDraw(canvas);
        ajb ajbVar = this.h;
        if (ajbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        m49[] m49VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    m49VarArr[0].invalidate();
                    m49VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                m49VarArr[0].invalidate();
                m49VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = pqb.M6;
        int w0 = pqb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = pqb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = km8.B(16.0f, gl.M(21.0f) + gl.M(132.0f), getMeasuredWidth());
        int M = gl.M(21.0f);
        float f5 = M;
        float D2 = km8.D(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, D2, B, getMeasuredHeight() - D);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[ajbVar.getValue()];
            this.H = 1.0f;
            this.I = en2.f(0.9f, pqb.w0(null, pqb.d6, false), pqb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[ajbVar.getValue()] != this.J) {
                this.I = en2.f(this.H, this.I, en2.f(0.9f, pqb.w0(null, pqb.d6, false), pqb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[ajbVar.getValue()];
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
        int i4 = pqb.d6;
        int f8 = en2.f(this.H, i3, en2.f(0.9f, pqb.w0(null, i4, false), pqb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint3.setColor(pqb.w0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, D2, B - gl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-gl.M(1.0f), -gl.M(1.0f));
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(pqb.w0(null, i, false));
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
            ajb ajbVar = this.h;
            int value = ajbVar.getValue() + 1;
            setContentDescription(this.n[(value > ajbVar.getMaxValue() || value < 0) ? 0 : 0]);
            ajbVar.a(true);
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
        int w0 = pqb.w0(null, pqb.j5, false);
        this.a = w0;
        ajb ajbVar = this.h;
        ajbVar.setTextColor(w0);
        ajbVar.invalidate();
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
