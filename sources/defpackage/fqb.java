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
public final class fqb extends FrameLayout implements oxb {
    public int E;
    public final db9[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public u8b L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final eqb h;
    public final String[] n;
    public final int[] r;
    public final ab9[] s;
    public final ab9[] w;
    public final int[] x;
    public final int[] y;

    public fqb(Context context, int i) {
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
        this.s = new ab9[6];
        this.w = new ab9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new db9[2];
        this.H = 1.0f;
        String[] strArr = {fi6.M0(2131743871, null), fi6.M0(2131743870, null), fi6.M0(2131743875, null), fi6.M0(2131743872, null), fi6.M0(2131743874, null), fi6.M0(2131743873, null)};
        int i3 = vxb.W8;
        int[] iArr = {i3, i3, i3, i3, vxb.S5, vxb.X8};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(bm.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(bm.M(2.0f));
        eqb eqbVar = new eqb(this, context);
        this.h = eqbVar;
        this.a = vxb.v0(null, vxb.d5, false);
        eqbVar.setMinValue(0);
        eqbVar.setDrawDividers(false);
        boolean isEmpty = ij7.s1(i).I0.isEmpty();
        eqbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        eqbVar.setAllItemsCount(i2);
        eqbVar.setWrapSelectorWheel(true);
        eqbVar.setFormatter(new dqb(this));
        eqbVar.setOnValueChangedListener(new dqb(this));
        eqbVar.setImportantForAccessibility(2);
        eqbVar.setValue(doa.m(i));
        addView(eqbVar, x2f.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], x2f.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        ab9 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        bm.W3(this.F[0], true, 0.5f, true, false);
        bm.W3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final ab9 a(int i) {
        int i2;
        ab9[] ab9VarArr = this.s;
        if (ab9VarArr[i] == null) {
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
            ab9VarArr[i] = new ab9(i2, bm.M(28.0f), bm.M(28.0f), true, null);
            c(i);
        }
        return ab9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            ab9 a = a(value);
            db9[] db9VarArr = this.F;
            if (a != null) {
                if (db9VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                db9VarArr[i].setAnimation(a);
                db9VarArr[i].d();
            } else {
                db9VarArr[i].a();
            }
            bm.W3(db9VarArr[this.E], false, 0.5f, true, true);
            bm.W3(db9VarArr[i], true, 0.5f, true, true);
            this.E = i;
            u8b u8bVar = new u8b(this, (byte) 27);
            this.L = u8bVar;
            bm.g3(u8bVar, 150L);
        }
    }

    public final void c(int i) {
        ab9[] ab9VarArr = this.s;
        if (ab9VarArr[i] != null) {
            int f = hp2.f(0.9f, vxb.v0(null, vxb.X5, false), vxb.v0(null, vxb.W8, false));
            int i2 = vxb.Y8;
            int v0 = vxb.v0(null, i2, false);
            ab9 ab9Var = ab9VarArr[i];
            ab9[] ab9VarArr2 = this.w;
            ab9 ab9Var2 = ab9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (ab9Var != ab9Var2 || v0 != iArr2[i] || f != iArr[i]) {
                ab9VarArr2[i] = ab9Var;
                iArr2[i] = v0;
                iArr[i] = f;
                if (i == 2) {
                    ab9VarArr[i].M(f, "Arrow");
                    ab9VarArr[i].M(v0, "Box2");
                    ab9VarArr[i].M(v0, "Box1");
                    return;
                }
                xyb.x(this, ab9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        eqb eqbVar = this.h;
        if (eqbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        db9[] db9VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    db9VarArr[0].invalidate();
                    db9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                db9VarArr[0].invalidate();
                db9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = vxb.G6;
        int v0 = vxb.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = vxb.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = zs8.C(16.0f, bm.M(21.0f) + bm.M(132.0f), getMeasuredWidth());
        int M = bm.M(21.0f);
        float f5 = M;
        float E2 = zs8.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, C, getMeasuredHeight() - E);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[eqbVar.getValue()];
            this.H = 1.0f;
            this.I = hp2.f(0.9f, vxb.v0(null, vxb.X5, false), vxb.v0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[eqbVar.getValue()] != this.J) {
                this.I = hp2.f(this.H, this.I, hp2.f(0.9f, vxb.v0(null, vxb.X5, false), vxb.v0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[eqbVar.getValue()];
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
        int i4 = vxb.X5;
        int f8 = hp2.f(this.H, i3, hp2.f(0.9f, vxb.v0(null, i4, false), vxb.v0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint3);
        paint3.setColor(vxb.v0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, C - bm.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-bm.M(1.0f), -bm.M(1.0f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(vxb.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), bm.M(15.0f), paint3);
        float centerY = rectF.centerY() - bm.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + bm.M(23.0f) + 0.0f, centerY, rectF.right - bm.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + bm.M(6.0f);
        canvas.drawLine(rectF.left + bm.M(23.0f) + 0.0f, centerY2, rectF.right - bm.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            eqb eqbVar = this.h;
            int value = eqbVar.getValue() + 1;
            setContentDescription(this.n[(value > eqbVar.getMaxValue() || value < 0) ? 0 : 0]);
            eqbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = vxb.v0(null, vxb.d5, false);
        this.a = v0;
        eqb eqbVar = this.h;
        eqbVar.setTextColor(v0);
        eqbVar.invalidate();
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
