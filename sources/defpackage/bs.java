package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class bs extends sk6 implements ds {
    public CharSequence W;
    public yr X;
    public final Rect Y;
    public int Z;
    public final es a0;

    public bs(es esVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.a0 = esVar;
        this.Y = new Rect();
        this.I = esVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new zr(this, (byte) 0);
    }

    @Override
    public final CharSequence e() {
        return this.W;
    }

    @Override
    public final void h(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override
    public final void l(int i) {
        this.Z = i;
    }

    @Override
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        mr mrVar = this.S;
        boolean isShowing = mrVar.isShowing();
        r();
        mrVar.setInputMethodMode(2);
        f();
        ly3 ly3Var = this.c;
        ly3Var.setChoiceMode(1);
        vr.d(ly3Var, i);
        vr.c(ly3Var, i2);
        es esVar = this.a0;
        int selectedItemPosition = esVar.getSelectedItemPosition();
        ly3 ly3Var2 = this.c;
        if (mrVar.isShowing() && ly3Var2 != null) {
            ly3Var2.setListSelectionHidden(false);
            ly3Var2.setSelection(selectedItemPosition);
            if (ly3Var2.getChoiceMode() != 0) {
                ly3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = esVar.getViewTreeObserver()) != null) {
            tr trVar = new tr(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(trVar);
            mrVar.setOnDismissListener(new as(this, trVar, (byte) 0));
        }
    }

    @Override
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.X = (yr) listAdapter;
    }

    public final void r() {
        int i;
        int i2;
        mr mrVar = this.S;
        Drawable background = mrVar.getBackground();
        es esVar = this.a0;
        Rect rect = esVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (ppe.a(esVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = esVar.getPaddingLeft();
        int paddingRight = esVar.getPaddingRight();
        int width = esVar.getWidth();
        int i3 = esVar.h;
        if (i3 == -2) {
            int a = esVar.a(this.X, mrVar.getBackground());
            int i4 = (esVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i3);
        }
        if (ppe.a(esVar)) {
            i2 = (((width - paddingRight) - this.e) - this.Z) + i;
        } else {
            i2 = paddingLeft + this.Z + i;
        }
        this.f = i2;
    }
}
