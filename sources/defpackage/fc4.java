package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class fc4 extends ox3 {
    public final rm i2;
    public int j2;
    public final uo k2;
    public final int l2;
    public final ule m2;

    public fc4(Activity activity, ule uleVar, int i, ule uleVar2) {
        super(activity, uleVar);
        this.l2 = i;
        this.m2 = uleVar2;
        this.i2 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.k2 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.setCallback(this);
        uoVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.j2 < 0) {
            i = yle.j7;
        } else {
            i = yle.J5;
        }
        int a = this.i2.a(yle.u0(i, this.m2), false);
        uo uoVar = this.k2;
        uoVar.u(a);
        uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        uoVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new s6f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, fj6.M0(2131751667, null));
        menu.add(2131296498, 2131296505, 9, fj6.M0(2131745868, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        uo uoVar = this.k2;
        if (uoVar != null) {
            this.j2 = this.l2 - charSequence.length();
            uoVar.a();
            if (this.j2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.j2);
            }
            uoVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.k2 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
