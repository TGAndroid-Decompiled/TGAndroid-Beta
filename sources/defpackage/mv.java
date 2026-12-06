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
public final class mv extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public mv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override
    public int getBoundLeft() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.h(this.a, 18.0f, twVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.a, 18.0f, twVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.a, 18.0f, twVar.o() + i);
    }

    public int getMinWidth() {
        return er8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        tw twVar = this.c;
        gn5 gn5Var = this.a;
        if (twVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(gn5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, gn5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, twVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mv mvVar;
        int i3;
        Layout.Alignment alignment;
        int C;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            gn5 gn5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                gn5Var.getClass();
                this.e = ul.M(8.0f);
                gn5Var.getClass();
                this.d = ul.M(18.0f);
            } else {
                this.e = 0;
                gn5Var.getClass();
                this.d = ul.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            gn5 gn5Var2 = this.a;
            int h = er8.h(gn5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            vx vxVar = this.b;
            if (vxVar != null && vxVar.H) {
                alignment = d8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            mvVar = this;
            tw n = o.n(gn5Var2, mvVar, null, richText, h, 0, pageblockfooter2, alignment, 0, this.b);
            mvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (mvVar.f.level > 0) {
                    C = er8.C(gn5Var, 8.0f, height);
                } else {
                    C = er8.C(gn5Var, 16.0f, height);
                }
                i3 = C;
                tw twVar = mvVar.c;
                twVar.s = mvVar.d;
                twVar.w = mvVar.e;
            }
        } else {
            mvVar = this;
            i3 = 1;
        }
        mvVar.setMeasuredDimension(size, i3);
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
