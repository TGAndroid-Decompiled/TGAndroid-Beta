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
public final class sv extends View implements iwb, ax {
    public final jp5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.PageBlock f;

    public sv(Activity activity, jp5 jp5Var, ay ayVar) {
        super(activity);
        this.a = jp5Var;
        this.b = ayVar;
    }

    @Override
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = this.d;
        return ft8.h(this.a, 18.0f, ywVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = this.d;
        return ft8.D(this.a, 18.0f, ywVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = this.d;
        return ft8.D(this.a, 18.0f, ywVar.o() + i);
    }

    public int getMinWidth() {
        return ft8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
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
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, ywVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sv svVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        jp5 jp5Var = this.a;
        jp5Var.getClass();
        this.d = bm.M(18.0f);
        jp5Var.getClass();
        this.e = bm.M(8.0f);
        TL_iv.PageBlock pageBlock = this.f;
        if (pageBlock != null) {
            TL_iv.RichText richText = pageBlock.text;
            jp5 jp5Var2 = this.a;
            int h = ft8.h(jp5Var2, 36.0f, size);
            TL_iv.PageBlock pageBlock2 = this.f;
            ay ayVar = this.b;
            if (ayVar != null && ayVar.H) {
                alignment = nab.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            svVar = this;
            yw n = o.n(jp5Var2, svVar, null, richText, h, 0, pageBlock2, alignment, 0, this.b);
            svVar.c = n;
            if (n != null) {
                jp5Var.getClass();
                i3 = svVar.c.d.getHeight() + bm.M(16.0f);
                yw ywVar = svVar.c;
                ywVar.s = svVar.d;
                ywVar.w = svVar.e;
            } else {
                i3 = 0;
            }
        } else {
            svVar = this;
            i3 = 1;
        }
        svVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.f = pageBlock;
        requestLayout();
    }
}
