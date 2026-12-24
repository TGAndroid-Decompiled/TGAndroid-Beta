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
public final class v0c extends FrameLayout implements e8c {
    public int H;
    public final yj9[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public vub O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final u0c h;
    public final String[] n;
    public final int[] r;
    public final vj9[] s;
    public final vj9[] w;
    public final int[] x;
    public final int[] y;

    public v0c(Context context, int i) {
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
        this.s = new vj9[6];
        this.w = new vj9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new yj9[2];
        this.K = 1.0f;
        String[] strArr = {xo6.M0(2131743761, null), xo6.M0(2131743760, null), xo6.M0(2131743765, null), xo6.M0(2131743762, null), xo6.M0(2131743764, null), xo6.M0(2131743763, null)};
        int i3 = l8c.W8;
        int[] iArr = {i3, i3, i3, i3, l8c.S5, l8c.X8};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cn.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(cn.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(cn.M(2.0f));
        u0c u0cVar = new u0c(this, context);
        this.h = u0cVar;
        this.a = l8c.v0(null, l8c.d5, false);
        u0cVar.setMinValue(0);
        u0cVar.setDrawDividers(false);
        boolean isEmpty = pq7.v1(i).L0.isEmpty();
        u0cVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        u0cVar.setAllItemsCount(i2);
        u0cVar.setWrapSelectorWheel(true);
        u0cVar.setFormatter(new t0c(this));
        u0cVar.setOnValueChangedListener(new t0c(this));
        u0cVar.setImportantForAccessibility(2);
        u0cVar.setValue(yxa.m(i));
        addView(u0cVar, mgf.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.I[i4] = new ImageView(context);
            addView(this.I[i4], mgf.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        vj9 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        cn.X3(this.I[0], true, 0.5f, true, false);
        cn.X3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final vj9 a(int i) {
        int i2;
        vj9[] vj9VarArr = this.s;
        if (vj9VarArr[i] == null) {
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
            vj9VarArr[i] = new vj9(i2, cn.M(28.0f), cn.M(28.0f), true, null);
            c(i);
        }
        return vj9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O == null && this.N != (value = this.h.getValue())) {
            this.N = value;
            int i = (this.H + 1) % 2;
            vj9 a = a(value);
            yj9[] yj9VarArr = this.I;
            if (a != null) {
                if (yj9VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                yj9VarArr[i].setAnimation(a);
                yj9VarArr[i].d();
            } else {
                yj9VarArr[i].a();
            }
            cn.X3(yj9VarArr[this.H], false, 0.5f, true, true);
            cn.X3(yj9VarArr[i], true, 0.5f, true, true);
            this.H = i;
            vub vubVar = new vub(this, (byte) 6);
            this.O = vubVar;
            cn.h3(vubVar, 150L);
        }
    }

    public final void c(int i) {
        vj9[] vj9VarArr = this.s;
        if (vj9VarArr[i] != null) {
            int f = or2.f(0.9f, l8c.v0(null, l8c.X5, false), l8c.v0(null, l8c.W8, false));
            int i2 = l8c.Y8;
            int v0 = l8c.v0(null, i2, false);
            vj9 vj9Var = vj9VarArr[i];
            vj9[] vj9VarArr2 = this.w;
            vj9 vj9Var2 = vj9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (vj9Var != vj9Var2 || v0 != iArr2[i] || f != iArr[i]) {
                vj9VarArr2[i] = vj9Var;
                iArr2[i] = v0;
                iArr[i] = f;
                if (i == 2) {
                    vj9VarArr[i].M(f, "Arrow");
                    vj9VarArr[i].M(v0, "Box2");
                    vj9VarArr[i].M(v0, "Box1");
                    return;
                }
                n9c.x(this, vj9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        u0c u0cVar = this.h;
        if (u0cVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.J;
        yj9[] yj9VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    yj9VarArr[0].invalidate();
                    yj9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                yj9VarArr[0].invalidate();
                yj9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = l8c.G6;
        int v0 = l8c.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = l8c.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = j19.C(16.0f, cn.M(21.0f) + cn.M(132.0f), getMeasuredWidth());
        int M = cn.M(21.0f);
        float f5 = M;
        float E2 = j19.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, C, getMeasuredHeight() - E);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[u0cVar.getValue()];
            this.K = 1.0f;
            this.L = or2.f(0.9f, l8c.v0(null, l8c.X5, false), l8c.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[u0cVar.getValue()] != this.M) {
                this.L = or2.f(this.K, this.L, or2.f(0.9f, l8c.v0(null, l8c.X5, false), l8c.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[u0cVar.getValue()];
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
        int i4 = l8c.X5;
        int f8 = or2.f(this.K, i3, or2.f(0.9f, l8c.v0(null, i4, false), l8c.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint3);
        paint3.setColor(l8c.v0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, C - cn.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-cn.M(1.0f), -cn.M(1.0f));
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(l8c.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), cn.M(15.0f), paint3);
        float centerY = rectF.centerY() - cn.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + cn.M(23.0f) + 0.0f, centerY, rectF.right - cn.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + cn.M(6.0f);
        canvas.drawLine(rectF.left + cn.M(23.0f) + 0.0f, centerY2, rectF.right - cn.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            u0c u0cVar = this.h;
            int value = u0cVar.getValue() + 1;
            setContentDescription(this.n[(value > u0cVar.getMaxValue() || value < 0) ? 0 : 0]);
            u0cVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = l8c.v0(null, l8c.d5, false);
        this.a = v0;
        u0c u0cVar = this.h;
        u0cVar.setTextColor(v0);
        u0cVar.invalidate();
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
