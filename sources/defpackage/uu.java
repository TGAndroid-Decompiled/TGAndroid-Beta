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
public final class uu extends View implements xpb, dw {
    public final al5 a;
    public final dx b;
    public bw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public uu(Activity activity, al5 al5Var, dx dxVar) {
        super(activity);
        this.a = al5Var;
        this.b = dxVar;
    }

    @Override
    public int getBoundLeft() {
        bw bwVar = this.c;
        if (bwVar == null) {
            return -1;
        }
        int i = bwVar.s;
        return tn8.h(this.a, 18.0f, bwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        bw bwVar = this.c;
        if (bwVar == null) {
            return -1;
        }
        int i = bwVar.s;
        return tn8.C(this.a, 18.0f, bwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        bw bwVar = this.c;
        if (bwVar == null) {
            return -1;
        }
        int i = bwVar.s;
        return tn8.C(this.a, 18.0f, bwVar.o() + i);
    }

    public int getMinWidth() {
        return tn8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        bw bwVar = this.c;
        al5 al5Var = this.a;
        if (bwVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(al5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, al5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        bw bwVar = this.c;
        if (bwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, bwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uu uuVar;
        int i3;
        Layout.Alignment alignment;
        int C;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            al5 al5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                al5Var.getClass();
                this.e = hl.M(8.0f);
                al5Var.getClass();
                this.d = hl.M(18.0f);
            } else {
                this.e = 0;
                al5Var.getClass();
                this.d = hl.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            al5 al5Var2 = this.a;
            int h = tn8.h(al5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            dx dxVar = this.b;
            if (dxVar != null && dxVar.H) {
                alignment = i4b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            uuVar = this;
            bw n = o.n(al5Var2, uuVar, null, richText, h, 0, pageblockfooter2, alignment, 0, this.b);
            uuVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (uuVar.f.level > 0) {
                    C = tn8.C(al5Var, 8.0f, height);
                } else {
                    C = tn8.C(al5Var, 16.0f, height);
                }
                i3 = C;
                bw bwVar = uuVar.c;
                bwVar.s = uuVar.d;
                bwVar.w = uuVar.e;
            }
        } else {
            uuVar = this;
            i3 = 1;
        }
        uuVar.setMeasuredDimension(size, i3);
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
