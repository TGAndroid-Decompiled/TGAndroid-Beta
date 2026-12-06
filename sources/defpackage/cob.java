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
public final class cob extends FrameLayout implements kvb {
    public int E;
    public final g99[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public rcb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final bob h;
    public final String[] n;
    public final int[] r;
    public final d99[] s;
    public final d99[] w;
    public final int[] x;
    public final int[] y;

    public cob(Context context, int i) {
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
        this.s = new d99[6];
        this.w = new d99[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new g99[2];
        this.H = 1.0f;
        String[] strArr = {fg6.M0(2131743910, null), fg6.M0(2131743909, null), fg6.M0(2131743914, null), fg6.M0(2131743911, null), fg6.M0(2131743913, null), fg6.M0(2131743912, null)};
        int i3 = svb.c9;
        int[] iArr = {i3, i3, i3, i3, svb.Y5, svb.d9};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(ul.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ul.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(ul.M(2.0f));
        bob bobVar = new bob(this, context);
        this.h = bobVar;
        this.a = svb.x0(null, svb.j5, false);
        bobVar.setMinValue(0);
        bobVar.setDrawDividers(false);
        boolean isEmpty = qh7.s1(i).I0.isEmpty();
        bobVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        bobVar.setAllItemsCount(i2);
        bobVar.setWrapSelectorWheel(true);
        bobVar.setFormatter(new aob(this));
        bobVar.setOnValueChangedListener(new aob(this));
        bobVar.setImportantForAccessibility(2);
        bobVar.setValue(fma.m(i));
        addView(bobVar, n0f.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], n0f.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        d99 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        ul.V3(this.F[0], true, 0.5f, true, false);
        ul.V3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final d99 a(int i) {
        int i2;
        d99[] d99VarArr = this.s;
        if (d99VarArr[i] == null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                i2 = 2131624244;
                            } else {
                                i2 = 2131624242;
                            }
                        } else {
                            i2 = 2131624241;
                        }
                    } else {
                        i2 = 2131624243;
                    }
                } else {
                    i2 = 2131623978;
                }
            } else {
                i2 = 2131624245;
            }
            d99VarArr[i] = new d99(i2, ul.M(28.0f), ul.M(28.0f), true, null);
            c(i);
        }
        return d99VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            d99 a = a(value);
            g99[] g99VarArr = this.F;
            if (a != null) {
                if (g99VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                g99VarArr[i].setAnimation(a);
                g99VarArr[i].d();
            } else {
                g99VarArr[i].a();
            }
            ul.V3(g99VarArr[this.E], false, 0.5f, true, true);
            ul.V3(g99VarArr[i], true, 0.5f, true, true);
            this.E = i;
            rcb rcbVar = new rcb(this, (byte) 20);
            this.L = rcbVar;
            ul.f3(rcbVar, 150L);
        }
    }

    public final void c(int i) {
        d99[] d99VarArr = this.s;
        if (d99VarArr[i] != null) {
            int f = qo2.f(0.9f, svb.x0(null, svb.d6, false), svb.x0(null, svb.c9, false));
            int i2 = svb.e9;
            int x0 = svb.x0(null, i2, false);
            d99 d99Var = d99VarArr[i];
            d99[] d99VarArr2 = this.w;
            d99 d99Var2 = d99VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (d99Var != d99Var2 || x0 != iArr2[i] || f != iArr[i]) {
                d99VarArr2[i] = d99Var;
                iArr2[i] = x0;
                iArr[i] = f;
                if (i == 2) {
                    d99VarArr[i].M(f, "Arrow");
                    d99VarArr[i].M(x0, "Box2");
                    d99VarArr[i].M(x0, "Box1");
                    return;
                }
                qwb.x(this, d99VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        bob bobVar = this.h;
        if (bobVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        g99[] g99VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    g99VarArr[0].invalidate();
                    g99VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                g99VarArr[0].invalidate();
                g99VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = svb.M6;
        int x0 = svb.x0(null, i, false);
        Paint paint = this.b;
        paint.setColor(x0);
        int x02 = svb.x0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(x02);
        int D = er8.D(16.0f, ul.M(21.0f) + ul.M(132.0f), getMeasuredWidth());
        int M = ul.M(21.0f);
        float f5 = M;
        float E2 = er8.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, D, getMeasuredHeight() - E);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[bobVar.getValue()];
            this.H = 1.0f;
            this.I = qo2.f(0.9f, svb.x0(null, svb.d6, false), svb.x0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[bobVar.getValue()] != this.J) {
                this.I = qo2.f(this.H, this.I, qo2.f(0.9f, svb.x0(null, svb.d6, false), svb.x0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[bobVar.getValue()];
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
        int i4 = svb.d6;
        int f8 = qo2.f(this.H, i3, qo2.f(0.9f, svb.x0(null, i4, false), svb.x0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint3);
        paint3.setColor(svb.x0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, D - ul.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-ul.M(1.0f), -ul.M(1.0f));
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(svb.x0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), ul.M(15.0f), paint3);
        float centerY = rectF.centerY() - ul.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + ul.M(23.0f) + 0.0f, centerY, rectF.right - ul.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + ul.M(6.0f);
        canvas.drawLine(rectF.left + ul.M(23.0f) + 0.0f, centerY2, rectF.right - ul.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            bob bobVar = this.h;
            int value = bobVar.getValue() + 1;
            setContentDescription(this.n[(value > bobVar.getMaxValue() || value < 0) ? 0 : 0]);
            bobVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int x0 = svb.x0(null, svb.j5, false);
        this.a = x0;
        bob bobVar = this.h;
        bobVar.setTextColor(x0);
        bobVar.invalidate();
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
