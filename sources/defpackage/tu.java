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
public final class tu extends View implements arb, cw {
    public final xl5 a;
    public final cx b;
    public aw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public tu(Activity activity, xl5 xl5Var, cx cxVar) {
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
        if (this.f == null) {
            return;
        }
        aw awVar = this.c;
        xl5 xl5Var = this.a;
        if (awVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(xl5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, xl5Var, this.f, getMeasuredHeight());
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
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, awVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tu tuVar;
        int i3;
        Layout.Alignment alignment;
        int C;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            xl5 xl5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                xl5Var.getClass();
                this.e = gl.M(8.0f);
                xl5Var.getClass();
                this.d = gl.M(18.0f);
            } else {
                this.e = 0;
                xl5Var.getClass();
                this.d = gl.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            xl5 xl5Var2 = this.a;
            int h = vo8.h(xl5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            cx cxVar = this.b;
            if (cxVar != null && cxVar.H) {
                alignment = j5b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            tuVar = this;
            aw n = o.n(xl5Var2, tuVar, null, richText, h, 0, pageblockfooter2, alignment, 0, this.b);
            tuVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (tuVar.f.level > 0) {
                    C = vo8.C(xl5Var, 8.0f, height);
                } else {
                    C = vo8.C(xl5Var, 16.0f, height);
                }
                i3 = C;
                aw awVar = tuVar.c;
                awVar.s = tuVar.d;
                awVar.w = tuVar.e;
            }
        } else {
            tuVar = this;
            i3 = 1;
        }
        tuVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockFooter pageblockfooter) {
        this.f = pageblockfooter;
        requestLayout();
    }
}
