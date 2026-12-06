package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class qa4 extends fw3 {
    public final yl f2;
    public int g2;
    public final zn h2;
    public final int i2;
    public final nvb j2;

    public qa4(Activity activity, nvb nvbVar, int i, nvb nvbVar2) {
        super(activity, nvbVar);
        this.i2 = i;
        this.j2 = nvbVar2;
        this.f2 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.h2 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.setCallback(this);
        znVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = svb.p7;
        } else {
            i = svb.P5;
        }
        int a = this.f2.a(svb.w0(i, this.j2), false);
        zn znVar = this.h2;
        znVar.u(a);
        znVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        znVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131748834, null));
        spannableStringBuilder2.setSpan(new vfc(ul.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, fg6.M0(2131751702, null));
        menu.add(2131296498, 2131296505, 9, fg6.M0(2131746012, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        zn znVar = this.h2;
        if (znVar != null) {
            this.g2 = this.i2 - charSequence.length();
            znVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            znVar.t(valueOf, true, true);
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
