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
public final class iv extends View implements frb, cw {
    public final xl5 a;
    public final cx b;
    public aw c;
    public final int d;
    public int e;
    public TL_iv.pageBlockRelatedArticles f;

    public iv(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.d = gl.M(18.0f);
        this.a = xl5Var;
        this.b = cxVar;
    }

    @Override
    public int getBoundLeft() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return zo8.h(this.a, 18.0f, awVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return zo8.C(this.a, 18.0f, awVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        int i = awVar.s;
        return zo8.C(this.a, 18.0f, awVar.o() + i);
    }

    public int getMinWidth() {
        return zo8.a(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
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
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754852, o.g(this.a, this.b, awVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        iv ivVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = this.f;
        if (pageblockrelatedarticles != null) {
            TL_iv.pageBlockRelatedArticles pageblockrelatedarticles2 = this.f;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            cx cxVar = this.b;
            ivVar = this;
            aw n = o.n(this.a, ivVar, null, pageblockrelatedarticles.title, size - gl.M(52.0f), 0, pageblockrelatedarticles2, alignment, 1, cxVar);
            ivVar.c = n;
            if (n != null) {
                ivVar.e = ((gl.M(32.0f) - ivVar.c.d.getHeight()) / 2) + gl.M(6.0f);
            }
        } else {
            ivVar = this;
        }
        if (ivVar.c != null) {
            ivVar.setMeasuredDimension(size, gl.M(38.0f));
            aw awVar = ivVar.c;
            awVar.s = ivVar.d;
            awVar.w = ivVar.e;
            return;
        }
        ivVar.setMeasuredDimension(size, 1);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockRelatedArticles pageblockrelatedarticles) {
        this.f = pageblockrelatedarticles;
        requestLayout();
    }
}
