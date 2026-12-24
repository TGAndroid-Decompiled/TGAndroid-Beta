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
public final class tw extends View implements l6c, dy {
    public final iv5 a;
    public final dz b;
    public ay c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public tw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override
    public int getBoundLeft() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.i(this.a, 18.0f, ayVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.D(this.a, 18.0f, ayVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        int i = ayVar.s;
        return j19.D(this.a, 18.0f, ayVar.o() + i);
    }

    public int getMinWidth() {
        return j19.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        ay ayVar = this.c;
        iv5 iv5Var = this.a;
        if (ayVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(iv5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, iv5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, ayVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tw twVar;
        int i3;
        Layout.Alignment alignment;
        int D;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            iv5 iv5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                iv5Var.getClass();
                this.e = cn.M(8.0f);
                iv5Var.getClass();
                this.d = cn.M(18.0f);
            } else {
                this.e = 0;
                iv5Var.getClass();
                this.d = cn.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            iv5 iv5Var2 = this.a;
            int i5 = j19.i(iv5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            dz dzVar = this.b;
            if (dzVar != null && dzVar.K) {
                alignment = ekb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            twVar = this;
            ay n = o.n(iv5Var2, twVar, null, richText, i5, 0, pageblockfooter2, alignment, 0, this.b);
            twVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (twVar.f.level > 0) {
                    D = j19.D(iv5Var, 8.0f, height);
                } else {
                    D = j19.D(iv5Var, 16.0f, height);
                }
                i3 = D;
                ay ayVar = twVar.c;
                ayVar.s = twVar.d;
                ayVar.w = twVar.e;
            }
        } else {
            twVar = this;
            i3 = 1;
        }
        twVar.setMeasuredDimension(size, i3);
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
