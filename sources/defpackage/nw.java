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
public final class nw extends View implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubtitle f;

    public nw(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
    }

    @Override
    public int getBoundLeft() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.h(this.a, 18.0f, xwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.C(this.a, 18.0f, xwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.C(this.a, 18.0f, xwVar.o() + i);
    }

    public int getMinWidth() {
        return zr8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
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
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, xwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nw nwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        jo5 jo5Var = this.a;
        jo5Var.getClass();
        this.d = am.M(18.0f);
        jo5Var.getClass();
        this.e = am.M(8.0f);
        TL_iv.pageBlockSubtitle pageblocksubtitle = this.f;
        if (pageblocksubtitle != null) {
            TL_iv.RichText richText = pageblocksubtitle.text;
            jo5 jo5Var2 = this.a;
            int h = zr8.h(jo5Var2, 36.0f, size);
            TL_iv.pageBlockSubtitle pageblocksubtitle2 = this.f;
            zx zxVar = this.b;
            if (zxVar != null && zxVar.H) {
                alignment = u8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            nwVar = this;
            xw n = o.n(jo5Var2, nwVar, null, richText, h, 0, pageblocksubtitle2, alignment, 0, this.b);
            nwVar.c = n;
            if (n != null) {
                jo5Var.getClass();
                i3 = nwVar.c.d.getHeight() + am.M(16.0f);
                xw xwVar = nwVar.c;
                xwVar.s = nwVar.d;
                xwVar.w = nwVar.e;
            } else {
                i3 = 0;
            }
        } else {
            nwVar = this;
            i3 = 1;
        }
        nwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockSubtitle pageblocksubtitle) {
        this.f = pageblocksubtitle;
        requestLayout();
    }
}
