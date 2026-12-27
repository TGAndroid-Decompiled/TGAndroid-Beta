package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class uf4 extends o04 {
    public final en i2;
    public int j2;
    public final hp k2;
    public final int l2;
    public final krd m2;

    public uf4(Activity activity, krd krdVar, int i, krd krdVar2) {
        super(activity, krdVar);
        this.l2 = i;
        this.m2 = krdVar2;
        this.i2 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.k2 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.j2 < 0) {
            i = ord.j7;
        } else {
            i = ord.J5;
        }
        int a = this.i2.a(ord.u0(i, this.m2), false);
        hp hpVar = this.k2;
        hpVar.u(a);
        hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hpVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new ice(an.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, qo6.M0(2131751667, null));
        menu.add(2131296498, 2131296505, 9, qo6.M0(2131745901, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        hp hpVar = this.k2;
        if (hpVar != null) {
            this.j2 = this.l2 - charSequence.length();
            hpVar.a();
            if (this.j2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.j2);
            }
            hpVar.t(valueOf, true, true);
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
