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
import org.telegram.ui.o;
public final class aw extends ViewGroup implements bpb, dx {
    public final rk5 a;
    public final ey b;
    public bx c;
    public e99 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public xx x;
    public CheckBoxBase y;

    public aw(Activity activity, rk5 rk5Var, ey eyVar) {
        super(activity);
        this.a = rk5Var;
        this.b = eyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        bx bxVar;
        xx xxVar = this.x;
        if (xxVar != null) {
            bxVar = xxVar.i;
        } else {
            bxVar = null;
        }
        if (bxVar == null) {
            return 0;
        }
        rk5 rk5Var = this.a;
        ey eyVar = this.b;
        if (eyVar != null && eyVar.H) {
            int h = um8.h(rk5Var, 18.0f, getMeasuredWidth());
            yx yxVar = this.x.c;
            return (h - yxVar.b) - (hm.L(20.0f) * yxVar.e);
        }
        rk5Var.getClass();
        return mk9.y(20.0f, this.x.c.e, (hm.L(18.0f) + this.x.c.b) - ((int) Math.ceil(bxVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int L = hm.L(18.0f);
        xx xxVar = this.x;
        if (xxVar != null && xxVar.i != null) {
            i = Math.min(Integer.MAX_VALUE, (this.x.i.k() + a()) - L);
        } else {
            i = Integer.MAX_VALUE;
        }
        bx bxVar = this.c;
        if (bxVar != null) {
            i = Math.min(i, (bxVar.k() + bxVar.s) - L);
        }
        e99 e99Var = this.d;
        if (e99Var != null) {
            View view = e99Var.a;
            if ((view instanceof dx) && (boundLeft = ((dx) view).getBoundLeft()) != -1) {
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
        int L = hm.L(18.0f);
        xx xxVar = this.x;
        if (xxVar != null && xxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.l() + a() + L);
        } else {
            i = Integer.MIN_VALUE;
        }
        bx bxVar = this.c;
        if (bxVar != null) {
            i = Math.max(i, bxVar.l() + bxVar.s + L);
        }
        e99 e99Var = this.d;
        if (e99Var != null) {
            View view = e99Var.a;
            if ((view instanceof dx) && (boundRight = ((dx) view).getBoundRight()) != -1) {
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
        bx bxVar = this.c;
        if (bxVar != null) {
            return um8.C(this.a, 18.0f, bxVar.m() + bxVar.s);
        }
        e99 e99Var = this.d;
        if (e99Var != null) {
            View view = e99Var.a;
            if ((view instanceof dx) && (lastLineBoundRight = ((dx) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return um8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        e99 e99Var = this.d;
        if (e99Var != null) {
            e99Var.a.invalidate();
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        e99 e99Var = this.d;
        if (e99Var != null) {
            View view = e99Var.a;
            if (view instanceof bpb) {
                ((bpb) view).k(arrayList);
            }
        }
        bx bxVar = this.c;
        if (bxVar != null) {
            arrayList.add(bxVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bx bxVar = this.c;
        if (bxVar != null) {
            bxVar.i(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bx bxVar = this.c;
        if (bxVar != null) {
            bxVar.f(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            bx bxVar = this.x.i;
            rk5 rk5Var = this.a;
            if (bxVar != null) {
                canvas.save();
                ey eyVar = this.b;
                if (eyVar != null && eyVar.H) {
                    int h = um8.h(rk5Var, 18.0f, measuredWidth);
                    yx yxVar = this.x.c;
                    canvas.translate((h - yxVar.b) - (hm.L(20.0f) * yxVar.e), this.f + this.h);
                } else {
                    rk5Var.getClass();
                    int L = hm.L(18.0f);
                    xx xxVar = this.x;
                    canvas.translate(mk9.y(20.0f, this.x.c.e, (L + xxVar.c.b) - ((int) Math.ceil(xxVar.i.d.getLineWidth(0)))), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - hm.L(26.0f), this.f, hm.L(20.0f), hm.L(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(rk5Var, canvas, this, 0);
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
        bx bxVar = this.c;
        if (bxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, bxVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e99 e99Var = this.d;
        if (e99Var != null) {
            View view = e99Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(xx xxVar) {
        xx xxVar2 = this.x;
        ey eyVar = this.b;
        if (xxVar2 != xxVar) {
            this.x = xxVar;
            e99 e99Var = this.d;
            if (e99Var != null) {
                removeView(e99Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && eyVar != null) {
                int I = ey.I(pageBlock);
                this.s = I;
                xa9 x = eyVar.x(this, I);
                this.d = (e99) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && eyVar != null) {
            eyVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
