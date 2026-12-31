package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class qw extends View implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public final int d;
    public int e;
    public nlc f;

    public qw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.d = pm.M(18.0f);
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
        if (this.f != null && this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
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
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754852, l.g(this.a, this.b, gxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qw qwVar;
        int size = View.MeasureSpec.getSize(i);
        nlc nlcVar = this.f;
        if (nlcVar != null) {
            nlc nlcVar2 = this.f;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            iy iyVar = this.b;
            qwVar = this;
            gx n = l.n(this.a, qwVar, null, nlcVar.title, size - pm.M(52.0f), 0, nlcVar2, alignment, 1, iyVar);
            qwVar.c = n;
            if (n != null) {
                qwVar.e = ((pm.M(32.0f) - qwVar.c.d.getHeight()) / 2) + pm.M(6.0f);
            }
        } else {
            qwVar = this;
        }
        if (qwVar.c != null) {
            qwVar.setMeasuredDimension(size, pm.M(38.0f));
            gx gxVar = qwVar.c;
            gxVar.s = qwVar.d;
            gxVar.w = qwVar.e;
            return;
        }
        qwVar.setMeasuredDimension(size, 1);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(nlc nlcVar) {
        this.f = nlcVar;
        requestLayout();
    }
}
