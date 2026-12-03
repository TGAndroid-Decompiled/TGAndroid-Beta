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
public final class gv extends View implements xrb, pw {
    public final rm5 a;
    public final px b;
    public nw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public gv(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.a = rm5Var;
        this.b = pxVar;
    }

    @Override
    public int getBoundLeft() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.h(this.a, 18.0f, nwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.C(this.a, 18.0f, nwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        int i = nwVar.s;
        return np8.C(this.a, 18.0f, nwVar.o() + i);
    }

    public int getMinWidth() {
        return np8.a(this);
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
        if (this.f == null) {
            return;
        }
        nw nwVar = this.c;
        rm5 rm5Var = this.a;
        if (nwVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(rm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, rm5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, nwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gv gvVar;
        int i3;
        Layout.Alignment alignment;
        int C;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            rm5 rm5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                rm5Var.getClass();
                this.e = ol.M(8.0f);
                rm5Var.getClass();
                this.d = ol.M(18.0f);
            } else {
                this.e = 0;
                rm5Var.getClass();
                this.d = ol.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            rm5 rm5Var2 = this.a;
            int h = np8.h(rm5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            px pxVar = this.b;
            if (pxVar != null && pxVar.H) {
                alignment = f6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            gvVar = this;
            nw n = o.n(rm5Var2, gvVar, null, richText, h, 0, pageblockfooter2, alignment, 0, this.b);
            gvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (gvVar.f.level > 0) {
                    C = np8.C(rm5Var, 8.0f, height);
                } else {
                    C = np8.C(rm5Var, 16.0f, height);
                }
                i3 = C;
                nw nwVar = gvVar.c;
                nwVar.s = gvVar.d;
                nwVar.w = gvVar.e;
            }
        } else {
            gvVar = this;
            i3 = 1;
        }
        gvVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockFooter pageblockfooter) {
        this.f = pageblockfooter;
        requestLayout();
    }
}
