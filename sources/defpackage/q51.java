package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q51 extends EditTextBoldCursor {
    public final byte Q1;
    public final tm R1;
    public int S1;
    public final wo T1;
    public final wue U1;

    public q51(Activity activity, wue wueVar, byte b) {
        super(activity);
        this.Q1 = b;
        switch (b) {
            case 1:
                this.U1 = wueVar;
                super(activity);
                this.R1 = new tm(this);
                wo woVar = new wo(false, true, true);
                this.T1 = woVar;
                woVar.n(0.2f, 160L, t43.h);
                woVar.w(pm.M(15.33f));
                woVar.setCallback(this);
                woVar.b = 5;
                return;
            default:
                this.U1 = wueVar;
                this.R1 = new tm(this);
                wo woVar2 = new wo(false, true, true);
                this.T1 = woVar2;
                woVar2.n(0.2f, 160L, t43.h);
                woVar2.w(pm.M(15.33f));
                woVar2.setCallback(this);
                woVar2.b = 5;
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        byte b = this.Q1;
        wue wueVar = this.U1;
        tm tmVar = this.R1;
        wo woVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i = ave.j7;
                } else {
                    i = ave.J5;
                }
                woVar.u(tmVar.a(ave.u0(i, wueVar), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i2 = ave.j7;
                } else {
                    i2 = ave.J5;
                }
                woVar.u(tmVar.a(ave.u0(i2, wueVar), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i3 = ave.j7;
                } else {
                    i3 = ave.J5;
                }
                woVar.u(tmVar.a(ave.u0(i3, wueVar), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), 1073741824));
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        String str = "";
        wo woVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 32 - charSequence.length();
                    woVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    woVar.t(str, true, true);
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 32 - charSequence.length();
                    woVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    woVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 12 - charSequence.length();
                    woVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    woVar.t(str, true, true);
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
            case 1:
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

    public q51(Context context, wue wueVar) {
        super(context);
        this.Q1 = (byte) 2;
        this.U1 = wueVar;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.setCallback(this);
        woVar.b = 5;
    }
}
