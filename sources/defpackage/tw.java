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
public final class tw extends View implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public tw(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.i(this.a, 18.0f, yxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.D(this.a, 18.0f, yxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.D(this.a, 18.0f, yxVar.o() + i);
    }

    public int getMinWidth() {
        return g19.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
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
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, yxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tw twVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        zu5 zu5Var = this.a;
        zu5Var.getClass();
        this.e = an.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = an.M(16.0f);
                i3 = an.M(8.0f);
            } else {
                this.f = an.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            zu5 zu5Var2 = this.a;
            int i4 = g19.i(zu5Var2, 36.0f, size);
            int i5 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            bz bzVar = this.b;
            if (bzVar != null && bzVar.K) {
                alignment = xjb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            twVar = this;
            yx n = o.n(zu5Var2, twVar, null, richText, i4, i5, pageblockkicker2, alignment, 0, this.b);
            twVar.c = n;
            if (n != null) {
                zu5Var.getClass();
                i3 += twVar.c.d.getHeight() + an.M(16.0f);
                yx yxVar = twVar.c;
                yxVar.s = twVar.e;
                yxVar.w = twVar.f;
            }
        } else {
            twVar = this;
            i3 = 1;
        }
        twVar.setMeasuredDimension(size, i3);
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
