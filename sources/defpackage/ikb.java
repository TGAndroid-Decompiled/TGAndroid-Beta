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
public final class ikb extends FrameLayout implements qrb {
    public int E;
    public final s59[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public qbb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final hkb h;
    public final String[] n;
    public final int[] r;
    public final p59[] s;
    public final p59[] w;
    public final int[] x;
    public final int[] y;

    public ikb(Context context, int i) {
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
        this.s = new p59[6];
        this.w = new p59[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new s59[2];
        this.H = 1.0f;
        String[] strArr = {xd6.M0(2131743960, null), xd6.M0(2131743959, null), xd6.M0(2131743964, null), xd6.M0(2131743961, null), xd6.M0(2131743963, null), xd6.M0(2131743962, null)};
        int i3 = xrb.c9;
        int[] iArr = {i3, i3, i3, i3, xrb.Y5, xrb.d9};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hl.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hl.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(hl.M(2.0f));
        hkb hkbVar = new hkb(this, context);
        this.h = hkbVar;
        this.a = xrb.w0(null, xrb.j5, false);
        hkbVar.setMinValue(0);
        hkbVar.setDrawDividers(false);
        boolean isEmpty = ef7.s1(i).G0.isEmpty();
        hkbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        hkbVar.setAllItemsCount(i2);
        hkbVar.setWrapSelectorWheel(true);
        hkbVar.setFormatter(new gkb(this));
        hkbVar.setOnValueChangedListener(new gkb(this));
        hkbVar.setImportantForAccessibility(2);
        hkbVar.setValue(qia.m(i));
        addView(hkbVar, rwe.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], rwe.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        p59 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.H(a.e[0] - 1);
        }
        hl.U3(this.F[0], true, 0.5f, true, false);
        hl.U3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final p59 a(int i) {
        int i2;
        p59[] p59VarArr = this.s;
        if (p59VarArr[i] == null) {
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
            p59VarArr[i] = new p59(i2, hl.M(28.0f), hl.M(28.0f), true, null);
            c(i);
        }
        return p59VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            p59 a = a(value);
            s59[] s59VarArr = this.F;
            if (a != null) {
                if (s59VarArr[i].getVisibility() != 0) {
                    a.I(0, false, false);
                }
                s59VarArr[i].setAnimation(a);
                s59VarArr[i].d();
            } else {
                s59VarArr[i].a();
            }
            hl.U3(s59VarArr[this.E], false, 0.5f, true, true);
            hl.U3(s59VarArr[i], true, 0.5f, true, true);
            this.E = i;
            qbb qbbVar = new qbb(this, (byte) 12);
            this.L = qbbVar;
            hl.e3(qbbVar, 150L);
        }
    }

    public final void c(int i) {
        p59[] p59VarArr = this.s;
        if (p59VarArr[i] != null) {
            int f = fn2.f(0.9f, xrb.w0(null, xrb.d6, false), xrb.w0(null, xrb.c9, false));
            int i2 = xrb.e9;
            int w0 = xrb.w0(null, i2, false);
            p59 p59Var = p59VarArr[i];
            p59[] p59VarArr2 = this.w;
            p59 p59Var2 = p59VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (p59Var != p59Var2 || w0 != iArr2[i] || f != iArr[i]) {
                p59VarArr2[i] = p59Var;
                iArr2[i] = w0;
                iArr[i] = f;
                if (i == 2) {
                    p59VarArr[i].L(f, "Arrow");
                    p59VarArr[i].L(w0, "Box2");
                    p59VarArr[i].L(w0, "Box1");
                    return;
                }
                vsb.x(this, p59VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int D;
        float f;
        super.onDraw(canvas);
        hkb hkbVar = this.h;
        if (hkbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        s59[] s59VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    s59VarArr[0].invalidate();
                    s59VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                s59VarArr[0].invalidate();
                s59VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = xrb.M6;
        int w0 = xrb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = xrb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = tn8.B(16.0f, hl.M(21.0f) + hl.M(132.0f), getMeasuredWidth());
        int M = hl.M(21.0f);
        float f5 = M;
        float D2 = tn8.D(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, D2, B, getMeasuredHeight() - D);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[hkbVar.getValue()];
            this.H = 1.0f;
            this.I = fn2.f(0.9f, xrb.w0(null, xrb.d6, false), xrb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[hkbVar.getValue()] != this.J) {
                this.I = fn2.f(this.H, this.I, fn2.f(0.9f, xrb.w0(null, xrb.d6, false), xrb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[hkbVar.getValue()];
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
        int i4 = xrb.d6;
        int f8 = fn2.f(this.H, i3, fn2.f(0.9f, xrb.w0(null, i4, false), xrb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint3);
        paint3.setColor(xrb.w0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, D2, B - hl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-hl.M(1.0f), -hl.M(1.0f));
        canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(xrb.w0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), hl.M(15.0f), paint3);
        float centerY = rectF.centerY() - hl.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + hl.M(23.0f) + 0.0f, centerY, rectF.right - hl.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + hl.M(6.0f);
        canvas.drawLine(rectF.left + hl.M(23.0f) + 0.0f, centerY2, rectF.right - hl.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            hkb hkbVar = this.h;
            int value = hkbVar.getValue() + 1;
            setContentDescription(this.n[(value > hkbVar.getMaxValue() || value < 0) ? 0 : 0]);
            hkbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int w0 = xrb.w0(null, xrb.j5, false);
        this.a = w0;
        hkb hkbVar = this.h;
        hkbVar.setTextColor(w0);
        hkbVar.invalidate();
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
