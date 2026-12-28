package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k52 extends EditTextBoldCursor {
    public final byte Q1 = 0;
    public final rm R1;
    public int S1;
    public final uo T1;
    public final uv7 U1;

    public k52(nrf nrfVar, Activity activity) {
        super(activity);
        this.U1 = nrfVar;
        this.S1 = 960;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.T1 = uoVar;
        uoVar.n(0.2f, 160L, h63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        uoVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        byte b = this.Q1;
        uv7 uv7Var = this.U1;
        rm rmVar = this.R1;
        uo uoVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i = aje.j7;
                } else {
                    i = aje.J5;
                }
                uoVar.u(rmVar.a(aje.u0(i, ((m52) uv7Var).c), false));
                int M = nm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                uoVar.setBounds(M - nm.M(48.0f), height - Math.min(nm.M(44.0f), getHeight()), M, height);
                uoVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i2 = aje.j7;
                } else {
                    i2 = aje.J5;
                }
                uoVar.u(rmVar.a(aje.u0(i2, ((pj6) uv7Var).getResourceProvider()), false));
                uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                uoVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i3 = aje.j7;
                } else {
                    i3 = aje.J5;
                }
                uoVar.u(rmVar.a(aje.u0(i3, ((nrf) uv7Var).getResourceProvider()), false));
                int M2 = nm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                uoVar.setBounds(M2 - nm.M(48.0f), height2 - Math.min(nm.M(44.0f), getHeight()), M2, height2);
                uoVar.draw(canvas);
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
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    uoVar.a();
                    int i4 = this.S1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    uoVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 96 - charSequence.length();
                    uoVar.a();
                    if (this.S1 <= 12) {
                        str = String.valueOf(this.S1);
                    }
                    uoVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    uoVar.a();
                    int i5 = this.S1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    uoVar.t(str, isAttachedToWindow(), true);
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

    public k52(m52 m52Var, Context context) {
        super(context);
        this.U1 = m52Var;
        this.S1 = 960;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.T1 = uoVar;
        uoVar.n(0.2f, 160L, h63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        uoVar.setCallback(this);
    }

    public k52(pj6 pj6Var, Activity activity) {
        super(activity);
        this.U1 = pj6Var;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.T1 = uoVar;
        uoVar.n(0.2f, 160L, h63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.setCallback(this);
        uoVar.b = 5;
    }
}
