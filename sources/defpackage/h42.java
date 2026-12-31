package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h42 extends EditTextBoldCursor {
    public final byte Q1 = 2;
    public final tm R1;
    public int S1;
    public final wo T1;
    public final ss7 U1;

    public h42(e3g e3gVar, Activity activity) {
        super(activity);
        this.U1 = e3gVar;
        this.S1 = 960;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        woVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        byte b = this.Q1;
        ss7 ss7Var = this.U1;
        tm tmVar = this.R1;
        wo woVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i = ave.j7;
                } else {
                    i = ave.J5;
                }
                woVar.u(tmVar.a(ave.u0(i, ((j42) ss7Var).c), false));
                int M = pm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                woVar.setBounds(M - pm.M(48.0f), height - Math.min(pm.M(44.0f), getHeight()), M, height);
                woVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i2 = ave.j7;
                } else {
                    i2 = ave.J5;
                }
                woVar.u(tmVar.a(ave.u0(i2, ((ug6) ss7Var).getResourceProvider()), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i3 = ave.j7;
                } else {
                    i3 = ave.J5;
                }
                woVar.u(tmVar.a(ave.u0(i3, ((e3g) ss7Var).getResourceProvider()), false));
                int M2 = pm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                woVar.setBounds(M2 - pm.M(48.0f), height2 - Math.min(pm.M(44.0f), getHeight()), M2, height2);
                woVar.draw(canvas);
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
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    woVar.a();
                    int i4 = this.S1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    woVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 96 - charSequence.length();
                    woVar.a();
                    if (this.S1 <= 12) {
                        str = String.valueOf(this.S1);
                    }
                    woVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    woVar.a();
                    int i5 = this.S1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    woVar.t(str, isAttachedToWindow(), true);
                    invalidate();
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

    public h42(j42 j42Var, Context context) {
        super(context);
        this.U1 = j42Var;
        this.S1 = 960;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        woVar.setCallback(this);
    }

    public h42(ug6 ug6Var, Activity activity) {
        super(activity);
        this.U1 = ug6Var;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.setCallback(this);
        woVar.b = 5;
    }
}
