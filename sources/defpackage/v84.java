package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class v84 extends hu3 {
    public final kl f2;
    public int g2;
    public final gn h2;
    public final int i2;
    public final kqb j2;

    public v84(Activity activity, kqb kqbVar, int i, kqb kqbVar2) {
        super(activity, kqbVar);
        this.i2 = i;
        this.j2 = kqbVar2;
        this.f2 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.h2 = gnVar;
        gnVar.n(0.2f, 160L, t43.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = pqb.p7;
        } else {
            i = pqb.P5;
        }
        int a = this.f2.a(pqb.v0(i, this.j2), false);
        gn gnVar = this.h2;
        gnVar.u(a);
        gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        gnVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new qac(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, sc6.M0(2131751701, null));
        menu.add(2131296498, 2131296505, 9, sc6.M0(2131746056, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        gn gnVar = this.h2;
        if (gnVar != null) {
            this.g2 = this.i2 - charSequence.length();
            gnVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            gnVar.t(valueOf, true, true);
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
