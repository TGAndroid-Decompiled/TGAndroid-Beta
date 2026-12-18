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
public final class tv extends View implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public tv(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
    }

    @Override
    public int getBoundLeft() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.h(this.a, 18.0f, axVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.D(this.a, 18.0f, axVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        int i = axVar.s;
        return wz8.D(this.a, 18.0f, axVar.o() + i);
    }

    public int getMinWidth() {
        return wz8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        ax axVar = this.c;
        bu5 bu5Var = this.a;
        if (axVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(bu5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, bu5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ax axVar = this.c;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, axVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tv tvVar;
        int i3;
        Layout.Alignment alignment;
        int D;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            bu5 bu5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                bu5Var.getClass();
                this.e = cm.M(8.0f);
                bu5Var.getClass();
                this.d = cm.M(18.0f);
            } else {
                this.e = 0;
                bu5Var.getClass();
                this.d = cm.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            bu5 bu5Var2 = this.a;
            int h = wz8.h(bu5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            dy dyVar = this.b;
            if (dyVar != null && dyVar.K) {
                alignment = gib.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            tvVar = this;
            ax n = o.n(bu5Var2, tvVar, null, richText, h, 0, pageblockfooter2, alignment, 0, this.b);
            tvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (tvVar.f.level > 0) {
                    D = wz8.D(bu5Var, 8.0f, height);
                } else {
                    D = wz8.D(bu5Var, 16.0f, height);
                }
                i3 = D;
                ax axVar = tvVar.c;
                axVar.s = tvVar.d;
                axVar.w = tvVar.e;
            }
        } else {
            tvVar = this;
            i3 = 1;
        }
        tvVar.setMeasuredDimension(size, i3);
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
