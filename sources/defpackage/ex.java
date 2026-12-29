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
public final class ex extends View implements xje, mx {
    public kx a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final mp5 e;
    public final my f;

    public ex(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.e = mp5Var;
        this.f = myVar;
    }

    @Override
    public int getBoundLeft() {
        kx kxVar = this.a;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return nu8.i(this.e, 18.0f, kxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        kx kxVar = this.a;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return nu8.D(this.e, 18.0f, kxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        kx kxVar = this.a;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return nu8.D(this.e, 18.0f, kxVar.o() + i);
    }

    public int getMinWidth() {
        return nu8.a(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.a;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.a;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.a;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b != null && this.a != null) {
            canvas.save();
            canvas.translate(this.c, this.d);
            l.s(this.e, canvas, this, 0);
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
        kx kxVar = this.a;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754848, l.g(this.e, this.f, kxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ex exVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        mp5 mp5Var = this.e;
        mp5Var.getClass();
        this.c = nm.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                mp5Var.getClass();
                i3 = nm.M(8.0f);
                mp5Var.getClass();
                this.d = nm.M(16.0f);
            } else {
                mp5Var.getClass();
                this.d = nm.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            mp5 mp5Var2 = this.e;
            int i4 = nu8.i(mp5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            my myVar = this.f;
            if (myVar != null && myVar.K) {
                alignment = mab.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            exVar = this;
            kx n = l.n(mp5Var2, exVar, null, richText, i4, 0, pageblocktitle2, alignment, 0, this.f);
            exVar.a = n;
            if (n != null) {
                mp5Var.getClass();
                i3 += exVar.a.d.getHeight() + nm.M(16.0f);
                kx kxVar = exVar.a;
                kxVar.s = exVar.c;
                kxVar.w = exVar.d;
            }
        } else {
            exVar = this;
            i3 = 1;
        }
        exVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTitle pageblocktitle) {
        this.b = pageblocktitle;
        requestLayout();
    }
}
