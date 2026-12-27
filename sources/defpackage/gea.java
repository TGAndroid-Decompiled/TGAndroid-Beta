package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gea extends EditTextBoldCursor {
    public final en Q1;
    public int R1;
    public final hp S1;
    public final krd T1;

    public gea(Context context, krd krdVar) {
        super(context);
        this.T1 = krdVar;
        this.Q1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.S1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.R1 < 0) {
            i = ord.j7;
        } else {
            i = ord.J5;
        }
        int a = this.Q1.a(ord.u0(i, this.T1), false);
        hp hpVar = this.S1;
        hpVar.u(a);
        hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(36.0f), 1073741824));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        hp hpVar = this.S1;
        if (hpVar != null) {
            this.R1 = 12 - charSequence.length();
            hpVar.a();
            if (this.R1 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.R1);
            }
            hpVar.t(valueOf, true, true);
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
