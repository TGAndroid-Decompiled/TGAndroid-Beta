package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class dr extends pj6 implements fr {
    public CharSequence W;
    public ar X;
    public final Rect Y;
    public int Z;
    public final gr a0;

    public dr(gr grVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.a0 = grVar;
        this.Y = new Rect();
        this.I = grVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new br(this, (byte) 0);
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
    public final void k(int i) {
        this.Z = i;
    }

    @Override
    public final void l(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        oq oqVar = this.S;
        boolean isShowing = oqVar.isShowing();
        r();
        oqVar.setInputMethodMode(2);
        g();
        jx3 jx3Var = this.c;
        jx3Var.setChoiceMode(1);
        xq.d(jx3Var, i);
        xq.c(jx3Var, i2);
        gr grVar = this.a0;
        int selectedItemPosition = grVar.getSelectedItemPosition();
        jx3 jx3Var2 = this.c;
        if (oqVar.isShowing() && jx3Var2 != null) {
            jx3Var2.setListSelectionHidden(false);
            jx3Var2.setSelection(selectedItemPosition);
            if (jx3Var2.getChoiceMode() != 0) {
                jx3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = grVar.getViewTreeObserver()) != null) {
            vq vqVar = new vq(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(vqVar);
            oqVar.setOnDismissListener(new cr(this, vqVar, (byte) 0));
        }
    }

    @Override
    public final void n(ListAdapter listAdapter) {
        super.n(listAdapter);
        this.X = (ar) listAdapter;
    }

    public final void r() {
        int i;
        int i2;
        oq oqVar = this.S;
        Drawable background = oqVar.getBackground();
        gr grVar = this.a0;
        Rect rect = grVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (z3d.a(grVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = grVar.getPaddingLeft();
        int paddingRight = grVar.getPaddingRight();
        int width = grVar.getWidth();
        int i3 = grVar.h;
        if (i3 == -2) {
            int a = grVar.a(this.X, oqVar.getBackground());
            int i4 = (grVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i3);
        }
        if (z3d.a(grVar)) {
            i2 = (((width - paddingRight) - this.e) - this.Z) + i;
        } else {
            i2 = paddingLeft + this.Z + i;
        }
        this.f = i2;
    }
}
