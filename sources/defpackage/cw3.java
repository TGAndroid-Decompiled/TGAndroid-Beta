package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class cw3 extends bw3 {
    public final int f2;
    public final hvb g2;
    public final boolean h2;
    public final dw3 i2;

    public cw3(dw3 dw3Var, Context context, hvb hvbVar, int i, hvb hvbVar2, boolean z) {
        super(context, hvbVar);
        this.i2 = dw3Var;
        this.f2 = i;
        this.g2 = hvbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        dw3 dw3Var = this.i2;
        un unVar = dw3Var.y;
        tl tlVar = dw3Var.w;
        if (dw3Var.x <= 0) {
            i = lvb.p7;
        } else {
            i = lvb.P5;
        }
        unVar.u(tlVar.a(lvb.v0(i, this.g2), false));
        int min = Math.min(pl.M(52.0f), getHeight());
        unVar.setBounds(getScrollX(), getHeight() - min, pl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        unVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new ofc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ag6.M0(2131744031, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new dub(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, ag6.M0(2131746011, null));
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
        dw3 dw3Var = this.i2;
        un unVar = dw3Var.y;
        if (unVar != null && this.f2 > 0) {
            unVar.a();
            dw3Var.c();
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
