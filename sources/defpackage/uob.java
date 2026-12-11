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
public final class uob extends FrameLayout implements bwb {
    public int E;
    public final ca9[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public lab L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final tob h;
    public final String[] n;
    public final int[] r;
    public final z99[] s;
    public final z99[] w;
    public final int[] x;
    public final int[] y;

    public uob(Context context, int i) {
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
        this.s = new z99[6];
        this.w = new z99[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new ca9[2];
        this.H = 1.0f;
        String[] strArr = {jh6.M0(2131743887, null), jh6.M0(2131743886, null), jh6.M0(2131743891, null), jh6.M0(2131743888, null), jh6.M0(2131743890, null), jh6.M0(2131743889, null)};
        int i3 = jwb.c9;
        int[] iArr = {i3, i3, i3, i3, jwb.Y5, jwb.d9};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(am.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(am.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(am.M(2.0f));
        tob tobVar = new tob(this, context);
        this.h = tobVar;
        this.a = jwb.x0(null, jwb.j5, false);
        tobVar.setMinValue(0);
        tobVar.setDrawDividers(false);
        boolean isEmpty = li7.s1(i).I0.isEmpty();
        tobVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        tobVar.setAllItemsCount(i2);
        tobVar.setWrapSelectorWheel(true);
        tobVar.setFormatter(new sob(this));
        tobVar.setOnValueChangedListener(new sob(this));
        tobVar.setImportantForAccessibility(2);
        tobVar.setValue(uma.m(i));
        addView(tobVar, b1f.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], b1f.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        z99 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        am.W3(this.F[0], true, 0.5f, true, false);
        am.W3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final z99 a(int i) {
        int i2;
        z99[] z99VarArr = this.s;
        if (z99VarArr[i] == null) {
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
            z99VarArr[i] = new z99(i2, am.M(28.0f), am.M(28.0f), true, null);
            c(i);
        }
        return z99VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            z99 a = a(value);
            ca9[] ca9VarArr = this.F;
            if (a != null) {
                if (ca9VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                ca9VarArr[i].setAnimation(a);
                ca9VarArr[i].d();
            } else {
                ca9VarArr[i].a();
            }
            am.W3(ca9VarArr[this.E], false, 0.5f, true, true);
            am.W3(ca9VarArr[i], true, 0.5f, true, true);
            this.E = i;
            lab labVar = new lab(this, (byte) 24);
            this.L = labVar;
            am.g3(labVar, 150L);
        }
    }

    public final void c(int i) {
        z99[] z99VarArr = this.s;
        if (z99VarArr[i] != null) {
            int f = vo2.f(0.9f, jwb.x0(null, jwb.d6, false), jwb.x0(null, jwb.c9, false));
            int i2 = jwb.e9;
            int x0 = jwb.x0(null, i2, false);
            z99 z99Var = z99VarArr[i];
            z99[] z99VarArr2 = this.w;
            z99 z99Var2 = z99VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (z99Var != z99Var2 || x0 != iArr2[i] || f != iArr[i]) {
                z99VarArr2[i] = z99Var;
                iArr2[i] = x0;
                iArr[i] = f;
                if (i == 2) {
                    z99VarArr[i].M(f, "Arrow");
                    z99VarArr[i].M(x0, "Box2");
                    z99VarArr[i].M(x0, "Box1");
                    return;
                }
                hxb.x(this, z99VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        tob tobVar = this.h;
        if (tobVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        ca9[] ca9VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    ca9VarArr[0].invalidate();
                    ca9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                ca9VarArr[0].invalidate();
                ca9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = jwb.M6;
        int x0 = jwb.x0(null, i, false);
        Paint paint = this.b;
        paint.setColor(x0);
        int x02 = jwb.x0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(x02);
        int D = zr8.D(16.0f, am.M(21.0f) + am.M(132.0f), getMeasuredWidth());
        int M = am.M(21.0f);
        float f5 = M;
        float E2 = zr8.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, D, getMeasuredHeight() - E);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[tobVar.getValue()];
            this.H = 1.0f;
            this.I = vo2.f(0.9f, jwb.x0(null, jwb.d6, false), jwb.x0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[tobVar.getValue()] != this.J) {
                this.I = vo2.f(this.H, this.I, vo2.f(0.9f, jwb.x0(null, jwb.d6, false), jwb.x0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[tobVar.getValue()];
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
        int i4 = jwb.d6;
        int f8 = vo2.f(this.H, i3, vo2.f(0.9f, jwb.x0(null, i4, false), jwb.x0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint3);
        paint3.setColor(jwb.x0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, D - am.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-am.M(1.0f), -am.M(1.0f));
        canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(jwb.x0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), am.M(15.0f), paint3);
        float centerY = rectF.centerY() - am.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + am.M(23.0f) + 0.0f, centerY, rectF.right - am.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + am.M(6.0f);
        canvas.drawLine(rectF.left + am.M(23.0f) + 0.0f, centerY2, rectF.right - am.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            tob tobVar = this.h;
            int value = tobVar.getValue() + 1;
            setContentDescription(this.n[(value > tobVar.getMaxValue() || value < 0) ? 0 : 0]);
            tobVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int x0 = jwb.x0(null, jwb.j5, false);
        this.a = x0;
        tob tobVar = this.h;
        tobVar.setTextColor(x0);
        tobVar.invalidate();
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
