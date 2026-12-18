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
public final class pw extends View implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public pw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
    }

    @Override
    public int getBoundLeft() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.h(this.a, 18.0f, axVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.D(this.a, 18.0f, axVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.D(this.a, 18.0f, axVar.o() + i);
    }

    public int getMinWidth() {
        return wz8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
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
        ax axVar = this.c;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, axVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pw pwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        bu5 bu5Var = this.a;
        bu5Var.getClass();
        this.d = cm.M(18.0f);
        bu5Var.getClass();
        this.e = cm.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            bu5 bu5Var2 = this.a;
            int h = wz8.h(bu5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            dy dyVar = this.b;
            if (dyVar != null && dyVar.K) {
                alignment = gib.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            pwVar = this;
            ax n = o.n(bu5Var2, pwVar, null, richText, h, 0, pageblocksubheader2, alignment, 0, this.b);
            pwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + pwVar.e;
                int i4 = pwVar.e;
                i3 = height + i4;
                ax axVar = pwVar.c;
                axVar.s = pwVar.d;
                axVar.w = i4;
            } else {
                i3 = 0;
            }
        } else {
            pwVar = this;
            i3 = 1;
        }
        pwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockSubheader pageblocksubheader) {
        this.f = pageblocksubheader;
        requestLayout();
    }
}
