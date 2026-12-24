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
public final class sw extends View implements pyb, ax {
    public yw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final up5 e;
    public final ay f;

    public sw(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.e = up5Var;
        this.f = ayVar;
    }

    @Override
    public int getBoundLeft() {
        yw ywVar = this.a;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return vu8.i(this.e, 18.0f, ywVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        yw ywVar = this.a;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return vu8.D(this.e, 18.0f, ywVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        yw ywVar = this.a;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return vu8.D(this.e, 18.0f, ywVar.o() + i);
    }

    public int getMinWidth() {
        return vu8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.a;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.a;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.a;
        if (ywVar != null) {
            ywVar.h(this);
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
        yw ywVar = this.a;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, ywVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sw swVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        up5 up5Var = this.e;
        up5Var.getClass();
        this.c = bm.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                up5Var.getClass();
                i3 = bm.M(8.0f);
                up5Var.getClass();
                this.d = bm.M(16.0f);
            } else {
                up5Var.getClass();
                this.d = bm.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            up5 up5Var2 = this.e;
            int i4 = vu8.i(up5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            ay ayVar = this.f;
            if (ayVar != null && ayVar.H) {
                alignment = gcb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            swVar = this;
            yw n = o.n(up5Var2, swVar, null, richText, i4, 0, pageblocktitle2, alignment, 0, this.f);
            swVar.a = n;
            if (n != null) {
                up5Var.getClass();
                i3 += swVar.a.d.getHeight() + bm.M(16.0f);
                yw ywVar = swVar.a;
                ywVar.s = swVar.c;
                ywVar.w = swVar.d;
            }
        } else {
            swVar = this;
            i3 = 1;
        }
        swVar.setMeasuredDimension(size, i3);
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
