package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b61 extends EditTextBoldCursor {
    public final byte Q1;
    public final rm R1;
    public int S1;
    public final uo T1;
    public final wie U1;

    public b61(Activity activity, wie wieVar, byte b) {
        super(activity);
        this.Q1 = b;
        switch (b) {
            case 1:
                this.U1 = wieVar;
                super(activity);
                this.R1 = new rm(this);
                uo uoVar = new uo(false, true, true);
                this.T1 = uoVar;
                uoVar.n(0.2f, 160L, h63.h);
                uoVar.w(nm.M(15.33f));
                uoVar.setCallback(this);
                uoVar.b = 5;
                return;
            default:
                this.U1 = wieVar;
                this.R1 = new rm(this);
                uo uoVar2 = new uo(false, true, true);
                this.T1 = uoVar2;
                uoVar2.n(0.2f, 160L, h63.h);
                uoVar2.w(nm.M(15.33f));
                uoVar2.setCallback(this);
                uoVar2.b = 5;
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        byte b = this.Q1;
        wie wieVar = this.U1;
        rm rmVar = this.R1;
        uo uoVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i = aje.j7;
                } else {
                    i = aje.J5;
                }
                uoVar.u(rmVar.a(aje.u0(i, wieVar), false));
                uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                uoVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i2 = aje.j7;
                } else {
                    i2 = aje.J5;
                }
                uoVar.u(rmVar.a(aje.u0(i2, wieVar), false));
                uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                uoVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), 1073741824));
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        String str = "";
        uo uoVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 32 - charSequence.length();
                    uoVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    uoVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 32 - charSequence.length();
                    uoVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    uoVar.t(str, true, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.Q1) {
            case 0:
                if (drawable != this.T1 && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                if (drawable != this.T1 && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
        }
    }
}
