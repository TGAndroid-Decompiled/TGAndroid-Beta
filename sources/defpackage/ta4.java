package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class ta4 extends hw3 {
    public final em f2;
    public int g2;
    public final ho h2;
    public final int i2;
    public final ewb j2;

    public ta4(Activity activity, ewb ewbVar, int i, ewb ewbVar2) {
        super(activity, ewbVar);
        this.i2 = i;
        this.j2 = ewbVar2;
        this.f2 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.h2 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = jwb.p7;
        } else {
            i = jwb.P5;
        }
        int a = this.f2.a(jwb.w0(i, this.j2), false);
        ho hoVar = this.h2;
        hoVar.u(a);
        hoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hoVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131748817, null));
        spannableStringBuilder2.setSpan(new dgc(am.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, jh6.M0(2131751703, null));
        menu.add(2131296498, 2131296505, 9, jh6.M0(2131745995, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        ho hoVar = this.h2;
        if (hoVar != null) {
            this.g2 = this.i2 - charSequence.length();
            hoVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            hoVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.h2 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
