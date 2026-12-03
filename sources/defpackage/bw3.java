package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class bw3 extends aw3 {
    public final int f2;
    public final stb g2;
    public final boolean h2;
    public final cw3 i2;

    public bw3(cw3 cw3Var, Context context, stb stbVar, int i, stb stbVar2, boolean z) {
        super(context, stbVar);
        this.i2 = cw3Var;
        this.f2 = i;
        this.g2 = stbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        cw3 cw3Var = this.i2;
        un unVar = cw3Var.y;
        tl tlVar = cw3Var.w;
        if (cw3Var.x <= 0) {
            i = wtb.p7;
        } else {
            i = wtb.P5;
        }
        unVar.u(tlVar.a(wtb.v0(i, this.g2), false));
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zdc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qf6.M0(2131744073, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new qsb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, qf6.M0(2131746051, null));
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
        cw3 cw3Var = this.i2;
        un unVar = cw3Var.y;
        if (unVar != null && this.f2 > 0) {
            unVar.a();
            cw3Var.c();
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
