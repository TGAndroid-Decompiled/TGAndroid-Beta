package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class p94 extends gv3 {
    public final lm f2;
    public int g2;
    public final io h2;
    public final int i2;
    public final wqb j2;

    public p94(Activity activity, wqb wqbVar, int i, wqb wqbVar2) {
        super(activity, wqbVar);
        this.i2 = i;
        this.j2 = wqbVar2;
        this.f2 = new lm(this);
        io ioVar = new io(false, true, true);
        this.h2 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = brb.p7;
        } else {
            i = brb.P5;
        }
        int a = this.f2.a(brb.v0(i, this.j2), false);
        io ioVar = this.h2;
        ioVar.u(a);
        ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        ioVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753632, null));
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131748809, null));
        spannableStringBuilder2.setSpan(new bbc(hm.n1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, nd6.M0(2131751677, null));
        menu.add(2131296498, 2131296505, 9, nd6.M0(2131746032, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        io ioVar = this.h2;
        if (ioVar != null) {
            this.g2 = this.i2 - charSequence.length();
            ioVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            ioVar.t(valueOf, true, true);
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
