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
public final class rv extends View implements pyb, ax {
    public final up5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public rv(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.a = up5Var;
        this.b = ayVar;
    }

    @Override
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return vu8.i(this.a, 18.0f, ywVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return vu8.D(this.a, 18.0f, ywVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return vu8.D(this.a, 18.0f, ywVar.o() + i);
    }

    public int getMinWidth() {
        return vu8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        yw ywVar = this.c;
        up5 up5Var = this.a;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(up5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, up5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, ywVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rv rvVar;
        int i3;
        Layout.Alignment alignment;
        int D;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            up5 up5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                up5Var.getClass();
                this.e = bm.M(8.0f);
                up5Var.getClass();
                this.d = bm.M(18.0f);
            } else {
                this.e = 0;
                up5Var.getClass();
                this.d = bm.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            up5 up5Var2 = this.a;
            int i5 = vu8.i(up5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            ay ayVar = this.b;
            if (ayVar != null && ayVar.H) {
                alignment = gcb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            rvVar = this;
            yw n = o.n(up5Var2, rvVar, null, richText, i5, 0, pageblockfooter2, alignment, 0, this.b);
            rvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (rvVar.f.level > 0) {
                    D = vu8.D(up5Var, 8.0f, height);
                } else {
                    D = vu8.D(up5Var, 16.0f, height);
                }
                i3 = D;
                yw ywVar = rvVar.c;
                ywVar.s = rvVar.d;
                ywVar.w = rvVar.e;
            }
        } else {
            rvVar = this;
            i3 = 1;
        }
        rvVar.setMeasuredDimension(size, i3);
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
