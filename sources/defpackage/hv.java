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
public final class hv extends View implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public hv(Activity activity, tm5 tm5Var, qx qxVar) {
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
        if (this.f == null) {
            return;
        }
        ow owVar = this.c;
        tm5 tm5Var = this.a;
        if (owVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(tm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, tm5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, owVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hv hvVar;
        int i3;
        Layout.Alignment alignment;
        int C;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            tm5 tm5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                tm5Var.getClass();
                this.e = pl.M(8.0f);
                tm5Var.getClass();
                this.d = pl.M(18.0f);
            } else {
                this.e = 0;
                tm5Var.getClass();
                this.d = pl.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            tm5 tm5Var2 = this.a;
            int h = op8.h(tm5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            qx qxVar = this.b;
            if (qxVar != null && qxVar.H) {
                alignment = g6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            hvVar = this;
            ow n = o.n(tm5Var2, hvVar, null, richText, h, 0, pageblockfooter2, alignment, 0, this.b);
            hvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (hvVar.f.level > 0) {
                    C = op8.C(tm5Var, 8.0f, height);
                } else {
                    C = op8.C(tm5Var, 16.0f, height);
                }
                i3 = C;
                ow owVar = hvVar.c;
                owVar.s = hvVar.d;
                owVar.w = hvVar.e;
            }
        } else {
            hvVar = this;
            i3 = 1;
        }
        hvVar.setMeasuredDimension(size, i3);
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
