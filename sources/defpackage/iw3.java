package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class iw3 extends hw3 {
    public final int f2;
    public final ewb g2;
    public final boolean h2;
    public final jw3 i2;

    public iw3(jw3 jw3Var, Context context, ewb ewbVar, int i, ewb ewbVar2, boolean z) {
        super(context, ewbVar);
        this.i2 = jw3Var;
        this.f2 = i;
        this.g2 = ewbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        jw3 jw3Var = this.i2;
        ho hoVar = jw3Var.y;
        em emVar = jw3Var.w;
        if (jw3Var.x <= 0) {
            i = jwb.p7;
        } else {
            i = jwb.P5;
        }
        hoVar.u(emVar.a(jwb.w0(i, this.g2), false));
        int min = Math.min(am.M(52.0f), getHeight());
        hoVar.setBounds(getScrollX(), getHeight() - min, am.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hoVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131748817, null));
        spannableStringBuilder2.setSpan(new dgc(am.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(jh6.M0(2131744009, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new cvb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, jh6.M0(2131745995, null));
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
        jw3 jw3Var = this.i2;
        ho hoVar = jw3Var.y;
        if (hoVar != null && this.f2 > 0) {
            hoVar.a();
            jw3Var.c();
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
