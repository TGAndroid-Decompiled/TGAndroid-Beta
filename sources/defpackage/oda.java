package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class oda extends EditTextBoldCursor {
    public final gn Q1;
    public int R1;
    public final jp S1;
    public final z6c T1;

    public oda(Context context, z6c z6cVar) {
        super(context);
        this.T1 = z6cVar;
        this.Q1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.S1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.R1 < 0) {
            i = d7c.j7;
        } else {
            i = d7c.J5;
        }
        int a = this.Q1.a(d7c.u0(i, this.T1), false);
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
            this.R1 = 12 - charSequence.length();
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
