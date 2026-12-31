package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class qr extends db6 implements sr {
    public CharSequence W;
    public nr X;
    public final Rect Y;
    public int Z;
    public final tr a0;

    public qr(tr trVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.a0 = trVar;
        this.Y = new Rect();
        this.I = trVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new or(this, (byte) 0);
    }

    @Override
    public final CharSequence d() {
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
        br brVar = this.S;
        boolean isShowing = brVar.isShowing();
        s();
        brVar.setInputMethodMode(2);
        e();
        vt3 vt3Var = this.c;
        vt3Var.setChoiceMode(1);
        kr.d(vt3Var, i);
        kr.c(vt3Var, i2);
        tr trVar = this.a0;
        int selectedItemPosition = trVar.getSelectedItemPosition();
        vt3 vt3Var2 = this.c;
        if (brVar.isShowing() && vt3Var2 != null) {
            vt3Var2.setListSelectionHidden(false);
            vt3Var2.setSelection(selectedItemPosition);
            if (vt3Var2.getChoiceMode() != 0) {
                vt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = trVar.getViewTreeObserver()) != null) {
            ir irVar = new ir(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(irVar);
            brVar.setOnDismissListener(new pr(this, irVar, (byte) 0));
        }
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.X = (nr) listAdapter;
    }

    public final void s() {
        int i;
        int i2;
        br brVar = this.S;
        Drawable background = brVar.getBackground();
        tr trVar = this.a0;
        Rect rect = trVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (esf.a(trVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = trVar.getPaddingLeft();
        int paddingRight = trVar.getPaddingRight();
        int width = trVar.getWidth();
        int i3 = trVar.h;
        if (i3 == -2) {
            int a = trVar.a(this.X, brVar.getBackground());
            int i4 = (trVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (esf.a(trVar)) {
            i2 = (((width - paddingRight) - this.e) - this.Z) + i;
        } else {
            i2 = paddingLeft + this.Z + i;
        }
        this.f = i2;
    }
}
