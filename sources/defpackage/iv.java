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
public final class iv extends View implements ltb, qw {
    public final an5 a;
    public final qx b;
    public ow c;
    public int d;
    public int e;
    public TL_iv.PageBlock f;

    public iv(Activity activity, an5 an5Var, qx qxVar) {
        super(activity);
        this.a = an5Var;
        this.b = qxVar;
    }

    @Override
    public int getBoundLeft() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = this.d;
        return xq8.h(this.a, 18.0f, owVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = this.d;
        return xq8.C(this.a, 18.0f, owVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = this.d;
        return xq8.C(this.a, 18.0f, owVar.o() + i);
    }

    public int getMinWidth() {
        return xq8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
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
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, owVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        iv ivVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        an5 an5Var = this.a;
        an5Var.getClass();
        this.d = pl.M(18.0f);
        an5Var.getClass();
        this.e = pl.M(8.0f);
        TL_iv.PageBlock pageBlock = this.f;
        if (pageBlock != null) {
            TL_iv.RichText richText = pageBlock.text;
            an5 an5Var2 = this.a;
            int h = xq8.h(an5Var2, 36.0f, size);
            TL_iv.PageBlock pageBlock2 = this.f;
            qx qxVar = this.b;
            if (qxVar != null && qxVar.H) {
                alignment = u7b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            ivVar = this;
            ow n = o.n(an5Var2, ivVar, null, richText, h, 0, pageBlock2, alignment, 0, this.b);
            ivVar.c = n;
            if (n != null) {
                an5Var.getClass();
                i3 = ivVar.c.d.getHeight() + pl.M(16.0f);
                ow owVar = ivVar.c;
                owVar.s = ivVar.d;
                owVar.w = ivVar.e;
            } else {
                i3 = 0;
            }
        } else {
            ivVar = this;
            i3 = 1;
        }
        ivVar.setMeasuredDimension(size, i3);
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
