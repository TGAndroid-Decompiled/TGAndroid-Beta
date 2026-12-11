package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class s52 extends EditTextBoldCursor {
    public final byte N1 = 2;
    public final em O1;
    public int P1;
    public final ho Q1;
    public final Object R1;

    public s52(p2d p2dVar, Activity activity) {
        super(activity);
        this.R1 = p2dVar;
        this.P1 = 960;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        hoVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.N1;
        Object obj = this.R1;
        em emVar = this.O1;
        ho hoVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i = jwb.p7;
                } else {
                    i = jwb.P5;
                }
                hoVar.u(emVar.a(jwb.w0(i, ((u52) obj).c), false));
                int M = am.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                hoVar.setBounds(M - am.M(48.0f), height - Math.min(am.M(44.0f), getHeight()), M, height);
                hoVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = jwb.p7;
                } else {
                    i2 = jwb.P5;
                }
                hoVar.u(emVar.a(jwb.w0(i2, ((oi6) obj).getResourceProvider()), false));
                hoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hoVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = jwb.p7;
                } else {
                    i3 = jwb.P5;
                }
                hoVar.u(emVar.a(jwb.w0(i3, (ewb) obj), false));
                hoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hoVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = jwb.p7;
                } else {
                    i4 = jwb.P5;
                }
                hoVar.u(emVar.a(jwb.w0(i4, ((p2d) obj).getResourceProvider()), false));
                int M2 = am.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                hoVar.setBounds(M2 - am.M(48.0f), height2 - Math.min(am.M(44.0f), getHeight()), M2, height2);
                hoVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(36.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.N1;
        String str = "";
        ho hoVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hoVar.a();
                    int i4 = this.P1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    hoVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 96 - charSequence.length();
                    hoVar.a();
                    if (this.P1 <= 12) {
                        str = String.valueOf(this.P1);
                    }
                    hoVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 32 - charSequence.length();
                    hoVar.a();
                    if (this.P1 <= 4) {
                        str = String.valueOf(this.P1);
                    }
                    hoVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hoVar.a();
                    int i5 = this.P1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    hoVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.N1) {
            case 0:
                if (drawable != this.Q1 && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            case 1:
                if (drawable != this.Q1 && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            case 2:
                if (drawable != this.Q1 && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                if (drawable != this.Q1 && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
        }
    }

    public s52(Activity activity, ewb ewbVar) {
        super(activity);
        this.R1 = ewbVar;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }

    public s52(u52 u52Var, Context context) {
        super(context);
        this.R1 = u52Var;
        this.P1 = 960;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        hoVar.setCallback(this);
    }

    public s52(oi6 oi6Var, Activity activity) {
        super(activity);
        this.R1 = oi6Var;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }
}
