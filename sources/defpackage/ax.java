package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class ax extends View implements zse, ix {
    public gx a;
    public ulc b;
    public int c;
    public int d;
    public final gm5 e;
    public final iy f;

    public ax(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.e = gm5Var;
        this.f = iyVar;
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.a;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        gx gxVar = this.a;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.i(this.e, 18.0f, gxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        gx gxVar = this.a;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.D(this.e, 18.0f, gxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        gx gxVar = this.a;
        if (gxVar == null) {
            return -1;
        }
        int i = gxVar.s;
        return qp8.D(this.e, 18.0f, gxVar.o() + i);
    }

    public int getMinWidth() {
        return qp8.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.a;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.a;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b != null && this.a != null) {
            canvas.save();
            canvas.translate(this.c, this.d);
            l.s(this.e, canvas, this, 0);
            this.a.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        gx gxVar = this.a;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754848, l.g(this.e, this.f, gxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ax axVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        gm5 gm5Var = this.e;
        gm5Var.getClass();
        this.c = pm.M(18.0f);
        ulc ulcVar = this.b;
        if (ulcVar != null) {
            if (ulcVar.first) {
                gm5Var.getClass();
                i3 = pm.M(8.0f);
                gm5Var.getClass();
                this.d = pm.M(16.0f);
            } else {
                gm5Var.getClass();
                this.d = pm.M(8.0f);
                i3 = 0;
            }
            urc urcVar = this.b.text;
            gm5 gm5Var2 = this.e;
            int i4 = qp8.i(gm5Var2, 36.0f, size);
            ulc ulcVar2 = this.b;
            iy iyVar = this.f;
            if (iyVar != null && iyVar.K) {
                alignment = o3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            axVar = this;
            gx n = l.n(gm5Var2, axVar, null, urcVar, i4, 0, ulcVar2, alignment, 0, this.f);
            axVar.a = n;
            if (n != null) {
                gm5Var.getClass();
                i3 += axVar.a.d.getHeight() + pm.M(16.0f);
                gx gxVar = axVar.a;
                gxVar.s = axVar.c;
                gxVar.w = axVar.d;
            }
        } else {
            axVar = this;
            i3 = 1;
        }
        axVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(ulc ulcVar) {
        this.b = ulcVar;
        requestLayout();
    }
}
