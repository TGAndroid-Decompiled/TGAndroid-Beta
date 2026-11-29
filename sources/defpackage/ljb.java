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
public final class ljb extends FrameLayout implements tqb {
    public int E;
    public final t49[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public bab L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final kjb h;
    public final String[] n;
    public final int[] r;
    public final q49[] s;
    public final q49[] w;
    public final int[] x;
    public final int[] y;

    public ljb(Context context, int i) {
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
        this.s = new q49[6];
        this.w = new q49[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new t49[2];
        this.H = 1.0f;
        String[] strArr = {nd6.M0(2131743936, null), nd6.M0(2131743935, null), nd6.M0(2131743940, null), nd6.M0(2131743937, null), nd6.M0(2131743939, null), nd6.M0(2131743938, null)};
        int i3 = brb.c9;
        int[] iArr = {i3, i3, i3, i3, brb.Y5, brb.d9};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hm.L(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hm.L(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(hm.L(2.0f));
        kjb kjbVar = new kjb(this, context);
        this.h = kjbVar;
        this.a = brb.w0(null, brb.j5, false);
        kjbVar.setMinValue(0);
        kjbVar.setDrawDividers(false);
        boolean isEmpty = ye7.t1(i).G0.isEmpty();
        kjbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        kjbVar.setAllItemsCount(i2);
        kjbVar.setWrapSelectorWheel(true);
        kjbVar.setFormatter(new jjb(this));
        kjbVar.setOnValueChangedListener(new jjb(this));
        kjbVar.setImportantForAccessibility(2);
        kjbVar.setValue(rha.m(i));
        addView(kjbVar, dve.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], dve.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        q49 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.H(a.e[0] - 1);
        }
        hm.T3(this.F[0], true, 0.5f, true, false);
        hm.T3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final q49 a(int i) {
        int i2;
        q49[] q49VarArr = this.s;
        if (q49VarArr[i] == null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                i2 = 2131624241;
                            } else {
                                i2 = 2131624239;
                            }
                        } else {
                            i2 = 2131624238;
                        }
                    } else {
                        i2 = 2131624240;
                    }
                } else {
                    i2 = 2131623978;
                }
            } else {
                i2 = 2131624242;
            }
            q49VarArr[i] = new q49(i2, hm.L(28.0f), hm.L(28.0f), true, null);
            c(i);
        }
        return q49VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            q49 a = a(value);
            t49[] t49VarArr = this.F;
            if (a != null) {
                if (t49VarArr[i].getVisibility() != 0) {
                    a.I(0, false, false);
                }
                t49VarArr[i].setAnimation(a);
                t49VarArr[i].d();
            } else {
                t49VarArr[i].a();
            }
            hm.T3(t49VarArr[this.E], false, 0.5f, true, true);
            hm.T3(t49VarArr[i], true, 0.5f, true, true);
            this.E = i;
            bab babVar = new bab(this, (byte) 13);
            this.L = babVar;
            hm.d3(babVar, 150L);
        }
    }

    public final void c(int i) {
        q49[] q49VarArr = this.s;
        if (q49VarArr[i] != null) {
            int f = co2.f(0.9f, brb.w0(null, brb.d6, false), brb.w0(null, brb.c9, false));
            int i2 = brb.e9;
            int w0 = brb.w0(null, i2, false);
            q49 q49Var = q49VarArr[i];
            q49[] q49VarArr2 = this.w;
            q49 q49Var2 = q49VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (q49Var != q49Var2 || w0 != iArr2[i] || f != iArr[i]) {
                q49VarArr2[i] = q49Var;
                iArr2[i] = w0;
                iArr[i] = f;
                if (i == 2) {
                    q49VarArr[i].L(f, "Arrow");
                    q49VarArr[i].L(w0, "Box2");
                    q49VarArr[i].L(w0, "Box1");
                    return;
                }
                asb.x(this, q49VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int D;
        float f;
        super.onDraw(canvas);
        kjb kjbVar = this.h;
        if (kjbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        t49[] t49VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    t49VarArr[0].invalidate();
                    t49VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                t49VarArr[0].invalidate();
                t49VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = brb.M6;
        int w0 = brb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = brb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = um8.B(16.0f, hm.L(21.0f) + hm.L(132.0f), getMeasuredWidth());
        int L = hm.L(21.0f);
        float f5 = L;
        float D2 = um8.D(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, D2, B, getMeasuredHeight() - D);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[kjbVar.getValue()];
            this.H = 1.0f;
            this.I = co2.f(0.9f, brb.w0(null, brb.d6, false), brb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[kjbVar.getValue()] != this.J) {
                this.I = co2.f(this.H, this.I, co2.f(0.9f, brb.w0(null, brb.d6, false), brb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[kjbVar.getValue()];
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
        int i4 = brb.d6;
        int f8 = co2.f(this.H, i3, co2.f(0.9f, brb.w0(null, i4, false), brb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint3);
        paint3.setColor(brb.w0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, D2, B - hm.L(58.0f), getMeasuredHeight() - D);
        rectF.inset(-hm.L(1.0f), -hm.L(1.0f));
        canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(brb.w0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), hm.L(15.0f), paint3);
        float centerY = rectF.centerY() - hm.L(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + hm.L(23.0f) + 0.0f, centerY, rectF.right - hm.L(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + hm.L(6.0f);
        canvas.drawLine(rectF.left + hm.L(23.0f) + 0.0f, centerY2, rectF.right - hm.L(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            kjb kjbVar = this.h;
            int value = kjbVar.getValue() + 1;
            setContentDescription(this.n[(value > kjbVar.getMaxValue() || value < 0) ? 0 : 0]);
            kjbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int w0 = brb.w0(null, brb.j5, false);
        this.a = w0;
        kjb kjbVar = this.h;
        kjbVar.setTextColor(w0);
        kjbVar.invalidate();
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
