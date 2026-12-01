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
public final class vu extends View implements frb, cw {
    public final xl5 a;
    public final cx b;
    public aw c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public vu(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.a = xl5Var;
        this.b = cxVar;
    }

    @Override
    public int getBoundLeft() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return zo8.h(this.a, 18.0f, awVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return zo8.C(this.a, 18.0f, awVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return zo8.C(this.a, 18.0f, awVar.o() + i);
    }

    public int getMinWidth() {
        return zo8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.d != null && this.c != null) {
            canvas.save();
            canvas.translate(this.e, this.f);
            o.s(this.a, canvas, this, 0);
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
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, awVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vu vuVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        xl5 xl5Var = this.a;
        xl5Var.getClass();
        this.e = gl.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = gl.M(16.0f);
                i3 = gl.M(8.0f);
            } else {
                this.f = gl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            xl5 xl5Var2 = this.a;
            int h = zo8.h(xl5Var2, 36.0f, size);
            int i4 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            cx cxVar = this.b;
            if (cxVar != null && cxVar.H) {
                alignment = n5b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            vuVar = this;
            aw n = o.n(xl5Var2, vuVar, null, richText, h, i4, pageblockkicker2, alignment, 0, this.b);
            vuVar.c = n;
            if (n != null) {
                xl5Var.getClass();
                i3 += vuVar.c.d.getHeight() + gl.M(16.0f);
                aw awVar = vuVar.c;
                awVar.s = vuVar.e;
                awVar.w = vuVar.f;
            }
        } else {
            vuVar = this;
            i3 = 1;
        }
        vuVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockKicker pageblockkicker) {
        this.d = pageblockkicker;
        requestLayout();
    }
}
