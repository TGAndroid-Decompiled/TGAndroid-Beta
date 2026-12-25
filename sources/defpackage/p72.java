package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p72 extends EditTextBoldCursor {
    public final byte Q1 = 2;
    public final gn R1;
    public int S1;
    public final jp T1;
    public final Object U1;

    public p72(kgd kgdVar, Activity activity) {
        super(activity);
        this.U1 = kgdVar;
        this.S1 = 960;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        jpVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.Q1;
        Object obj = this.U1;
        gn gnVar = this.R1;
        jp jpVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i = d7c.j7;
                } else {
                    i = d7c.J5;
                }
                jpVar.u(gnVar.a(d7c.u0(i, ((r72) obj).c), false));
                int M = cn.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                jpVar.setBounds(M - cn.M(48.0f), height - Math.min(cn.M(44.0f), getHeight()), M, height);
                jpVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i2 = d7c.j7;
                } else {
                    i2 = d7c.J5;
                }
                jpVar.u(gnVar.a(d7c.u0(i2, ((aq6) obj).getResourceProvider()), false));
                jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                jpVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.S1 < 0) {
                    i3 = d7c.j7;
                } else {
                    i3 = d7c.J5;
                }
                jpVar.u(gnVar.a(d7c.u0(i3, (z6c) obj), false));
                jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                jpVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.S1 <= 0) {
                    i4 = d7c.j7;
                } else {
                    i4 = d7c.J5;
                }
                jpVar.u(gnVar.a(d7c.u0(i4, ((kgd) obj).getResourceProvider()), false));
                int M2 = cn.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                jpVar.setBounds(M2 - cn.M(48.0f), height2 - Math.min(cn.M(44.0f), getHeight()), M2, height2);
                jpVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), 1073741824));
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
        jp jpVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    jpVar.a();
                    int i4 = this.S1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    jpVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 96 - charSequence.length();
                    jpVar.a();
                    if (this.S1 <= 12) {
                        str = String.valueOf(this.S1);
                    }
                    jpVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 32 - charSequence.length();
                    jpVar.a();
                    if (this.S1 <= 4) {
                        str = String.valueOf(this.S1);
                    }
                    jpVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    jpVar.a();
                    int i5 = this.S1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    jpVar.t(str, isAttachedToWindow(), true);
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

    public p72(Activity activity, z6c z6cVar) {
        super(activity);
        this.U1 = z6cVar;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }

    public p72(r72 r72Var, Context context) {
        super(context);
        this.U1 = r72Var;
        this.S1 = 960;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        jpVar.setCallback(this);
    }

    public p72(aq6 aq6Var, Activity activity) {
        super(activity);
        this.U1 = aq6Var;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }
}
