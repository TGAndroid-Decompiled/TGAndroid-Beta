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
public final class hw extends View implements xrb, pw {
    public nw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final rm5 e;
    public final px f;

    public hw(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.e = rm5Var;
        this.f = pxVar;
    }

    @Override
    public int getBoundLeft() {
        nw nwVar = this.a;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.h(this.e, 18.0f, nwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        nw nwVar = this.a;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.C(this.e, 18.0f, nwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        nw nwVar = this.a;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.C(this.e, 18.0f, nwVar.o() + i);
    }

    public int getMinWidth() {
        return np8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.a;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.a;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.a;
        if (nwVar != null) {
            nwVar.h(this);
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
        nw nwVar = this.a;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, nwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hw hwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        rm5 rm5Var = this.e;
        rm5Var.getClass();
        this.c = ol.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                rm5Var.getClass();
                i3 = ol.M(8.0f);
                rm5Var.getClass();
                this.d = ol.M(16.0f);
            } else {
                rm5Var.getClass();
                this.d = ol.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            rm5 rm5Var2 = this.e;
            int h = np8.h(rm5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            px pxVar = this.f;
            if (pxVar != null && pxVar.H) {
                alignment = f6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            hwVar = this;
            nw n = o.n(rm5Var2, hwVar, null, richText, h, 0, pageblocktitle2, alignment, 0, this.f);
            hwVar.a = n;
            if (n != null) {
                rm5Var.getClass();
                i3 += hwVar.a.d.getHeight() + ol.M(16.0f);
                nw nwVar = hwVar.a;
                nwVar.s = hwVar.c;
                nwVar.w = hwVar.d;
            }
        } else {
            hwVar = this;
            i3 = 1;
        }
        hwVar.setMeasuredDimension(size, i3);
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
