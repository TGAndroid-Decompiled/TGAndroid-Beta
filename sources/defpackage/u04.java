package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class u04 extends t04 {
    public final int i2;
    public final h8c j2;
    public final boolean k2;
    public final v04 l2;

    public u04(v04 v04Var, Context context, h8c h8cVar, int i, h8c h8cVar2, boolean z) {
        super(context, h8cVar);
        this.l2 = v04Var;
        this.i2 = i;
        this.j2 = h8cVar2;
        this.k2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        v04 v04Var = this.l2;
        jp jpVar = v04Var.y;
        gn gnVar = v04Var.w;
        if (v04Var.x <= 0) {
            i = l8c.j7;
        } else {
            i = l8c.J5;
        }
        jpVar.u(gnVar.a(l8c.u0(i, this.j2), false));
        int min = Math.min(cn.M(52.0f), getHeight());
        jpVar.setBounds(getScrollX(), getHeight() - min, cn.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        jpVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.k2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131748726, null));
        spannableStringBuilder2.setSpan(new etc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xo6.M0(2131743883, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new d7c(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, xo6.M0(2131745898, null));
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
        v04 v04Var = this.l2;
        jp jpVar = v04Var.y;
        if (jpVar != null && this.i2 > 0) {
            jpVar.a();
            v04Var.c();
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
