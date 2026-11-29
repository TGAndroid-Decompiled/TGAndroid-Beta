package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class ew8 extends gv3 {
    public final lm f2;
    public int g2;
    public final io h2;
    public final uw8 i2;

    public ew8(uw8 uw8Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.i2 = uw8Var;
        this.f2 = new lm(this);
        io ioVar = new io(false, true, true);
        this.h2 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = brb.p7;
        } else {
            i = brb.P5;
        }
        int a = this.f2.a(brb.v0(i, this.i2.f), false);
        io ioVar = this.h2;
        ioVar.u(a);
        ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        ioVar.draw(canvas);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        io ioVar = this.h2;
        if (ioVar != null) {
            this.g2 = 12 - charSequence.length();
            ioVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            ioVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.h2 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
