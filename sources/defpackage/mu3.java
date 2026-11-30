package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class mu3 extends lu3 {
    public final int f2;
    public final trb g2;
    public final boolean h2;
    public final nu3 i2;

    public mu3(nu3 nu3Var, Context context, trb trbVar, int i, trb trbVar2, boolean z) {
        super(context, trbVar);
        this.i2 = nu3Var;
        this.f2 = i;
        this.g2 = trbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        nu3 nu3Var = this.i2;
        hn hnVar = nu3Var.y;
        ll llVar = nu3Var.w;
        if (nu3Var.x <= 0) {
            i = xrb.p7;
        } else {
            i = xrb.P5;
        }
        hnVar.u(llVar.a(xrb.v0(i, this.g2), false));
        int min = Math.min(hl.M(52.0f), getHeight());
        hnVar.setBounds(getScrollX(), getHeight() - min, hl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hnVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new xbc(hl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xd6.M0(2131744082, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new qqb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, xd6.M0(2131746056, null));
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
        nu3 nu3Var = this.i2;
        hn hnVar = nu3Var.y;
        if (hnVar != null && this.f2 > 0) {
            hnVar.a();
            nu3Var.c();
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
