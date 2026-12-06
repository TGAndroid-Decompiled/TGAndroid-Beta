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
public final class sv extends ViewGroup implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public md9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public px x;
    public CheckBoxBase y;

    public sv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        tw twVar;
        px pxVar = this.x;
        if (pxVar != null) {
            twVar = pxVar.i;
        } else {
            twVar = null;
        }
        if (twVar == null) {
            return 0;
        }
        gn5 gn5Var = this.a;
        vx vxVar = this.b;
        if (vxVar != null && vxVar.H) {
            int h = er8.h(gn5Var, 18.0f, getMeasuredWidth());
            qx qxVar = this.x.c;
            return (h - qxVar.b) - (ul.M(20.0f) * qxVar.e);
        }
        gn5Var.getClass();
        return to9.y(20.0f, this.x.c.e, (ul.M(18.0f) + this.x.c.b) - ((int) Math.ceil(twVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = ul.M(18.0f);
        px pxVar = this.x;
        if (pxVar != null && pxVar.i != null) {
            i = Math.min(Integer.MAX_VALUE, (this.x.i.m() + a()) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.min(i, (twVar.m() + twVar.s) - M);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if ((view instanceof vw) && (boundLeft = ((vw) view).getBoundLeft()) != -1) {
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
        int M = ul.M(18.0f);
        px pxVar = this.x;
        if (pxVar != null && pxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.max(i, twVar.n() + twVar.s + M);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if ((view instanceof vw) && (boundRight = ((vw) view).getBoundRight()) != -1) {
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
        tw twVar = this.c;
        if (twVar != null) {
            return er8.C(this.a, 18.0f, twVar.o() + twVar.s);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if ((view instanceof vw) && (lastLineBoundRight = ((vw) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return er8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        md9 md9Var = this.d;
        if (md9Var != null) {
            md9Var.a.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if (view instanceof stb) {
                ((stb) view).j(arrayList);
            }
        }
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            tw twVar = this.x.i;
            gn5 gn5Var = this.a;
            if (twVar != null) {
                canvas.save();
                vx vxVar = this.b;
                if (vxVar != null && vxVar.H) {
                    int h = er8.h(gn5Var, 18.0f, measuredWidth);
                    qx qxVar = this.x.c;
                    canvas.translate((h - qxVar.b) - (ul.M(20.0f) * qxVar.e), this.f + this.h);
                } else {
                    gn5Var.getClass();
                    int M = ul.M(18.0f);
                    px pxVar = this.x;
                    canvas.translate(to9.y(20.0f, this.x.c.e, (M + pxVar.c.b) - ((int) Math.ceil(pxVar.i.d.getLineWidth(0)))), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - ul.M(26.0f), this.f, ul.M(20.0f), ul.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(gn5Var, canvas, this, 0);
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
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, twVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(px pxVar) {
        px pxVar2 = this.x;
        vx vxVar = this.b;
        if (pxVar2 != pxVar) {
            this.x = pxVar;
            md9 md9Var = this.d;
            if (md9Var != null) {
                removeView(md9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && vxVar != null) {
                int I = vx.I(pageBlock);
                this.s = I;
                ef9 x = vxVar.x(this, I);
                this.d = (md9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && vxVar != null) {
            vxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
