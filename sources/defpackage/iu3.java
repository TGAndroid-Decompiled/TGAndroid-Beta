package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class iu3 extends hu3 {
    public final int f2;
    public final kqb g2;
    public final boolean h2;
    public final ju3 i2;

    public iu3(ju3 ju3Var, Context context, kqb kqbVar, int i, kqb kqbVar2, boolean z) {
        super(context, kqbVar);
        this.i2 = ju3Var;
        this.f2 = i;
        this.g2 = kqbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        ju3 ju3Var = this.i2;
        gn gnVar = ju3Var.y;
        kl klVar = ju3Var.w;
        if (ju3Var.x <= 0) {
            i = pqb.p7;
        } else {
            i = pqb.P5;
        }
        gnVar.u(klVar.a(pqb.v0(i, this.g2), false));
        int min = Math.min(gl.M(52.0f), getHeight());
        gnVar.setBounds(getScrollX(), getHeight() - min, gl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        gnVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new qac(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(sc6.M0(2131744082, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new ipb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, sc6.M0(2131746056, null));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ju3 ju3Var = this.i2;
        gn gnVar = ju3Var.y;
        if (gnVar != null && this.f2 > 0) {
            gnVar.a();
            ju3Var.c();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i2.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
