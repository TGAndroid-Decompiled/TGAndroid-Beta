package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class pq extends bc6 implements rq {
    public CharSequence T;
    public mq U;
    public final Rect V;
    public int W;
    public final sq X;

    public pq(sq sqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.X = sqVar;
        this.V = new Rect();
        this.F = sqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new nq(this, (byte) 0);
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
        aq aqVar = this.P;
        boolean isShowing = aqVar.isShowing();
        s();
        aqVar.setInputMethodMode(2);
        g();
        yt3 yt3Var = this.c;
        yt3Var.setChoiceMode(1);
        jq.d(yt3Var, i);
        jq.c(yt3Var, i2);
        sq sqVar = this.X;
        int selectedItemPosition = sqVar.getSelectedItemPosition();
        yt3 yt3Var2 = this.c;
        if (aqVar.isShowing() && yt3Var2 != null) {
            yt3Var2.setListSelectionHidden(false);
            yt3Var2.setSelection(selectedItemPosition);
            if (yt3Var2.getChoiceMode() != 0) {
                yt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = sqVar.getViewTreeObserver()) != null) {
            hq hqVar = new hq(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(hqVar);
            aqVar.setOnDismissListener(new oq(this, hqVar, (byte) 0));
        }
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (mq) listAdapter;
    }

    public final void s() {
        int i;
        int i2;
        aq aqVar = this.P;
        Drawable background = aqVar.getBackground();
        sq sqVar = this.X;
        Rect rect = sqVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (wqc.a(sqVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = sqVar.getPaddingLeft();
        int paddingRight = sqVar.getPaddingRight();
        int width = sqVar.getWidth();
        int i3 = sqVar.h;
        if (i3 == -2) {
            int a = sqVar.a(this.U, aqVar.getBackground());
            int i4 = (sqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (wqc.a(sqVar)) {
            i2 = (((width - paddingRight) - this.e) - this.W) + i;
        } else {
            i2 = paddingLeft + this.W + i;
        }
        this.f = i2;
    }
}
