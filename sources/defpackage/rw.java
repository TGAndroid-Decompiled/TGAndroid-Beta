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
public final class rw extends View implements kub, zw {
    public xw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final jo5 e;
    public final zx f;

    public rw(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.e = jo5Var;
        this.f = zxVar;
    }

    @Override
    public int getBoundLeft() {
        xw xwVar = this.a;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.h(this.e, 18.0f, xwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        xw xwVar = this.a;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.C(this.e, 18.0f, xwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        xw xwVar = this.a;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.C(this.e, 18.0f, xwVar.o() + i);
    }

    public int getMinWidth() {
        return zr8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.a;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.a;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.a;
        if (xwVar != null) {
            xwVar.h(this);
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
        xw xwVar = this.a;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, xwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rw rwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        jo5 jo5Var = this.e;
        jo5Var.getClass();
        this.c = am.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                jo5Var.getClass();
                i3 = am.M(8.0f);
                jo5Var.getClass();
                this.d = am.M(16.0f);
            } else {
                jo5Var.getClass();
                this.d = am.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            jo5 jo5Var2 = this.e;
            int h = zr8.h(jo5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            zx zxVar = this.f;
            if (zxVar != null && zxVar.H) {
                alignment = u8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            rwVar = this;
            xw n = o.n(jo5Var2, rwVar, null, richText, h, 0, pageblocktitle2, alignment, 0, this.f);
            rwVar.a = n;
            if (n != null) {
                jo5Var.getClass();
                i3 += rwVar.a.d.getHeight() + am.M(16.0f);
                xw xwVar = rwVar.a;
                xwVar.s = rwVar.c;
                xwVar.w = rwVar.d;
            }
        } else {
            rwVar = this;
            i3 = 1;
        }
        rwVar.setMeasuredDimension(size, i3);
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
