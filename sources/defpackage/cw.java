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
public final class cw extends View implements yrb, pw {
    public final sm5 a;
    public final px b;
    public nw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public cw(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
    }

    @Override
    public int getBoundLeft() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return op8.h(this.a, 18.0f, nwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return op8.C(this.a, 18.0f, nwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return op8.C(this.a, 18.0f, nwVar.o() + i);
    }

    public int getMinWidth() {
        return op8.a(this);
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
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, nwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cw cwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        sm5 sm5Var = this.a;
        sm5Var.getClass();
        this.d = ol.M(18.0f);
        sm5Var.getClass();
        this.e = ol.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            sm5 sm5Var2 = this.a;
            int h = op8.h(sm5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            px pxVar = this.b;
            if (pxVar != null && pxVar.H) {
                alignment = g6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            cwVar = this;
            nw n = o.n(sm5Var2, cwVar, null, richText, h, 0, pageblocksubheader2, alignment, 0, this.b);
            cwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + cwVar.e;
                int i4 = cwVar.e;
                i3 = height + i4;
                nw nwVar = cwVar.c;
                nwVar.s = cwVar.d;
                nwVar.w = i4;
            } else {
                i3 = 0;
            }
        } else {
            cwVar = this;
            i3 = 1;
        }
        cwVar.setMeasuredDimension(size, i3);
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
