package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ty9 extends EditTextBoldCursor {
    public final kl N1;
    public int O1;
    public final gn P1;
    public final kqb Q1;

    public ty9(Context context, kqb kqbVar) {
        super(context);
        this.Q1 = kqbVar;
        this.N1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.P1 = gnVar;
        gnVar.n(0.2f, 160L, t43.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.O1 < 0) {
            i = pqb.p7;
        } else {
            i = pqb.P5;
        }
        int a = this.N1.a(pqb.v0(i, this.Q1), false);
        gn gnVar = this.P1;
        gnVar.u(a);
        gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        gnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        gn gnVar = this.P1;
        if (gnVar != null) {
            this.O1 = 12 - charSequence.length();
            gnVar.a();
            if (this.O1 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.O1);
            }
            gnVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.P1 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
