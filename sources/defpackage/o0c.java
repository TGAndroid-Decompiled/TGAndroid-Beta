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
public final class o0c extends FrameLayout implements hrd {
    public int H;
    public final tj9[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public oub O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final n0c h;
    public final String[] n;
    public final int[] r;
    public final qj9[] s;
    public final qj9[] w;
    public final int[] x;
    public final int[] y;

    public o0c(Context context, int i) {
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
        this.s = new qj9[6];
        this.w = new qj9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new tj9[2];
        this.K = 1.0f;
        String[] strArr = {qo6.M0(2131743764, null), qo6.M0(2131743763, null), qo6.M0(2131743768, null), qo6.M0(2131743765, null), qo6.M0(2131743767, null), qo6.M0(2131743766, null)};
        int i3 = ord.W8;
        int[] iArr = {i3, i3, i3, i3, ord.S5, ord.X8};
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(an.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(an.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(an.M(2.0f));
        n0c n0cVar = new n0c(this, context);
        this.h = n0cVar;
        this.a = ord.v0(null, ord.d5, false);
        n0cVar.setMinValue(0);
        n0cVar.setDrawDividers(false);
        boolean isEmpty = kq7.w1(i).L0.isEmpty();
        n0cVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        n0cVar.setAllItemsCount(i2);
        n0cVar.setWrapSelectorWheel(true);
        n0cVar.setFormatter(new m0c(this));
        n0cVar.setOnValueChangedListener(new m0c(this));
        n0cVar.setImportantForAccessibility(2);
        n0cVar.setValue(pxa.m(i));
        addView(n0cVar, tzg.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.I[i4] = new ImageView(context);
            addView(this.I[i4], tzg.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        qj9 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        an.Y3(this.I[0], true, 0.5f, true, false);
        an.Y3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final qj9 a(int i) {
        int i2;
        qj9[] qj9VarArr = this.s;
        if (qj9VarArr[i] == null) {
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
            qj9VarArr[i] = new qj9(i2, an.M(28.0f), an.M(28.0f), true, null);
            c(i);
        }
        return qj9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O == null && this.N != (value = this.h.getValue())) {
            this.N = value;
            int i = (this.H + 1) % 2;
            qj9 a = a(value);
            tj9[] tj9VarArr = this.I;
            if (a != null) {
                if (tj9VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                tj9VarArr[i].setAnimation(a);
                tj9VarArr[i].d();
            } else {
                tj9VarArr[i].a();
            }
            an.Y3(tj9VarArr[this.H], false, 0.5f, true, true);
            an.Y3(tj9VarArr[i], true, 0.5f, true, true);
            this.H = i;
            oub oubVar = new oub(this, (byte) 6);
            this.O = oubVar;
            an.i3(oubVar, 150L);
        }
    }

    public final void c(int i) {
        qj9[] qj9VarArr = this.s;
        if (qj9VarArr[i] != null) {
            int f = gr2.f(0.9f, ord.v0(null, ord.X5, false), ord.v0(null, ord.W8, false));
            int i2 = ord.Y8;
            int v0 = ord.v0(null, i2, false);
            qj9 qj9Var = qj9VarArr[i];
            qj9[] qj9VarArr2 = this.w;
            qj9 qj9Var2 = qj9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (qj9Var != qj9Var2 || v0 != iArr2[i] || f != iArr[i]) {
                qj9VarArr2[i] = qj9Var;
                iArr2[i] = v0;
                iArr[i] = f;
                if (i == 2) {
                    qj9VarArr[i].M(f, "Arrow");
                    qj9VarArr[i].M(v0, "Box2");
                    qj9VarArr[i].M(v0, "Box1");
                    return;
                }
                qsd.x(this, qj9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int E;
        float f;
        super.onDraw(canvas);
        n0c n0cVar = this.h;
        if (n0cVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.J;
        tj9[] tj9VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    tj9VarArr[0].invalidate();
                    tj9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                tj9VarArr[0].invalidate();
                tj9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = ord.G6;
        int v0 = ord.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = ord.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = g19.C(16.0f, an.M(21.0f) + an.M(132.0f), getMeasuredWidth());
        int M = an.M(21.0f);
        float f5 = M;
        float E2 = g19.E(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, E2, C, getMeasuredHeight() - E);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[n0cVar.getValue()];
            this.K = 1.0f;
            this.L = gr2.f(0.9f, ord.v0(null, ord.X5, false), ord.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[n0cVar.getValue()] != this.M) {
                this.L = gr2.f(this.K, this.L, gr2.f(0.9f, ord.v0(null, ord.X5, false), ord.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[n0cVar.getValue()];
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
        int i4 = ord.X5;
        int f8 = gr2.f(this.K, i3, gr2.f(0.9f, ord.v0(null, i4, false), ord.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint3);
        paint3.setColor(ord.v0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, E2, C - an.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-an.M(1.0f), -an.M(1.0f));
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(ord.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), an.M(15.0f), paint3);
        float centerY = rectF.centerY() - an.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + an.M(23.0f) + 0.0f, centerY, rectF.right - an.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + an.M(6.0f);
        canvas.drawLine(rectF.left + an.M(23.0f) + 0.0f, centerY2, rectF.right - an.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            n0c n0cVar = this.h;
            int value = n0cVar.getValue() + 1;
            setContentDescription(this.n[(value > n0cVar.getMaxValue() || value < 0) ? 0 : 0]);
            n0cVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(102.0f), 1073741824));
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = ord.v0(null, ord.d5, false);
        this.a = v0;
        n0c n0cVar = this.h;
        n0cVar.setTextColor(v0);
        n0cVar.invalidate();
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
