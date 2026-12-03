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
public final class jv extends View implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public jv(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.a = tm5Var;
        this.b = qxVar;
    }

    @Override
    public int getBoundLeft() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = owVar.s;
        return op8.h(this.a, 18.0f, owVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = owVar.s;
        return op8.C(this.a, 18.0f, owVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        int i = owVar.s;
        return op8.C(this.a, 18.0f, owVar.o() + i);
    }

    public int getMinWidth() {
        return op8.a(this);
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
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, owVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jv jvVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        tm5 tm5Var = this.a;
        tm5Var.getClass();
        this.e = pl.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = pl.M(16.0f);
                i3 = pl.M(8.0f);
            } else {
                this.f = pl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            tm5 tm5Var2 = this.a;
            int h = op8.h(tm5Var2, 36.0f, size);
            int i4 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            qx qxVar = this.b;
            if (qxVar != null && qxVar.H) {
                alignment = g6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            jvVar = this;
            ow n = o.n(tm5Var2, jvVar, null, richText, h, i4, pageblockkicker2, alignment, 0, this.b);
            jvVar.c = n;
            if (n != null) {
                tm5Var.getClass();
                i3 += jvVar.c.d.getHeight() + pl.M(16.0f);
                ow owVar = jvVar.c;
                owVar.s = jvVar.e;
                owVar.w = jvVar.f;
            }
        } else {
            jvVar = this;
            i3 = 1;
        }
        jvVar.setMeasuredDimension(size, i3);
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
