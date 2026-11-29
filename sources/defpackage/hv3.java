package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class hv3 extends gv3 {
    public final int f2;
    public final wqb g2;
    public final boolean h2;
    public final iv3 i2;

    public hv3(iv3 iv3Var, Context context, wqb wqbVar, int i, wqb wqbVar2, boolean z) {
        super(context, wqbVar);
        this.i2 = iv3Var;
        this.f2 = i;
        this.g2 = wqbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        iv3 iv3Var = this.i2;
        io ioVar = iv3Var.y;
        lm lmVar = iv3Var.w;
        if (iv3Var.x <= 0) {
            i = brb.p7;
        } else {
            i = brb.P5;
        }
        ioVar.u(lmVar.a(brb.v0(i, this.g2), false));
        int min = Math.min(hm.L(52.0f), getHeight());
        ioVar.setBounds(getScrollX(), getHeight() - min, hm.L(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        ioVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753632, null));
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131748809, null));
        spannableStringBuilder2.setSpan(new bbc(hm.n1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(nd6.M0(2131744058, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new tpb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, nd6.M0(2131746032, null));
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
        io ioVar = iv3Var.y;
        if (ioVar != null && this.f2 > 0) {
            ioVar.a();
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
