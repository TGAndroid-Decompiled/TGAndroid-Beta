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
public final class uw extends View implements e5c, dy {
    public final ev5 a;
    public final dz b;
    public ay c;
    public int d;
    public int e;
    public TL_iv.PageBlock f;

    public uw(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.a = ev5Var;
        this.b = dzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override
    public int getBoundLeft() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = this.d;
        return k09.i(this.a, 18.0f, ayVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = this.d;
        return k09.D(this.a, 18.0f, ayVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = this.d;
        return k09.D(this.a, 18.0f, ayVar.o() + i);
    }

    public int getMinWidth() {
        return k09.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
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
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, ayVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uw uwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        ev5 ev5Var = this.a;
        ev5Var.getClass();
        this.d = cn.M(18.0f);
        ev5Var.getClass();
        this.e = cn.M(8.0f);
        TL_iv.PageBlock pageBlock = this.f;
        if (pageBlock != null) {
            TL_iv.RichText richText = pageBlock.text;
            ev5 ev5Var2 = this.a;
            int i4 = k09.i(ev5Var2, 36.0f, size);
            TL_iv.PageBlock pageBlock2 = this.f;
            dz dzVar = this.b;
            if (dzVar != null && dzVar.K) {
                alignment = fjb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            uwVar = this;
            ay n = o.n(ev5Var2, uwVar, null, richText, i4, 0, pageBlock2, alignment, 0, this.b);
            uwVar.c = n;
            if (n != null) {
                ev5Var.getClass();
                i3 = uwVar.c.d.getHeight() + cn.M(16.0f);
                ay ayVar = uwVar.c;
                ayVar.s = uwVar.d;
                ayVar.w = uwVar.e;
            } else {
                i3 = 0;
            }
        } else {
            uwVar = this;
            i3 = 1;
        }
        uwVar.setMeasuredDimension(size, i3);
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
