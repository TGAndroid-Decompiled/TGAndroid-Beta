package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class uq extends gc6 implements wq {
    public CharSequence T;
    public rq U;
    public final Rect V;
    public int W;
    public final xq X;

    public uq(xq xqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.X = xqVar;
        this.V = new Rect();
        this.F = xqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new sq(this, (byte) 0);
    }

    @Override
    public final CharSequence f() {
        return this.T;
    }

    @Override
    public final void i(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override
    public final void l(int i) {
        this.W = i;
    }

    @Override
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        fq fqVar = this.P;
        boolean isShowing = fqVar.isShowing();
        s();
        fqVar.setInputMethodMode(2);
        g();
        cu3 cu3Var = this.c;
        cu3Var.setChoiceMode(1);
        oq.d(cu3Var, i);
        oq.c(cu3Var, i2);
        xq xqVar = this.X;
        int selectedItemPosition = xqVar.getSelectedItemPosition();
        cu3 cu3Var2 = this.c;
        if (fqVar.isShowing() && cu3Var2 != null) {
            cu3Var2.setListSelectionHidden(false);
            cu3Var2.setSelection(selectedItemPosition);
            if (cu3Var2.getChoiceMode() != 0) {
                cu3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = xqVar.getViewTreeObserver()) != null) {
            mq mqVar = new mq(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(mqVar);
            fqVar.setOnDismissListener(new tq(this, mqVar, (byte) 0));
        }
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (rq) listAdapter;
    }

    public final void s() {
        int i;
        int i2;
        fq fqVar = this.P;
        Drawable background = fqVar.getBackground();
        xq xqVar = this.X;
        Rect rect = xqVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (drc.a(xqVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = xqVar.getPaddingLeft();
        int paddingRight = xqVar.getPaddingRight();
        int width = xqVar.getWidth();
        int i3 = xqVar.h;
        if (i3 == -2) {
            int a = xqVar.a(this.U, fqVar.getBackground());
            int i4 = (xqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (drc.a(xqVar)) {
            i2 = (((width - paddingRight) - this.e) - this.W) + i;
        } else {
            i2 = paddingLeft + this.W + i;
        }
        this.f = i2;
    }
}
