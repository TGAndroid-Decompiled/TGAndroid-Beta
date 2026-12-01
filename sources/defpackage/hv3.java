package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class hv3 extends gv3 {
    public final int f2;
    public final ysb g2;
    public final boolean h2;
    public final iv3 i2;

    public hv3(iv3 iv3Var, Context context, ysb ysbVar, int i, ysb ysbVar2, boolean z) {
        super(context, ysbVar);
        this.i2 = iv3Var;
        this.f2 = i;
        this.g2 = ysbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        iv3 iv3Var = this.i2;
        gn gnVar = iv3Var.y;
        kl klVar = iv3Var.w;
        if (iv3Var.x <= 0) {
            i = ctb.p7;
        } else {
            i = ctb.P5;
        }
        gnVar.u(klVar.a(ctb.v0(i, this.g2), false));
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new cdc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ve6.M0(2131744082, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new vrb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, ve6.M0(2131746056, null));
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
        iv3 iv3Var = this.i2;
        gn gnVar = iv3Var.y;
        if (gnVar != null && this.f2 > 0) {
            gnVar.a();
            iv3Var.c();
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
