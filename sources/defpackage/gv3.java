package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class gv3 extends fv3 {
    public final int f2;
    public final vsb g2;
    public final boolean h2;
    public final hv3 i2;

    public gv3(hv3 hv3Var, Context context, vsb vsbVar, int i, vsb vsbVar2, boolean z) {
        super(context, vsbVar);
        this.i2 = hv3Var;
        this.f2 = i;
        this.g2 = vsbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        hv3 hv3Var = this.i2;
        gn gnVar = hv3Var.y;
        kl klVar = hv3Var.w;
        if (hv3Var.x <= 0) {
            i = zsb.p7;
        } else {
            i = zsb.P5;
        }
        gnVar.u(klVar.a(zsb.v0(i, this.g2), false));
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zcc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zcc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ue6.M0(2131744082, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new srb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, ue6.M0(2131746056, null));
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
        hv3 hv3Var = this.i2;
        gn gnVar = hv3Var.y;
        if (gnVar != null && this.f2 > 0) {
            gnVar.a();
            hv3Var.c();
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
