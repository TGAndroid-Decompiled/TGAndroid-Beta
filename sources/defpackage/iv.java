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
public final class iv extends View implements xrb, pw {
    public final rm5 a;
    public final px b;
    public nw c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public iv(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.a = rm5Var;
        this.b = pxVar;
    }

    @Override
    public int getBoundLeft() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.h(this.a, 18.0f, nwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.C(this.a, 18.0f, nwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.C(this.a, 18.0f, nwVar.o() + i);
    }

    public int getMinWidth() {
        return np8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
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
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, nwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        iv ivVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        rm5 rm5Var = this.a;
        rm5Var.getClass();
        this.e = ol.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = ol.M(16.0f);
                i3 = ol.M(8.0f);
            } else {
                this.f = ol.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            rm5 rm5Var2 = this.a;
            int h = np8.h(rm5Var2, 36.0f, size);
            int i4 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            px pxVar = this.b;
            if (pxVar != null && pxVar.H) {
                alignment = f6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            ivVar = this;
            nw n = o.n(rm5Var2, ivVar, null, richText, h, i4, pageblockkicker2, alignment, 0, this.b);
            ivVar.c = n;
            if (n != null) {
                rm5Var.getClass();
                i3 += ivVar.c.d.getHeight() + ol.M(16.0f);
                nw nwVar = ivVar.c;
                nwVar.s = ivVar.e;
                nwVar.w = ivVar.f;
            }
        } else {
            ivVar = this;
            i3 = 1;
        }
        ivVar.setMeasuredDimension(size, i3);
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
