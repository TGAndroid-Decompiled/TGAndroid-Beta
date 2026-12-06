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
public final class ov extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public ov(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override
    public int getBoundLeft() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.h(this.a, 18.0f, twVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.a, 18.0f, twVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.a, 18.0f, twVar.o() + i);
    }

    public int getMinWidth() {
        return er8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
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
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, twVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ov ovVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        this.e = ul.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = ul.M(16.0f);
                i3 = ul.M(8.0f);
            } else {
                this.f = ul.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            gn5 gn5Var2 = this.a;
            int h = er8.h(gn5Var2, 36.0f, size);
            int i4 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            vx vxVar = this.b;
            if (vxVar != null && vxVar.H) {
                alignment = d8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            ovVar = this;
            tw n = o.n(gn5Var2, ovVar, null, richText, h, i4, pageblockkicker2, alignment, 0, this.b);
            ovVar.c = n;
            if (n != null) {
                gn5Var.getClass();
                i3 += ovVar.c.d.getHeight() + ul.M(16.0f);
                tw twVar = ovVar.c;
                twVar.s = ovVar.e;
                twVar.w = ovVar.f;
            }
        } else {
            ovVar = this;
            i3 = 1;
        }
        ovVar.setMeasuredDimension(size, i3);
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
