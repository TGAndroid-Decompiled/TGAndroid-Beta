package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class bg4 extends t04 {
    public final gn i2;
    public int j2;
    public final jp k2;
    public final int l2;
    public final h8c m2;

    public bg4(Activity activity, h8c h8cVar, int i, h8c h8cVar2) {
        super(activity, h8cVar);
        this.l2 = i;
        this.m2 = h8cVar2;
        this.i2 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.k2 = jpVar;
        jpVar.n(0.2f, 160L, m93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.j2 < 0) {
            i = l8c.j7;
        } else {
            i = l8c.J5;
        }
        int a = this.i2.a(l8c.u0(i, this.m2), false);
        jp jpVar = this.k2;
        jpVar.u(a);
        jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        jpVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131748726, null));
        spannableStringBuilder2.setSpan(new etc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, xo6.M0(2131751667, null));
        menu.add(2131296498, 2131296505, 9, xo6.M0(2131745898, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        jp jpVar = this.k2;
        if (jpVar != null) {
            this.j2 = this.l2 - charSequence.length();
            jpVar.a();
            if (this.j2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.j2);
            }
            jpVar.t(valueOf, true, true);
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
