package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u62 extends EditTextBoldCursor {
    public final byte Q1 = 2;
    public final gm R1;
    public int S1;
    public final jo T1;
    public final Object U1;

    public u62(ffd ffdVar, Activity activity) {
        super(activity);
        this.U1 = ffdVar;
        this.S1 = 960;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        joVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.Q1;
        Object obj = this.U1;
        gm gmVar = this.R1;
        jo joVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i = j6c.j7;
                } else {
                    i = j6c.J5;
                }
                joVar.u(gmVar.a(j6c.u0(i, ((w62) obj).c), false));
                int M = cm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                joVar.setBounds(M - cm.M(48.0f), height - Math.min(cm.M(44.0f), getHeight()), M, height);
                joVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i2 = j6c.j7;
                } else {
                    i2 = j6c.J5;
                }
                joVar.u(gmVar.a(j6c.u0(i2, ((uo6) obj).getResourceProvider()), false));
                joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                joVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i3 = j6c.j7;
                } else {
                    i3 = j6c.J5;
                }
                joVar.u(gmVar.a(j6c.u0(i3, (f6c) obj), false));
                joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                joVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i4 = j6c.j7;
                } else {
                    i4 = j6c.J5;
                }
                joVar.u(gmVar.a(j6c.u0(i4, ((ffd) obj).getResourceProvider()), false));
                int M2 = cm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                joVar.setBounds(M2 - cm.M(48.0f), height2 - Math.min(cm.M(44.0f), getHeight()), M2, height2);
                joVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(36.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        String str = "";
        jo joVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    joVar.a();
                    int i4 = this.S1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    joVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 96 - charSequence.length();
                    joVar.a();
                    if (this.S1 <= 12) {
                        str = String.valueOf(this.S1);
                    }
                    joVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 32 - charSequence.length();
                    joVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    joVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    joVar.a();
                    int i5 = this.S1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    joVar.t(str, isAttachedToWindow(), true);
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
            case 2:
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

    public u62(Activity activity, f6c f6cVar) {
        super(activity);
        this.U1 = f6cVar;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }

    public u62(w62 w62Var, Context context) {
        super(context);
        this.U1 = w62Var;
        this.S1 = 960;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        joVar.setCallback(this);
    }

    public u62(uo6 uo6Var, Activity activity) {
        super(activity);
        this.U1 = uo6Var;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }
}
