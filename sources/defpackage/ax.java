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
public final class ax extends View implements xje, mx {
    public final mp5 a;
    public final my b;
    public kx c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubtitle f;

    public ax(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
    }

    @Override
    public int getBoundLeft() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return nu8.i(this.a, 18.0f, kxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return nu8.D(this.a, 18.0f, kxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        int i = kxVar.s;
        return nu8.D(this.a, 18.0f, kxVar.o() + i);
    }

    public int getMinWidth() {
        return nu8.a(this);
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
        if (this.f != null && this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754858, l.g(this.a, this.b, kxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ax axVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        mp5 mp5Var = this.a;
        mp5Var.getClass();
        this.d = nm.M(18.0f);
        mp5Var.getClass();
        this.e = nm.M(8.0f);
        TL_iv.pageBlockSubtitle pageblocksubtitle = this.f;
        if (pageblocksubtitle != null) {
            TL_iv.RichText richText = pageblocksubtitle.text;
            mp5 mp5Var2 = this.a;
            int i4 = nu8.i(mp5Var2, 36.0f, size);
            TL_iv.pageBlockSubtitle pageblocksubtitle2 = this.f;
            my myVar = this.b;
            if (myVar != null && myVar.K) {
                alignment = mab.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            axVar = this;
            kx n = l.n(mp5Var2, axVar, null, richText, i4, 0, pageblocksubtitle2, alignment, 0, this.b);
            axVar.c = n;
            if (n != null) {
                mp5Var.getClass();
                i3 = axVar.c.d.getHeight() + nm.M(16.0f);
                kx kxVar = axVar.c;
                kxVar.s = axVar.d;
                kxVar.w = axVar.e;
            } else {
                i3 = 0;
            }
        } else {
            axVar = this;
            i3 = 1;
        }
        axVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockSubtitle pageblocksubtitle) {
        this.f = pageblocksubtitle;
        requestLayout();
    }
}
