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
public final class fw extends View implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public final int d;
    public int e;
    public TL_iv.pageBlockRelatedArticles f;

    public fw(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.d = am.M(18.0f);
        this.a = jo5Var;
        this.b = zxVar;
    }

    @Override
    public int getBoundLeft() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.h(this.a, 18.0f, xwVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.C(this.a, 18.0f, xwVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        int i = xwVar.s;
        return zr8.C(this.a, 18.0f, xwVar.o() + i);
    }

    public int getMinWidth() {
        return zr8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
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
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754852, o.g(this.a, this.b, xwVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fw fwVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = this.f;
        if (pageblockrelatedarticles != null) {
            TL_iv.pageBlockRelatedArticles pageblockrelatedarticles2 = this.f;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            zx zxVar = this.b;
            fwVar = this;
            xw n = o.n(this.a, fwVar, null, pageblockrelatedarticles.title, size - am.M(52.0f), 0, pageblockrelatedarticles2, alignment, 1, zxVar);
            fwVar.c = n;
            if (n != null) {
                fwVar.e = ((am.M(32.0f) - fwVar.c.d.getHeight()) / 2) + am.M(6.0f);
            }
        } else {
            fwVar = this;
        }
        if (fwVar.c != null) {
            fwVar.setMeasuredDimension(size, am.M(38.0f));
            xw xwVar = fwVar.c;
            xwVar.s = fwVar.d;
            xwVar.w = fwVar.e;
            return;
        }
        fwVar.setMeasuredDimension(size, 1);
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
