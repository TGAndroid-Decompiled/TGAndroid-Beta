package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i51 extends EditTextBoldCursor {
    public final sl N1;
    public int O1;
    public final tn P1;
    public final rtb Q1;

    public i51(Activity activity, rtb rtbVar) {
        super(activity);
        this.Q1 = rtbVar;
        this.N1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.P1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.O1 < 0) {
            i = wtb.p7;
        } else {
            i = wtb.P5;
        }
        int a = this.N1.a(wtb.v0(i, this.Q1), false);
        tn tnVar = this.P1;
        tnVar.u(a);
        tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        tnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), 1073741824));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        tn tnVar = this.P1;
        if (tnVar != null) {
            this.O1 = 32 - charSequence.length();
            tnVar.a();
            if (this.O1 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.O1);
            }
            tnVar.t(valueOf, true, true);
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
