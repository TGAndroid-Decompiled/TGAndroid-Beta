package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k72 extends EditTextBoldCursor {
    public final byte Q1 = 2;
    public final en R1;
    public int S1;
    public final hp T1;
    public final Object U1;

    public k72(c1f c1fVar, Activity activity) {
        super(activity);
        this.U1 = c1fVar;
        this.S1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        hpVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.Q1;
        Object obj = this.U1;
        en enVar = this.R1;
        hp hpVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i = ord.j7;
                } else {
                    i = ord.J5;
                }
                hpVar.u(enVar.a(ord.u0(i, ((m72) obj).c), false));
                int M = an.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                hpVar.setBounds(M - an.M(48.0f), height - Math.min(an.M(44.0f), getHeight()), M, height);
                hpVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i2 = ord.j7;
                } else {
                    i2 = ord.J5;
                }
                hpVar.u(enVar.a(ord.u0(i2, ((wp6) obj).getResourceProvider()), false));
                hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hpVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i3 = ord.j7;
                } else {
                    i3 = ord.J5;
                }
                hpVar.u(enVar.a(ord.u0(i3, (krd) obj), false));
                hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hpVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i4 = ord.j7;
                } else {
                    i4 = ord.J5;
                }
                hpVar.u(enVar.a(ord.u0(i4, ((c1f) obj).getResourceProvider()), false));
                int M2 = an.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                hpVar.setBounds(M2 - an.M(48.0f), height2 - Math.min(an.M(44.0f), getHeight()), M2, height2);
                hpVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(36.0f), 1073741824));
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
        hp hpVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hpVar.a();
                    int i4 = this.S1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    hpVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 96 - charSequence.length();
                    hpVar.a();
                    if (this.S1 <= 12) {
                        str = String.valueOf(this.S1);
                    }
                    hpVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 32 - charSequence.length();
                    hpVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    hpVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hpVar.a();
                    int i5 = this.S1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    hpVar.t(str, isAttachedToWindow(), true);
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

    public k72(Activity activity, krd krdVar) {
        super(activity);
        this.U1 = krdVar;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }

    public k72(m72 m72Var, Context context) {
        super(context);
        this.U1 = m72Var;
        this.S1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        hpVar.setCallback(this);
    }

    public k72(wp6 wp6Var, Activity activity) {
        super(activity);
        this.U1 = wp6Var;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }
}
