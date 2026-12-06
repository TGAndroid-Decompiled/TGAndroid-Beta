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
public final class jw extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubtitle f;

    public jw(Activity activity, gn5 gn5Var, vx vxVar) {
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
        if (this.f != null && this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(this.a, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, twVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jw jwVar;
        int i3;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        this.d = ul.M(18.0f);
        gn5Var.getClass();
        this.e = ul.M(8.0f);
        TL_iv.pageBlockSubtitle pageblocksubtitle = this.f;
        if (pageblocksubtitle != null) {
            TL_iv.RichText richText = pageblocksubtitle.text;
            gn5 gn5Var2 = this.a;
            int h = er8.h(gn5Var2, 36.0f, size);
            TL_iv.pageBlockSubtitle pageblocksubtitle2 = this.f;
            vx vxVar = this.b;
            if (vxVar != null && vxVar.H) {
                alignment = d8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            jwVar = this;
            tw n = o.n(gn5Var2, jwVar, null, richText, h, 0, pageblocksubtitle2, alignment, 0, this.b);
            jwVar.c = n;
            if (n != null) {
                gn5Var.getClass();
                i3 = jwVar.c.d.getHeight() + ul.M(16.0f);
                tw twVar = jwVar.c;
                twVar.s = jwVar.d;
                twVar.w = jwVar.e;
            } else {
                i3 = 0;
            }
        } else {
            jwVar = this;
            i3 = 1;
        }
        jwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockSubtitle pageblocksubtitle) {
        this.f = pageblocksubtitle;
        requestLayout();
    }
}
