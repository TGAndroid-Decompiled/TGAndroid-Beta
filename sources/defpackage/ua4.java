package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class ua4 extends jw3 {
    public final fm f2;
    public int g2;
    public final ho h2;
    public final int i2;
    public final iwb j2;

    public ua4(Activity activity, iwb iwbVar, int i, iwb iwbVar2) {
        super(activity, iwbVar);
        this.i2 = i;
        this.j2 = iwbVar2;
        this.f2 = new fm(this);
        ho hoVar = new ho(false, true, true);
        this.h2 = hoVar;
        hoVar.n(0.2f, 160L, t63.h);
        hoVar.w(bm.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = nwb.p7;
        } else {
            i = nwb.P5;
        }
        int a = this.f2.a(nwb.w0(i, this.j2), false);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131748825, null));
        spannableStringBuilder2.setSpan(new pgc(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, kh6.M0(2131751702, null));
        menu.add(2131296498, 2131296505, 9, kh6.M0(2131746003, null));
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
