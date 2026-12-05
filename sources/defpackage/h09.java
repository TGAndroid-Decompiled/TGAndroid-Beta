package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class h09 extends bw3 {
    public final tl f2;
    public int g2;
    public final un h2;
    public final w09 i2;

    public h09(w09 w09Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.i2 = w09Var;
        this.f2 = new tl(this);
        un unVar = new un(false, true, true);
        this.h2 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = lvb.p7;
        } else {
            i = lvb.P5;
        }
        int a = this.f2.a(lvb.v0(i, this.i2.f), false);
        un unVar = this.h2;
        unVar.u(a);
        unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        unVar.draw(canvas);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        un unVar = this.h2;
        if (unVar != null) {
            this.g2 = 12 - charSequence.length();
            unVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            unVar.t(valueOf, true, true);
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
