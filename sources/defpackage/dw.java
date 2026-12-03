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
public final class dw extends View implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public dw(Activity activity, tm5 tm5Var, qx qxVar) {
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
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, owVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dw dwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        tm5 tm5Var = this.a;
        tm5Var.getClass();
        this.d = pl.M(18.0f);
        tm5Var.getClass();
        this.e = pl.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            tm5 tm5Var2 = this.a;
            int h = op8.h(tm5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            qx qxVar = this.b;
            if (qxVar != null && qxVar.H) {
                alignment = g6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            dwVar = this;
            ow n = o.n(tm5Var2, dwVar, null, richText, h, 0, pageblocksubheader2, alignment, 0, this.b);
            dwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + dwVar.e;
                int i4 = dwVar.e;
                i3 = height + i4;
                ow owVar = dwVar.c;
                owVar.s = dwVar.d;
                owVar.w = i4;
            } else {
                i3 = 0;
            }
        } else {
            dwVar = this;
            i3 = 1;
        }
        dwVar.setMeasuredDimension(size, i3);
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
