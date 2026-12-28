package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class ox3 extends nx3 {
    public final int i2;
    public final wie j2;
    public final boolean k2;
    public final px3 l2;

    public ox3(px3 px3Var, Context context, wie wieVar, int i, wie wieVar2, boolean z) {
        super(context, wieVar);
        this.l2 = px3Var;
        this.i2 = i;
        this.j2 = wieVar2;
        this.k2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        px3 px3Var = this.l2;
        uo uoVar = px3Var.y;
        rm rmVar = px3Var.w;
        if (px3Var.x <= 0) {
            i = aje.j7;
        } else {
            i = aje.J5;
        }
        uoVar.u(rmVar.a(aje.u0(i, this.j2), false));
        int min = Math.min(nm.M(52.0f), getHeight());
        uoVar.setBounds(getScrollX(), getHeight() - min, nm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        uoVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.k2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new a3f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131743886, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new the(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, ki6.M0(2131745901, null));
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
        px3 px3Var = this.l2;
        uo uoVar = px3Var.y;
        if (uoVar != null && this.i2 > 0) {
            uoVar.a();
            px3Var.c();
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
