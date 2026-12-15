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
public final class rv extends View implements xvb, ax {
    public final ep5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public rv(Activity activity, ep5 ep5Var, ay ayVar) {
        super(activity);
        this.a = ep5Var;
        this.b = ayVar;
    }

    @Override
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return zs8.h(this.a, 18.0f, ywVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return zs8.D(this.a, 18.0f, ywVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        int i = ywVar.s;
        return zs8.D(this.a, 18.0f, ywVar.o() + i);
    }

    public int getMinWidth() {
        return zs8.a(this);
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
        ep5 ep5Var = this.a;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(ep5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, ep5Var, this.f, getMeasuredHeight());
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
            ep5 ep5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                ep5Var.getClass();
                this.e = bm.M(8.0f);
                ep5Var.getClass();
                this.d = bm.M(18.0f);
            } else {
                this.e = 0;
                ep5Var.getClass();
                this.d = bm.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            ep5 ep5Var2 = this.a;
            int h = zs8.h(ep5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            ay ayVar = this.b;
            if (ayVar != null && ayVar.H) {
                alignment = hab.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            rvVar = this;
            yw n = o.n(ep5Var2, rvVar, null, richText, h, 0, pageblockfooter2, alignment, 0, this.b);
            rvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (rvVar.f.level > 0) {
                    D = zs8.D(ep5Var, 8.0f, height);
                } else {
                    D = zs8.D(ep5Var, 16.0f, height);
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
