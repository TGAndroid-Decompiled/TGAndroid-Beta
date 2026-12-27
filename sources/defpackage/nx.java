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
public final class nx extends View implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public nx(Activity activity, zu5 zu5Var, bz bzVar) {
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
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, yxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nx nxVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        zu5 zu5Var = this.a;
        zu5Var.getClass();
        this.d = an.M(18.0f);
        zu5Var.getClass();
        this.e = an.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            zu5 zu5Var2 = this.a;
            int i4 = g19.i(zu5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            bz bzVar = this.b;
            if (bzVar != null && bzVar.K) {
                alignment = xjb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            nxVar = this;
            yx n = o.n(zu5Var2, nxVar, null, richText, i4, 0, pageblocksubheader2, alignment, 0, this.b);
            nxVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + nxVar.e;
                int i5 = nxVar.e;
                i3 = height + i5;
                yx yxVar = nxVar.c;
                yxVar.s = nxVar.d;
                yxVar.w = i5;
            } else {
                i3 = 0;
            }
        } else {
            nxVar = this;
            i3 = 1;
        }
        nxVar.setMeasuredDimension(size, i3);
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
