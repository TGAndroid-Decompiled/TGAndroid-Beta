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
public final class nw extends View implements stb, vw {
    public tw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final gn5 e;
    public final vx f;

    public nw(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.e = gn5Var;
        this.f = vxVar;
    }

    @Override
    public int getBoundLeft() {
        tw twVar = this.a;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.h(this.e, 18.0f, twVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        tw twVar = this.a;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.e, 18.0f, twVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        tw twVar = this.a;
        if (twVar == null) {
            return -1;
        }
        int i = twVar.s;
        return er8.C(this.e, 18.0f, twVar.o() + i);
    }

    public int getMinWidth() {
        return er8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.a;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.a;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.a;
        if (twVar != null) {
            twVar.h(this);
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
        tw twVar = this.a;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, twVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nw nwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        gn5 gn5Var = this.e;
        gn5Var.getClass();
        this.c = ul.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                gn5Var.getClass();
                i3 = ul.M(8.0f);
                gn5Var.getClass();
                this.d = ul.M(16.0f);
            } else {
                gn5Var.getClass();
                this.d = ul.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            gn5 gn5Var2 = this.e;
            int h = er8.h(gn5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            vx vxVar = this.f;
            if (vxVar != null && vxVar.H) {
                alignment = d8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            nwVar = this;
            tw n = o.n(gn5Var2, nwVar, null, richText, h, 0, pageblocktitle2, alignment, 0, this.f);
            nwVar.a = n;
            if (n != null) {
                gn5Var.getClass();
                i3 += nwVar.a.d.getHeight() + ul.M(16.0f);
                tw twVar = nwVar.a;
                twVar.s = nwVar.c;
                twVar.w = nwVar.d;
            }
        } else {
            nwVar = this;
            i3 = 1;
        }
        nwVar.setMeasuredDimension(size, i3);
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
