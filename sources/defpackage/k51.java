package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k51 extends EditTextBoldCursor {
    public final lm N1;
    public int O1;
    public final io P1;
    public final wqb Q1;

    public k51(Activity activity, wqb wqbVar) {
        super(activity);
        this.Q1 = wqbVar;
        this.N1 = new lm(this);
        io ioVar = new io(false, true, true);
        this.P1 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.O1 < 0) {
            i = brb.p7;
        } else {
            i = brb.P5;
        }
        int a = this.N1.a(brb.v0(i, this.Q1), false);
        io ioVar = this.P1;
        ioVar.u(a);
        ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        ioVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(36.0f), 1073741824));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        io ioVar = this.P1;
        if (ioVar != null) {
            this.O1 = 32 - charSequence.length();
            ioVar.a();
            if (this.O1 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.O1);
            }
            ioVar.t(valueOf, true, true);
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
