package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class ea4 extends xv3 {
    public final tm i2;
    public int j2;
    public final wo k2;
    public final int l2;
    public final wue m2;

    public ea4(Activity activity, wue wueVar, int i, wue wueVar2) {
        super(activity, wueVar);
        this.l2 = i;
        this.m2 = wueVar2;
        this.i2 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.k2 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.setCallback(this);
        woVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.j2 < 0) {
            i = ave.j7;
        } else {
            i = ave.J5;
        }
        int a = this.i2.a(ave.u0(i, this.m2), false);
        wo woVar = this.k2;
        woVar.u(a);
        woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        woVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new xef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, rf6.M0(2131751667, null));
        menu.add(2131296498, 2131296505, 9, rf6.M0(2131745868, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        wo woVar = this.k2;
        if (woVar != null) {
            this.j2 = this.l2 - charSequence.length();
            woVar.a();
            if (this.j2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.j2);
            }
            woVar.t(valueOf, true, true);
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
