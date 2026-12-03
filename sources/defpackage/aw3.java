package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class aw3 extends zv3 {
    public final int f2;
    public final rtb g2;
    public final boolean h2;
    public final bw3 i2;

    public aw3(bw3 bw3Var, Context context, rtb rtbVar, int i, rtb rtbVar2, boolean z) {
        super(context, rtbVar);
        this.i2 = bw3Var;
        this.f2 = i;
        this.g2 = rtbVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        bw3 bw3Var = this.i2;
        tn tnVar = bw3Var.y;
        sl slVar = bw3Var.w;
        if (bw3Var.x <= 0) {
            i = wtb.p7;
        } else {
            i = wtb.P5;
        }
        tnVar.u(slVar.a(wtb.v0(i, this.g2), false));
        int min = Math.min(ol.M(52.0f), getHeight());
        tnVar.setBounds(getScrollX(), getHeight() - min, ol.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        tnVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new ydc(ol.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(of6.M0(2131744076, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new psb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, of6.M0(2131746051, null));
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
        bw3 bw3Var = this.i2;
        tn tnVar = bw3Var.y;
        if (tnVar != null && this.f2 > 0) {
            tnVar.a();
            bw3Var.c();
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
