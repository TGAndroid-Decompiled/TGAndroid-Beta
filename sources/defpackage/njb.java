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
public final class njb extends FrameLayout implements tue {
    public int H;
    public final d79[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public ocb O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final mjb h;
    public final String[] n;
    public final int[] r;
    public final a79[] s;
    public final a79[] w;
    public final int[] x;
    public final int[] y;

    public njb(Context context, int i) {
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
        this.s = new a79[6];
        this.w = new a79[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new d79[2];
        this.K = 1.0f;
        String[] strArr = {rf6.M0(2131743728, null), rf6.M0(2131743727, null), rf6.M0(2131743732, null), rf6.M0(2131743729, null), rf6.M0(2131743731, null), rf6.M0(2131743730, null)};
        int i3 = ave.W8;
        int[] iArr = {i3, i3, i3, i3, ave.S5, ave.X8};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pm.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pm.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(pm.M(2.0f));
        mjb mjbVar = new mjb(this, context);
        this.h = mjbVar;
        this.a = ave.v0(null, ave.d5, false);
        mjbVar.setMinValue(0);
        mjbVar.setDrawDividers(false);
        boolean isEmpty = gg7.w1(i).L0.isEmpty();
        mjbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        mjbVar.setAllItemsCount(i2);
        mjbVar.setWrapSelectorWheel(true);
        mjbVar.setFormatter(new ljb(this));
        mjbVar.setOnValueChangedListener(new ljb(this));
        mjbVar.setImportantForAccessibility(2);
        mjbVar.setValue(oia.m(i));
        addView(mjbVar, g2i.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.I[i4] = new ImageView(context);
            addView(this.I[i4], g2i.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        a79 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        pm.Y3(this.I[0], true, 0.5f, true, false);
        pm.Y3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final a79 a(int i) {
        int i2;
        a79[] a79VarArr = this.s;
        if (a79VarArr[i] == null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                i2 = 2131624258;
                            } else {
                                i2 = 2131624256;
                            }
                        } else {
                            i2 = 2131624255;
                        }
                    } else {
                        i2 = 2131624257;
                    }
                } else {
                    i2 = 2131623978;
                }
            } else {
                i2 = 2131624259;
            }
            a79VarArr[i] = new a79(i2, pm.M(28.0f), pm.M(28.0f), true, null);
            c(i);
        }
        return a79VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O == null && this.N != (value = this.h.getValue())) {
            this.N = value;
            int i = (this.H + 1) % 2;
            a79 a = a(value);
            d79[] d79VarArr = this.I;
            if (a != null) {
                if (d79VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                d79VarArr[i].setAnimation(a);
                d79VarArr[i].d();
            } else {
                d79VarArr[i].a();
            }
            pm.Y3(d79VarArr[this.H], false, 0.5f, true, true);
            pm.Y3(d79VarArr[i], true, 0.5f, true, true);
            this.H = i;
            ocb ocbVar = new ocb(this, (byte) 8);
            this.O = ocbVar;
            pm.i3(ocbVar, 150L);
        }
    }

    public final void c(int i) {
        a79[] a79VarArr = this.s;
        if (a79VarArr[i] != null) {
            int f = en2.f(0.9f, ave.v0(null, ave.X5, false), ave.v0(null, ave.W8, false));
            int i2 = ave.Y8;
            int v0 = ave.v0(null, i2, false);
            a79 a79Var = a79VarArr[i];
            a79[] a79VarArr2 = this.w;
            a79 a79Var2 = a79VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (a79Var != a79Var2 || v0 != iArr2[i] || f != iArr[i]) {
                a79VarArr2[i] = a79Var;
                iArr2[i] = v0;
                iArr[i] = f;
                if (i == 2) {
                    a79VarArr[i].M(f, "Arrow");
                    a79VarArr[i].M(v0, "Box2");
                    a79VarArr[i].M(v0, "Box1");
                    return;
                }
                bwe.x(this, a79VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        mjb mjbVar = this.h;
        if (mjbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.J;
        d79[] d79VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    d79VarArr[0].invalidate();
                    d79VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                d79VarArr[0].invalidate();
                d79VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = ave.G6;
        int v0 = ave.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = ave.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = qp8.C(16.0f, pm.M(21.0f) + pm.M(132.0f), getMeasuredWidth());
        int M = pm.M(21.0f);
        float f5 = M;
        float E2 = qp8.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, C, getMeasuredHeight() - E);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[mjbVar.getValue()];
            this.K = 1.0f;
            this.L = en2.f(0.9f, ave.v0(null, ave.X5, false), ave.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[mjbVar.getValue()] != this.M) {
                this.L = en2.f(this.K, this.L, en2.f(0.9f, ave.v0(null, ave.X5, false), ave.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[mjbVar.getValue()];
            }
        }
        float f6 = this.K;
        if (f6 != f) {
            float f7 = f6 + 0.16f;
            this.K = f7;
            if (f7 > f) {
                this.K = f;
            } else {
                invalidate();
            }
        }
        int i3 = this.L;
        int i4 = ave.X5;
        int f8 = en2.f(this.K, i3, en2.f(0.9f, ave.v0(null, i4, false), ave.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint3);
        paint3.setColor(ave.v0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, C - pm.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-pm.M(1.0f), -pm.M(1.0f));
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(ave.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), pm.M(15.0f), paint3);
        float centerY = rectF.centerY() - pm.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + pm.M(23.0f) + 0.0f, centerY, rectF.right - pm.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + pm.M(6.0f);
        canvas.drawLine(rectF.left + pm.M(23.0f) + 0.0f, centerY2, rectF.right - pm.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            mjb mjbVar = this.h;
            int value = mjbVar.getValue() + 1;
            setContentDescription(this.n[(value > mjbVar.getMaxValue() || value < 0) ? 0 : 0]);
            mjbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = ave.v0(null, ave.d5, false);
        this.a = v0;
        mjb mjbVar = this.h;
        mjbVar.setTextColor(v0);
        mjbVar.invalidate();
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
