package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class hb4 extends vw3 {
    public final fm f2;
    public int g2;
    public final io h2;
    public final int i2;
    public final rxb j2;

    public hb4(Activity activity, rxb rxbVar, int i, rxb rxbVar2) {
        super(activity, rxbVar);
        this.i2 = i;
        this.j2 = rxbVar2;
        this.f2 = new fm(this);
        io ioVar = new io(false, true, true);
        this.h2 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = vxb.j7;
        } else {
            i = vxb.J5;
        }
        int a = this.f2.a(vxb.u0(i, this.j2), false);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fi6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new whc(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, fi6.M0(2131751703, null));
        menu.add(2131296498, 2131296505, 9, fi6.M0(2131745979, null));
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
