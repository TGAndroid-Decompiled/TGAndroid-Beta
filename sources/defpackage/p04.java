package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class p04 extends o04 {
    public final int i2;
    public final krd j2;
    public final boolean k2;
    public final q04 l2;

    public p04(q04 q04Var, Context context, krd krdVar, int i, krd krdVar2, boolean z) {
        super(context, krdVar);
        this.l2 = q04Var;
        this.i2 = i;
        this.j2 = krdVar2;
        this.k2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        q04 q04Var = this.l2;
        hp hpVar = q04Var.y;
        en enVar = q04Var.w;
        if (q04Var.x <= 0) {
            i = ord.j7;
        } else {
            i = ord.J5;
        }
        hpVar.u(enVar.a(ord.u0(i, this.j2), false));
        int min = Math.min(an.M(52.0f), getHeight());
        hpVar.setBounds(getScrollX(), getHeight() - min, an.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hpVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.k2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new ice(an.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qo6.M0(2131743886, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new hqd(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, qo6.M0(2131745901, null));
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
        q04 q04Var = this.l2;
        hp hpVar = q04Var.y;
        if (hpVar != null && this.i2 > 0) {
            hpVar.a();
            q04Var.c();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.l2.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
