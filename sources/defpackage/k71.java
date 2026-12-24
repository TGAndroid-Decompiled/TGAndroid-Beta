package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k71 extends EditTextBoldCursor {
    public final gn Q1;
    public int R1;
    public final jp S1;
    public final h8c T1;

    public k71(Activity activity, h8c h8cVar) {
        super(activity);
        this.T1 = h8cVar;
        this.Q1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.S1 = jpVar;
        jpVar.n(0.2f, 160L, m93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.R1 < 0) {
            i = l8c.j7;
        } else {
            i = l8c.J5;
        }
        int a = this.Q1.a(l8c.u0(i, this.T1), false);
        jp jpVar = this.S1;
        jpVar.u(a);
        jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        jpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), 1073741824));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        jp jpVar = this.S1;
        if (jpVar != null) {
            this.R1 = 32 - charSequence.length();
            jpVar.a();
            if (this.R1 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.R1);
            }
            jpVar.t(valueOf, true, true);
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
