package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class gw3 extends fw3 {
    public final int f2;
    public final nvb g2;
    public final boolean h2;
    public final hw3 i2;

    public gw3(hw3 hw3Var, Context context, nvb nvbVar, int i, nvb nvbVar2, boolean z) {
        super(context, nvbVar);
        this.i2 = hw3Var;
        this.f2 = i;
        this.g2 = nvbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        hw3 hw3Var = this.i2;
        zn znVar = hw3Var.y;
        yl ylVar = hw3Var.w;
        if (hw3Var.x <= 0) {
            i = svb.p7;
        } else {
            i = svb.P5;
        }
        znVar.u(ylVar.a(svb.w0(i, this.g2), false));
        int min = Math.min(ul.M(52.0f), getHeight());
        znVar.setBounds(getScrollX(), getHeight() - min, ul.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        znVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131748834, null));
        spannableStringBuilder2.setSpan(new vfc(ul.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fg6.M0(2131744032, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new kub(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, fg6.M0(2131746012, null));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hw3 hw3Var = this.i2;
        zn znVar = hw3Var.y;
        if (znVar != null && this.f2 > 0) {
            znVar.a();
            hw3Var.c();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i2.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
