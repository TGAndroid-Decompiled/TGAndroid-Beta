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
public final class ux extends View implements l6c, dy {
    public ay a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final iv5 e;
    public final dz f;

    public ux(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.e = iv5Var;
        this.f = dzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.a;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override
    public int getBoundLeft() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.i(this.e, 18.0f, ayVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.D(this.e, 18.0f, ayVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.D(this.e, 18.0f, ayVar.o() + i);
    }

    public int getMinWidth() {
        return j19.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.a;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.a;
        if (ayVar != null) {
            ayVar.h(this);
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
        ay ayVar = this.a;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, ayVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ux uxVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        iv5 iv5Var = this.e;
        iv5Var.getClass();
        this.c = cn.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                iv5Var.getClass();
                i3 = cn.M(8.0f);
                iv5Var.getClass();
                this.d = cn.M(16.0f);
            } else {
                iv5Var.getClass();
                this.d = cn.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            iv5 iv5Var2 = this.e;
            int i4 = j19.i(iv5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            dz dzVar = this.f;
            if (dzVar != null && dzVar.K) {
                alignment = ekb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            uxVar = this;
            ay n = o.n(iv5Var2, uxVar, null, richText, i4, 0, pageblocktitle2, alignment, 0, this.f);
            uxVar.a = n;
            if (n != null) {
                iv5Var.getClass();
                i3 += uxVar.a.d.getHeight() + cn.M(16.0f);
                ay ayVar = uxVar.a;
                ayVar.s = uxVar.c;
                ayVar.w = uxVar.d;
            }
        } else {
            uxVar = this;
            i3 = 1;
        }
        uxVar.setMeasuredDimension(size, i3);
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
