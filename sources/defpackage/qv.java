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
public final class qv extends View implements arb, cw {
    public final xl5 a;
    public final cx b;
    public aw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubtitle f;

    public qv(Activity activity, xl5 xl5Var, cx cxVar) {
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
        return vo8.h(this.a, 18.0f, awVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return vo8.C(this.a, 18.0f, awVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return vo8.C(this.a, 18.0f, awVar.o() + i);
    }

    public int getMinWidth() {
        return vo8.a(this);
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
        if (this.f != null && this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, awVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qv qvVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        xl5 xl5Var = this.a;
        xl5Var.getClass();
        this.d = gl.M(18.0f);
        xl5Var.getClass();
        this.e = gl.M(8.0f);
        TL_iv.pageBlockSubtitle pageblocksubtitle = this.f;
        if (pageblocksubtitle != null) {
            TL_iv.RichText richText = pageblocksubtitle.text;
            xl5 xl5Var2 = this.a;
            int h = vo8.h(xl5Var2, 36.0f, size);
            TL_iv.pageBlockSubtitle pageblocksubtitle2 = this.f;
            cx cxVar = this.b;
            if (cxVar != null && cxVar.H) {
                alignment = j5b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            qvVar = this;
            aw n = o.n(xl5Var2, qvVar, null, richText, h, 0, pageblocksubtitle2, alignment, 0, this.b);
            qvVar.c = n;
            if (n != null) {
                xl5Var.getClass();
                i3 = qvVar.c.d.getHeight() + gl.M(16.0f);
                aw awVar = qvVar.c;
                awVar.s = qvVar.d;
                awVar.w = qvVar.e;
            } else {
                i3 = 0;
            }
        } else {
            qvVar = this;
            i3 = 1;
        }
        qvVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockSubtitle pageblocksubtitle) {
        this.f = pageblocksubtitle;
        requestLayout();
    }
}
