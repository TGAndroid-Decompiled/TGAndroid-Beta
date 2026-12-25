package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class ds extends wk6 implements fs {
    public CharSequence W;
    public as X;
    public final Rect Y;
    public int Z;
    public final gs a0;

    public ds(gs gsVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.a0 = gsVar;
        this.Y = new Rect();
        this.I = gsVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new bs(this, (byte) 0);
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
        or orVar = this.S;
        boolean isShowing = orVar.isShowing();
        r();
        orVar.setInputMethodMode(2);
        g();
        py3 py3Var = this.c;
        py3Var.setChoiceMode(1);
        xr.d(py3Var, i);
        xr.c(py3Var, i2);
        gs gsVar = this.a0;
        int selectedItemPosition = gsVar.getSelectedItemPosition();
        py3 py3Var2 = this.c;
        if (orVar.isShowing() && py3Var2 != null) {
            py3Var2.setListSelectionHidden(false);
            py3Var2.setSelection(selectedItemPosition);
            if (py3Var2.getChoiceMode() != 0) {
                py3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = gsVar.getViewTreeObserver()) != null) {
            vr vrVar = new vr(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(vrVar);
            orVar.setOnDismissListener(new cs(this, vrVar, (byte) 0));
        }
    }

    @Override
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.X = (as) listAdapter;
    }

    public final void r() {
        int i;
        int i2;
        or orVar = this.S;
        Drawable background = orVar.getBackground();
        gs gsVar = this.a0;
        Rect rect = gsVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (y4d.a(gsVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = gsVar.getPaddingLeft();
        int paddingRight = gsVar.getPaddingRight();
        int width = gsVar.getWidth();
        int i3 = gsVar.h;
        if (i3 == -2) {
            int a = gsVar.a(this.X, orVar.getBackground());
            int i4 = (gsVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i3);
        }
        if (y4d.a(gsVar)) {
            i2 = (((width - paddingRight) - this.e) - this.Z) + i;
        } else {
            i2 = paddingLeft + this.Z + i;
        }
        this.f = i2;
    }
}
