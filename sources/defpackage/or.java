package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class or extends re6 implements qr {
    public CharSequence W;
    public lr X;
    public final Rect Y;
    public int Z;
    public final rr a0;

    public or(rr rrVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.a0 = rrVar;
        this.Y = new Rect();
        this.I = rrVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new mr(this, (byte) 0);
    }

    @Override
    public final CharSequence e() {
        return this.W;
    }

    @Override
    public final void i(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override
    public final void m(int i) {
        this.Z = i;
    }

    @Override
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        zq zqVar = this.S;
        boolean isShowing = zqVar.isShowing();
        s();
        zqVar.setInputMethodMode(2);
        g();
        lv3 lv3Var = this.c;
        lv3Var.setChoiceMode(1);
        ir.d(lv3Var, i);
        ir.c(lv3Var, i2);
        rr rrVar = this.a0;
        int selectedItemPosition = rrVar.getSelectedItemPosition();
        lv3 lv3Var2 = this.c;
        if (zqVar.isShowing() && lv3Var2 != null) {
            lv3Var2.setListSelectionHidden(false);
            lv3Var2.setSelection(selectedItemPosition);
            if (lv3Var2.getChoiceMode() != 0) {
                lv3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = rrVar.getViewTreeObserver()) != null) {
            gr grVar = new gr(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(grVar);
            zqVar.setOnDismissListener(new nr(this, grVar, (byte) 0));
        }
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.X = (lr) listAdapter;
    }

    public final void s() {
        int i;
        int i2;
        zq zqVar = this.S;
        Drawable background = zqVar.getBackground();
        rr rrVar = this.a0;
        Rect rect = rrVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (akf.a(rrVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = rrVar.getPaddingLeft();
        int paddingRight = rrVar.getPaddingRight();
        int width = rrVar.getWidth();
        int i3 = rrVar.h;
        if (i3 == -2) {
            int a = rrVar.a(this.X, zqVar.getBackground());
            int i4 = (rrVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (akf.a(rrVar)) {
            i2 = (((width - paddingRight) - this.e) - this.Z) + i;
        } else {
            i2 = paddingLeft + this.Z + i;
        }
        this.f = i2;
    }
}
