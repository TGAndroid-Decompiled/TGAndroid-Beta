package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.l;
public final class gw extends ViewGroup implements bhe, mx {
    public CheckBoxBase H;
    public final kp5 a;
    public final my b;
    public kx c;
    public ue9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ey x;
    public boolean y;

    public gw(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.a = kp5Var;
        this.b = myVar;
        setWillNotDraw(false);
    }

    public final int a() {
        kx kxVar;
        ey eyVar = this.x;
        if (eyVar != null) {
            kxVar = eyVar.i;
        } else {
            kxVar = null;
        }
        if (kxVar == null) {
            return 0;
        }
        kp5 kp5Var = this.a;
        my myVar = this.b;
        if (myVar != null && myVar.K) {
            int i = vs8.i(kp5Var, 15.0f, getMeasuredWidth());
            fy fyVar = this.x.c;
            return (i - fyVar.c) - (nm.M(12.0f) * fyVar.f);
        }
        kp5Var.getClass();
        return g59.x(12.0f, this.x.c.f, (nm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(kxVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = nm.M(18.0f);
        if (this.H != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - nm.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ey eyVar = this.x;
        if (eyVar != null && eyVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.min(i, (kxVar.m() + kxVar.s) - M);
        }
        ue9 ue9Var = this.d;
        if (ue9Var != null) {
            View view = ue9Var.a;
            if ((view instanceof mx) && (boundLeft = ((mx) view).getBoundLeft()) != -1) {
                i = Math.min(i, this.n + boundLeft);
            }
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i;
    }

    @Override
    public int getBoundRight() {
        int i;
        int boundRight;
        this.a.getClass();
        int M = nm.M(18.0f);
        ey eyVar = this.x;
        if (eyVar != null && eyVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.max(i, kxVar.n() + kxVar.s + M);
        }
        ue9 ue9Var = this.d;
        if (ue9Var != null) {
            View view = ue9Var.a;
            if ((view instanceof mx) && (boundRight = ((mx) view).getBoundRight()) != -1) {
                i = Math.max(i, this.n + boundRight);
            }
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return i;
    }

    @Override
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        kx kxVar = this.c;
        if (kxVar != null) {
            return vs8.D(this.a, 18.0f, kxVar.o() + kxVar.s);
        }
        ue9 ue9Var = this.d;
        if (ue9Var != null) {
            View view = ue9Var.a;
            if ((view instanceof mx) && (lastLineBoundRight = ((mx) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return vs8.a(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        ue9 ue9Var = this.d;
        if (ue9Var != null) {
            View view = ue9Var.a;
            if (view instanceof bhe) {
                ((bhe) view).h(arrayList);
            }
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ue9 ue9Var = this.d;
        if (ue9Var != null) {
            ue9Var.a.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ey eyVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            kx kxVar = this.x.i;
            kp5 kp5Var = this.a;
            if (kxVar != null) {
                canvas.save();
                my myVar = this.b;
                if (myVar != null && myVar.K) {
                    int i3 = vs8.i(kp5Var, 15.0f, measuredWidth);
                    fy fyVar = this.x.c;
                    float M = (i3 - fyVar.c) - (nm.M(12.0f) * fyVar.f);
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i2 = nm.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i4 - i2);
                } else {
                    kp5Var.getClass();
                    float x = g59.x(12.0f, this.x.c.f, (nm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(eyVar.i.d.getLineWidth(0))));
                    int i5 = this.f + this.h;
                    if (this.y) {
                        i = nm.M(1.0f);
                    } else {
                        i = 0;
                    }
                    canvas.translate(x, i5 - i);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - nm.M(26.0f), this.f, nm.M(20.0f), nm.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                l.s(kp5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, kxVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ue9 ue9Var = this.d;
        if (ue9Var != null) {
            View view = ue9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ey eyVar) {
        ey eyVar2 = this.x;
        my myVar = this.b;
        if (eyVar2 != eyVar) {
            this.x = eyVar;
            ue9 ue9Var = this.d;
            if (ue9Var != null) {
                removeView(ue9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && myVar != null) {
                int I = my.I(pageBlock);
                this.w = I;
                kg9 x = myVar.x(this, I);
                this.d = (ue9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && myVar != null) {
            myVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
