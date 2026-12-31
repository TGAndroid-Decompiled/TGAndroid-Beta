package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class cw extends View implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public int d;
    public int e;
    public tkc f;

    public cw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.i(this.a, 18.0f, gxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.D(this.a, 18.0f, gxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.D(this.a, 18.0f, gxVar.o() + i);
    }

    public int getMinWidth() {
        return qp8.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        gx gxVar = this.c;
        gm5 gm5Var = this.a;
        if (gxVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(gm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, gm5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754860, l.g(this.a, this.b, gxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cw cwVar;
        int i3;
        Layout.Alignment alignment;
        int D;
        int size = View.MeasureSpec.getSize(i);
        tkc tkcVar = this.f;
        if (tkcVar != null) {
            int i4 = tkcVar.level;
            gm5 gm5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                gm5Var.getClass();
                this.e = pm.M(8.0f);
                gm5Var.getClass();
                this.d = pm.M(18.0f);
            } else {
                this.e = 0;
                gm5Var.getClass();
                this.d = pm.M((this.f.level * 14) + 18);
            }
            urc urcVar = this.f.text;
            gm5 gm5Var2 = this.a;
            int i5 = qp8.i(gm5Var2, 36.0f, size) - this.d;
            tkc tkcVar2 = this.f;
            iy iyVar = this.b;
            if (iyVar != null && iyVar.K) {
                alignment = o3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            cwVar = this;
            gx n = l.n(gm5Var2, cwVar, null, urcVar, i5, 0, tkcVar2, alignment, 0, this.b);
            cwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (cwVar.f.level > 0) {
                    D = qp8.D(gm5Var, 8.0f, height);
                } else {
                    D = qp8.D(gm5Var, 16.0f, height);
                }
                i3 = D;
                gx gxVar = cwVar.c;
                gxVar.s = cwVar.d;
                gxVar.w = cwVar.e;
            }
        } else {
            cwVar = this;
            i3 = 1;
        }
        cwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(tkc tkcVar) {
        this.f = tkcVar;
        requestLayout();
    }
}
