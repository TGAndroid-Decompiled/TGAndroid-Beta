package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
public final class br extends kd6 implements dr {
    public CharSequence T;
    public yq U;
    public final Rect V;
    public int W;
    public final er X;

    public br(er erVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.X = erVar;
        this.V = new Rect();
        this.F = erVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new zq(this, (byte) 0);
    }

    @Override
    public final CharSequence e() {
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
        mq mqVar = this.P;
        boolean isShowing = mqVar.isShowing();
        s();
        mqVar.setInputMethodMode(2);
        f();
        eu3 eu3Var = this.c;
        eu3Var.setChoiceMode(1);
        vq.d(eu3Var, i);
        vq.c(eu3Var, i2);
        er erVar = this.X;
        int selectedItemPosition = erVar.getSelectedItemPosition();
        eu3 eu3Var2 = this.c;
        if (mqVar.isShowing() && eu3Var2 != null) {
            eu3Var2.setListSelectionHidden(false);
            eu3Var2.setSelection(selectedItemPosition);
            if (eu3Var2.getChoiceMode() != 0) {
                eu3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = erVar.getViewTreeObserver()) != null) {
            tq tqVar = new tq(this, (byte) 1);
            viewTreeObserver.addOnGlobalLayoutListener(tqVar);
            mqVar.setOnDismissListener(new ar(this, tqVar, (byte) 0));
        }
    }

    @Override
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.U = (yq) listAdapter;
    }

    public final void s() {
        int i;
        int i2;
        mq mqVar = this.P;
        Drawable background = mqVar.getBackground();
        er erVar = this.X;
        Rect rect = erVar.n;
        if (background != null) {
            background.getPadding(rect);
            if (mrc.a(erVar)) {
                i = rect.right;
            } else {
                i = -rect.left;
            }
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = erVar.getPaddingLeft();
        int paddingRight = erVar.getPaddingRight();
        int width = erVar.getWidth();
        int i3 = erVar.h;
        if (i3 == -2) {
            int a = erVar.a(this.U, mqVar.getBackground());
            int i4 = (erVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i4) {
                a = i4;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (mrc.a(erVar)) {
            i2 = (((width - paddingRight) - this.e) - this.W) + i;
        } else {
            i2 = paddingLeft + this.W + i;
        }
        this.f = i2;
    }
}
