package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class dw extends View implements bhe, mx {
    public final kp5 a;
    public final my b;
    public kx c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public dw(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.a = kp5Var;
        this.b = myVar;
    }

    @Override
    public int getBoundLeft() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return vs8.i(this.a, 18.0f, kxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return vs8.D(this.a, 18.0f, kxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return vs8.D(this.a, 18.0f, kxVar.o() + i);
    }

    public int getMinWidth() {
        return vs8.a(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        kx kxVar = this.c;
        kp5 kp5Var = this.a;
        if (kxVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(kp5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, kp5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754860, l.g(this.a, this.b, kxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dw dwVar;
        int i3;
        Layout.Alignment alignment;
        int D;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            kp5 kp5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                kp5Var.getClass();
                this.e = nm.M(8.0f);
                kp5Var.getClass();
                this.d = nm.M(18.0f);
            } else {
                this.e = 0;
                kp5Var.getClass();
                this.d = nm.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            kp5 kp5Var2 = this.a;
            int i5 = vs8.i(kp5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            my myVar = this.b;
            if (myVar != null && myVar.K) {
                alignment = t8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            dwVar = this;
            kx n = l.n(kp5Var2, dwVar, null, richText, i5, 0, pageblockfooter2, alignment, 0, this.b);
            dwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (dwVar.f.level > 0) {
                    D = vs8.D(kp5Var, 8.0f, height);
                } else {
                    D = vs8.D(kp5Var, 16.0f, height);
                }
                i3 = D;
                kx kxVar = dwVar.c;
                kxVar.s = dwVar.d;
                kxVar.w = dwVar.e;
            }
        } else {
            dwVar = this;
            i3 = 1;
        }
        dwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockFooter pageblockfooter) {
        this.f = pageblockfooter;
        requestLayout();
    }
}
