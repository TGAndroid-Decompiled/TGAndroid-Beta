package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class uw extends View implements j4c, cx {
    public ax a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final bu5 e;
    public final dy f;

    public uw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.e = bu5Var;
        this.f = dyVar;
    }

    @Override
    public int getBoundLeft() {
        ax axVar = this.a;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.h(this.e, 18.0f, axVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ax axVar = this.a;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.D(this.e, 18.0f, axVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ax axVar = this.a;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.D(this.e, 18.0f, axVar.o() + i);
    }

    public int getMinWidth() {
        return wz8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.a;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.a;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.a;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b != null && this.a != null) {
            canvas.save();
            canvas.translate(this.c, this.d);
            o.s(this.e, canvas, this, 0);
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
        ax axVar = this.a;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, axVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uw uwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        bu5 bu5Var = this.e;
        bu5Var.getClass();
        this.c = cm.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                bu5Var.getClass();
                i3 = cm.M(8.0f);
                bu5Var.getClass();
                this.d = cm.M(16.0f);
            } else {
                bu5Var.getClass();
                this.d = cm.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            bu5 bu5Var2 = this.e;
            int h = wz8.h(bu5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            dy dyVar = this.f;
            if (dyVar != null && dyVar.K) {
                alignment = gib.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            uwVar = this;
            ax n = o.n(bu5Var2, uwVar, null, richText, h, 0, pageblocktitle2, alignment, 0, this.f);
            uwVar.a = n;
            if (n != null) {
                bu5Var.getClass();
                i3 += uwVar.a.d.getHeight() + cm.M(16.0f);
                ax axVar = uwVar.a;
                axVar.s = uwVar.c;
                axVar.w = uwVar.d;
            }
        } else {
            uwVar = this;
            i3 = 1;
        }
        uwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTitle pageblocktitle) {
        this.b = pageblocktitle;
        requestLayout();
    }
}
