package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class mz3 extends lz3 {
    public final int i2;
    public final f6c j2;
    public final boolean k2;
    public final nz3 l2;

    public mz3(nz3 nz3Var, Context context, f6c f6cVar, int i, f6c f6cVar2, boolean z) {
        super(context, f6cVar);
        this.l2 = nz3Var;
        this.i2 = i;
        this.j2 = f6cVar2;
        this.k2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        nz3 nz3Var = this.l2;
        jo joVar = nz3Var.y;
        gm gmVar = nz3Var.w;
        if (nz3Var.x <= 0) {
            i = j6c.j7;
        } else {
            i = j6c.J5;
        }
        joVar.u(gmVar.a(j6c.u0(i, this.j2), false));
        int min = Math.min(cm.M(52.0f), getHeight());
        joVar.setBounds(getScrollX(), getHeight() - min, cm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        joVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.k2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131748772, null));
        spannableStringBuilder2.setSpan(new wqc(cm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(on6.M0(2131743957, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new b5c(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, on6.M0(2131745943, null));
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
        nz3 nz3Var = this.l2;
        jo joVar = nz3Var.y;
        if (joVar != null && this.i2 > 0) {
            joVar.a();
            nz3Var.c();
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
