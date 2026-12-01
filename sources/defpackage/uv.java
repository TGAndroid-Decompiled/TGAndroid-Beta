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
public final class uv extends View implements arb, cw {
    public aw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final xl5 e;
    public final cx f;

    public uv(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.e = xl5Var;
        this.f = cxVar;
    }

    @Override
    public int getBoundLeft() {
        aw awVar = this.a;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return vo8.h(this.e, 18.0f, awVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        aw awVar = this.a;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return vo8.C(this.e, 18.0f, awVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        aw awVar = this.a;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return vo8.C(this.e, 18.0f, awVar.o() + i);
    }

    public int getMinWidth() {
        return vo8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.a;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.a;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.a;
        if (awVar != null) {
            awVar.h(this);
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
        aw awVar = this.a;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, awVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uv uvVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        xl5 xl5Var = this.e;
        xl5Var.getClass();
        this.c = gl.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                xl5Var.getClass();
                i3 = gl.M(8.0f);
                xl5Var.getClass();
                this.d = gl.M(16.0f);
            } else {
                xl5Var.getClass();
                this.d = gl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            xl5 xl5Var2 = this.e;
            int h = vo8.h(xl5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            cx cxVar = this.f;
            if (cxVar != null && cxVar.H) {
                alignment = j5b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            uvVar = this;
            aw n = o.n(xl5Var2, uvVar, null, richText, h, 0, pageblocktitle2, alignment, 0, this.f);
            uvVar.a = n;
            if (n != null) {
                xl5Var.getClass();
                i3 += uvVar.a.d.getHeight() + gl.M(16.0f);
                aw awVar = uvVar.a;
                awVar.s = uvVar.c;
                awVar.w = uvVar.d;
            }
        } else {
            uvVar = this;
            i3 = 1;
        }
        uvVar.setMeasuredDimension(size, i3);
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
