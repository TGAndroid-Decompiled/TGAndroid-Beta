package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m4a extends EditTextBoldCursor {
    public final rm Q1;
    public int R1;
    public final uo S1;
    public final wie T1;

    public m4a(Context context, wie wieVar) {
        super(context);
        this.T1 = wieVar;
        this.Q1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.S1 = uoVar;
        uoVar.n(0.2f, 160L, h63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.setCallback(this);
        uoVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.R1 < 0) {
            i = aje.j7;
        } else {
            i = aje.J5;
        }
        int a = this.Q1.a(aje.u0(i, this.T1), false);
        uo uoVar = this.S1;
        uoVar.u(a);
        uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        uoVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), 1073741824));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        uo uoVar = this.S1;
        if (uoVar != null) {
            this.R1 = 12 - charSequence.length();
            uoVar.a();
            if (this.R1 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.R1);
            }
            uoVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.S1 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
