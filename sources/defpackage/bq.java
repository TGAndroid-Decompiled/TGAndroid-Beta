package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class bq extends wa6 implements dq {
    public CharSequence T;
    public yp U;
    public final Rect V;
    public int W;
    public final eq X;

    public bq(eq eqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.X = eqVar;
        this.V = new Rect();
        this.F = eqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new zp(this, (byte) 0);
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
        mp mpVar = this.P;
        boolean isShowing = mpVar.isShowing();
        s();
        mpVar.setInputMethodMode(2);
        h();
        ct3 ct3Var = this.c;
        ct3Var.setChoiceMode(1);
        vp.d(ct3Var, i);
        vp.c(ct3Var, i2);
        eq eqVar = this.X;
        int selectedItemPosition = eqVar.getSelectedItemPosition();
        ct3 ct3Var2 = this.c;
        if (mpVar.isShowing() && ct3Var2 != null) {
            ct3Var2.setListSelectionHidden(false);
            ct3Var2.setSelection(selectedItemPosition);
            if (ct3Var2.getChoiceMode() != 0) {
                ct3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = eqVar.getViewTreeObserver()) != null) {
            tp tpVar = new tp(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(tpVar);
            mpVar.setOnDismissListener(new aq(this, tpVar, (byte) 0));
        }
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (yp) listAdapter;
    }

    public final void s() {
        int i;
        int i2;
        mp mpVar = this.P;
        Drawable background = mpVar.getBackground();
        eq eqVar = this.X;
        Rect rect = eqVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (moc.a(eqVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = eqVar.getPaddingLeft();
        int paddingRight = eqVar.getPaddingRight();
        int width = eqVar.getWidth();
        int i3 = eqVar.h;
        if (i3 == -2) {
            int a = eqVar.a(this.U, mpVar.getBackground());
            int i4 = (eqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (moc.a(eqVar)) {
            i2 = (((width - paddingRight) - this.e) - this.W) + i;
        } else {
            i2 = paddingLeft + this.W + i;
        }
        this.f = i2;
    }
}
