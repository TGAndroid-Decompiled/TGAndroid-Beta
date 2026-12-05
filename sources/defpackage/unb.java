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
public final class unb extends FrameLayout implements evb {
    public int E;
    public final x89[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public icb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final tnb h;
    public final String[] n;
    public final int[] r;
    public final u89[] s;
    public final u89[] w;
    public final int[] x;
    public final int[] y;

    public unb(Context context, int i) {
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
        this.s = new u89[6];
        this.w = new u89[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new x89[2];
        this.H = 1.0f;
        String[] strArr = {ag6.M0(2131743909, null), ag6.M0(2131743908, null), ag6.M0(2131743913, null), ag6.M0(2131743910, null), ag6.M0(2131743912, null), ag6.M0(2131743911, null)};
        int i3 = lvb.c9;
        int[] iArr = {i3, i3, i3, i3, lvb.Y5, lvb.d9};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pl.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pl.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(pl.M(2.0f));
        tnb tnbVar = new tnb(this, context);
        this.h = tnbVar;
        this.a = lvb.w0(null, lvb.j5, false);
        tnbVar.setMinValue(0);
        tnbVar.setDrawDividers(false);
        boolean isEmpty = kh7.s1(i).I0.isEmpty();
        tnbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        tnbVar.setAllItemsCount(i2);
        tnbVar.setWrapSelectorWheel(true);
        tnbVar.setFormatter(new snb(this));
        tnbVar.setOnValueChangedListener(new snb(this));
        tnbVar.setImportantForAccessibility(2);
        tnbVar.setValue(tla.m(i));
        addView(tnbVar, j0f.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], j0f.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        u89 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        pl.V3(this.F[0], true, 0.5f, true, false);
        pl.V3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final u89 a(int i) {
        int i2;
        u89[] u89VarArr = this.s;
        if (u89VarArr[i] == null) {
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
            u89VarArr[i] = new u89(i2, pl.M(28.0f), pl.M(28.0f), true, null);
            c(i);
        }
        return u89VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            u89 a = a(value);
            x89[] x89VarArr = this.F;
            if (a != null) {
                if (x89VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                x89VarArr[i].setAnimation(a);
                x89VarArr[i].d();
            } else {
                x89VarArr[i].a();
            }
            pl.V3(x89VarArr[this.E], false, 0.5f, true, true);
            pl.V3(x89VarArr[i], true, 0.5f, true, true);
            this.E = i;
            icb icbVar = new icb(this, (byte) 20);
            this.L = icbVar;
            pl.f3(icbVar, 150L);
        }
    }

    public final void c(int i) {
        u89[] u89VarArr = this.s;
        if (u89VarArr[i] != null) {
            int f = mo2.f(0.9f, lvb.w0(null, lvb.d6, false), lvb.w0(null, lvb.c9, false));
            int i2 = lvb.e9;
            int w0 = lvb.w0(null, i2, false);
            u89 u89Var = u89VarArr[i];
            u89[] u89VarArr2 = this.w;
            u89 u89Var2 = u89VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (u89Var != u89Var2 || w0 != iArr2[i] || f != iArr[i]) {
                u89VarArr2[i] = u89Var;
                iArr2[i] = w0;
                iArr[i] = f;
                if (i == 2) {
                    u89VarArr[i].M(f, "Arrow");
                    u89VarArr[i].M(w0, "Box2");
                    u89VarArr[i].M(w0, "Box1");
                    return;
                }
                jwb.x(this, u89VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int D;
        float f;
        super.onDraw(canvas);
        tnb tnbVar = this.h;
        if (tnbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        x89[] x89VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    x89VarArr[0].invalidate();
                    x89VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                x89VarArr[0].invalidate();
                x89VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = lvb.M6;
        int w0 = lvb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = lvb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = xq8.B(16.0f, pl.M(21.0f) + pl.M(132.0f), getMeasuredWidth());
        int M = pl.M(21.0f);
        float f5 = M;
        float D2 = xq8.D(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, D2, B, getMeasuredHeight() - D);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[tnbVar.getValue()];
            this.H = 1.0f;
            this.I = mo2.f(0.9f, lvb.w0(null, lvb.d6, false), lvb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[tnbVar.getValue()] != this.J) {
                this.I = mo2.f(this.H, this.I, mo2.f(0.9f, lvb.w0(null, lvb.d6, false), lvb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[tnbVar.getValue()];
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
        int i4 = lvb.d6;
        int f8 = mo2.f(this.H, i3, mo2.f(0.9f, lvb.w0(null, i4, false), lvb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint3);
        paint3.setColor(lvb.w0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, D2, B - pl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-pl.M(1.0f), -pl.M(1.0f));
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(lvb.w0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), pl.M(15.0f), paint3);
        float centerY = rectF.centerY() - pl.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + pl.M(23.0f) + 0.0f, centerY, rectF.right - pl.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + pl.M(6.0f);
        canvas.drawLine(rectF.left + pl.M(23.0f) + 0.0f, centerY2, rectF.right - pl.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            tnb tnbVar = this.h;
            int value = tnbVar.getValue() + 1;
            setContentDescription(this.n[(value > tnbVar.getMaxValue() || value < 0) ? 0 : 0]);
            tnbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int w0 = lvb.w0(null, lvb.j5, false);
        this.a = w0;
        tnb tnbVar = this.h;
        tnbVar.setTextColor(w0);
        tnbVar.invalidate();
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
