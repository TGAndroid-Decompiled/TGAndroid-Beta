package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class ey8 extends fv3 {
    public final kl f2;
    public int g2;
    public final gn h2;
    public final ty8 i2;

    public ey8(ty8 ty8Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.i2 = ty8Var;
        this.f2 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.h2 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = zsb.p7;
        } else {
            i = zsb.P5;
        }
        int a = this.f2.a(zsb.v0(i, this.i2.f), false);
        gn gnVar = this.h2;
        gnVar.u(a);
        gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        gnVar.draw(canvas);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        gn gnVar = this.h2;
        if (gnVar != null) {
            this.g2 = 12 - charSequence.length();
            gnVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            gnVar.t(valueOf, true, true);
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
