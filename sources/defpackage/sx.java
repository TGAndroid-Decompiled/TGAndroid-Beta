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
public final class sx extends View implements ppd, ay {
    public yx a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final zu5 e;
    public final bz f;

    public sx(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.e = zu5Var;
        this.f = bzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.a;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        yx yxVar = this.a;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.i(this.e, 18.0f, yxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        yx yxVar = this.a;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.D(this.e, 18.0f, yxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        yx yxVar = this.a;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.D(this.e, 18.0f, yxVar.o() + i);
    }

    public int getMinWidth() {
        return g19.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.a;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.a;
        if (yxVar != null) {
            yxVar.h(this);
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
        yx yxVar = this.a;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, yxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sx sxVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        zu5 zu5Var = this.e;
        zu5Var.getClass();
        this.c = an.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                zu5Var.getClass();
                i3 = an.M(8.0f);
                zu5Var.getClass();
                this.d = an.M(16.0f);
            } else {
                zu5Var.getClass();
                this.d = an.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            zu5 zu5Var2 = this.e;
            int i4 = g19.i(zu5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            bz bzVar = this.f;
            if (bzVar != null && bzVar.K) {
                alignment = xjb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            sxVar = this;
            yx n = o.n(zu5Var2, sxVar, null, richText, i4, 0, pageblocktitle2, alignment, 0, this.f);
            sxVar.a = n;
            if (n != null) {
                zu5Var.getClass();
                i3 += sxVar.a.d.getHeight() + an.M(16.0f);
                yx yxVar = sxVar.a;
                yxVar.s = sxVar.c;
                yxVar.w = sxVar.d;
            }
        } else {
            sxVar = this;
            i3 = 1;
        }
        sxVar.setMeasuredDimension(size, i3);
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
