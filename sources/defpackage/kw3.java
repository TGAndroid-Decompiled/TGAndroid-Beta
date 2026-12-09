package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class kw3 extends jw3 {
    public final int f2;
    public final iwb g2;
    public final boolean h2;
    public final lw3 i2;

    public kw3(lw3 lw3Var, Context context, iwb iwbVar, int i, iwb iwbVar2, boolean z) {
        super(context, iwbVar);
        this.i2 = lw3Var;
        this.f2 = i;
        this.g2 = iwbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        lw3 lw3Var = this.i2;
        ho hoVar = lw3Var.y;
        fm fmVar = lw3Var.w;
        if (lw3Var.x <= 0) {
            i = nwb.p7;
        } else {
            i = nwb.P5;
        }
        hoVar.u(fmVar.a(nwb.w0(i, this.g2), false));
        int min = Math.min(bm.M(52.0f), getHeight());
        hoVar.setBounds(getScrollX(), getHeight() - min, bm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hoVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131748825, null));
        spannableStringBuilder2.setSpan(new pgc(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(kh6.M0(2131744023, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new gvb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, kh6.M0(2131746003, null));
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
        lw3 lw3Var = this.i2;
        ho hoVar = lw3Var.y;
        if (hoVar != null && this.f2 > 0) {
            hoVar.a();
            lw3Var.c();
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
