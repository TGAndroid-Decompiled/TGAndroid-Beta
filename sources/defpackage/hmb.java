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
public final class hmb extends FrameLayout implements ptb {
    public int E;
    public final o79[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public jcb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final gmb h;
    public final String[] n;
    public final int[] r;
    public final l79[] s;
    public final l79[] w;
    public final int[] x;
    public final int[] y;

    public hmb(Context context, int i) {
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
        this.s = new l79[6];
        this.w = new l79[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new o79[2];
        this.H = 1.0f;
        String[] strArr = {qf6.M0(2131743951, null), qf6.M0(2131743950, null), qf6.M0(2131743955, null), qf6.M0(2131743952, null), qf6.M0(2131743954, null), qf6.M0(2131743953, null)};
        int i3 = wtb.c9;
        int[] iArr = {i3, i3, i3, i3, wtb.Y5, wtb.d9};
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
        gmb gmbVar = new gmb(this, context);
        this.h = gmbVar;
        this.a = wtb.w0(null, wtb.j5, false);
        gmbVar.setMinValue(0);
        gmbVar.setDrawDividers(false);
        boolean isEmpty = ah7.s1(i).I0.isEmpty();
        gmbVar.setMaxValue(isEmpty ? 4 : 5);
        if (!isEmpty) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        gmbVar.setAllItemsCount(i2);
        gmbVar.setWrapSelectorWheel(true);
        gmbVar.setFormatter(new fmb(this));
        gmbVar.setOnValueChangedListener(new fmb(this));
        gmbVar.setImportantForAccessibility(2);
        gmbVar.setValue(mka.m(i));
        addView(gmbVar, sye.d(132, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = new ImageView(context);
            addView(this.F[i4], sye.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        l79 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        pl.V3(this.F[0], true, 0.5f, true, false);
        pl.V3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final l79 a(int i) {
        int i2;
        l79[] l79VarArr = this.s;
        if (l79VarArr[i] == null) {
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
            l79VarArr[i] = new l79(i2, pl.M(28.0f), pl.M(28.0f), true, null);
            c(i);
        }
        return l79VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L == null && this.K != (value = this.h.getValue())) {
            this.K = value;
            int i = (this.E + 1) % 2;
            l79 a = a(value);
            o79[] o79VarArr = this.F;
            if (a != null) {
                if (o79VarArr[i].getVisibility() != 0) {
                    a.J(0, false, false);
                }
                o79VarArr[i].setAnimation(a);
                o79VarArr[i].d();
            } else {
                o79VarArr[i].a();
            }
            pl.V3(o79VarArr[this.E], false, 0.5f, true, true);
            pl.V3(o79VarArr[i], true, 0.5f, true, true);
            this.E = i;
            jcb jcbVar = new jcb(this, (byte) 15);
            this.L = jcbVar;
            pl.f3(jcbVar, 150L);
        }
    }

    public final void c(int i) {
        l79[] l79VarArr = this.s;
        if (l79VarArr[i] != null) {
            int f = mo2.f(0.9f, wtb.w0(null, wtb.d6, false), wtb.w0(null, wtb.c9, false));
            int i2 = wtb.e9;
            int w0 = wtb.w0(null, i2, false);
            l79 l79Var = l79VarArr[i];
            l79[] l79VarArr2 = this.w;
            l79 l79Var2 = l79VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (l79Var != l79Var2 || w0 != iArr2[i] || f != iArr[i]) {
                l79VarArr2[i] = l79Var;
                iArr2[i] = w0;
                iArr[i] = f;
                if (i == 2) {
                    l79VarArr[i].M(f, "Arrow");
                    l79VarArr[i].M(w0, "Box2");
                    l79VarArr[i].M(w0, "Box1");
                    return;
                }
                uub.x(this, l79VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int D;
        float f;
        super.onDraw(canvas);
        gmb gmbVar = this.h;
        if (gmbVar.getValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.G;
        o79[] o79VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    o79VarArr[0].invalidate();
                    o79VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                o79VarArr[0].invalidate();
                o79VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = wtb.M6;
        int w0 = wtb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = wtb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = op8.B(16.0f, pl.M(21.0f) + pl.M(132.0f), getMeasuredWidth());
        int M = pl.M(21.0f);
        float f5 = M;
        float D2 = op8.D(48.0f, getMeasuredHeight(), 2);
        RectF rectF = this.f;
        rectF.set(f5, D2, B, getMeasuredHeight() - D);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[gmbVar.getValue()];
            this.H = 1.0f;
            this.I = mo2.f(0.9f, wtb.w0(null, wtb.d6, false), wtb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[gmbVar.getValue()] != this.J) {
                this.I = mo2.f(this.H, this.I, mo2.f(0.9f, wtb.w0(null, wtb.d6, false), wtb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[gmbVar.getValue()];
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
        int i4 = wtb.d6;
        int f8 = mo2.f(this.H, i3, mo2.f(0.9f, wtb.w0(null, i4, false), wtb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f8);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint3);
        paint3.setColor(wtb.w0(null, i4, false));
        paint3.setAlpha(255);
        rectF.set(f5, D2, B - pl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-pl.M(1.0f), -pl.M(1.0f));
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(wtb.w0(null, i, false));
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
            gmb gmbVar = this.h;
            int value = gmbVar.getValue() + 1;
            setContentDescription(this.n[(value > gmbVar.getMaxValue() || value < 0) ? 0 : 0]);
            gmbVar.a(true);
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
        int w0 = wtb.w0(null, wtb.j5, false);
        this.a = w0;
        gmb gmbVar = this.h;
        gmbVar.setTextColor(w0);
        gmbVar.invalidate();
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
