package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class oq extends pb6 implements qq {
    public CharSequence T;
    public lq U;
    public final Rect V;
    public int W;
    public final rq X;

    public oq(rq rqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.X = rqVar;
        this.V = new Rect();
        this.F = rqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new mq(this, (byte) 0);
    }

    @Override
    public final CharSequence d() {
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
        zp zpVar = this.P;
        boolean isShowing = zpVar.isShowing();
        s();
        zpVar.setInputMethodMode(2);
        h();
        wt3 wt3Var = this.c;
        wt3Var.setChoiceMode(1);
        iq.d(wt3Var, i);
        iq.c(wt3Var, i2);
        rq rqVar = this.X;
        int selectedItemPosition = rqVar.getSelectedItemPosition();
        wt3 wt3Var2 = this.c;
        if (zpVar.isShowing() && wt3Var2 != null) {
            wt3Var2.setListSelectionHidden(false);
            wt3Var2.setSelection(selectedItemPosition);
            if (wt3Var2.getChoiceMode() != 0) {
                wt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = rqVar.getViewTreeObserver()) != null) {
            gq gqVar = new gq(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(gqVar);
            zpVar.setOnDismissListener(new nq(this, gqVar, (byte) 0));
        }
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (lq) listAdapter;
    }

    public final void s() {
        int i;
        int i2;
        zp zpVar = this.P;
        Drawable background = zpVar.getBackground();
        rq rqVar = this.X;
        Rect rect = rqVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (gpc.a(rqVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = rqVar.getPaddingLeft();
        int paddingRight = rqVar.getPaddingRight();
        int width = rqVar.getWidth();
        int i3 = rqVar.h;
        if (i3 == -2) {
            int a = rqVar.a(this.U, zpVar.getBackground());
            int i4 = (rqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (gpc.a(rqVar)) {
            i2 = (((width - paddingRight) - this.e) - this.W) + i;
        } else {
            i2 = paddingLeft + this.W + i;
        }
        this.f = i2;
    }
}
