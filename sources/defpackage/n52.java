package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n52 extends EditTextBoldCursor {
    public final byte N1 = 2;
    public final sl O1;
    public int P1;
    public final tn Q1;
    public final Object R1;

    public n52(j0d j0dVar, Activity activity) {
        super(activity);
        this.R1 = j0dVar;
        this.P1 = 960;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        tnVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.N1;
        Object obj = this.R1;
        sl slVar = this.O1;
        tn tnVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i = wtb.p7;
                } else {
                    i = wtb.P5;
                }
                tnVar.u(slVar.a(wtb.v0(i, ((p52) obj).c), false));
                int M = ol.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                tnVar.setBounds(M - ol.M(48.0f), height - Math.min(ol.M(44.0f), getHeight()), M, height);
                tnVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = wtb.p7;
                } else {
                    i2 = wtb.P5;
                }
                tnVar.u(slVar.a(wtb.v0(i2, ((tg6) obj).getResourceProvider()), false));
                tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                tnVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = wtb.p7;
                } else {
                    i3 = wtb.P5;
                }
                tnVar.u(slVar.a(wtb.v0(i3, (rtb) obj), false));
                tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                tnVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = wtb.p7;
                } else {
                    i4 = wtb.P5;
                }
                tnVar.u(slVar.a(wtb.v0(i4, ((j0d) obj).getResourceProvider()), false));
                int M2 = ol.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                tnVar.setBounds(M2 - ol.M(48.0f), height2 - Math.min(ol.M(44.0f), getHeight()), M2, height2);
                tnVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), 1073741824));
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
        tn tnVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    tnVar.a();
                    int i4 = this.P1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    tnVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 96 - charSequence.length();
                    tnVar.a();
                    if (this.P1 <= 12) {
                        str = String.valueOf(this.P1);
                    }
                    tnVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 32 - charSequence.length();
                    tnVar.a();
                    if (this.P1 <= 4) {
                        str = String.valueOf(this.P1);
                    }
                    tnVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    tnVar.a();
                    int i5 = this.P1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    tnVar.t(str, isAttachedToWindow(), true);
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

    public n52(Activity activity, rtb rtbVar) {
        super(activity);
        this.R1 = rtbVar;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }

    public n52(p52 p52Var, Context context) {
        super(context);
        this.R1 = p52Var;
        this.P1 = 960;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        tnVar.setCallback(this);
    }

    public n52(tg6 tg6Var, Activity activity) {
        super(activity);
        this.R1 = tg6Var;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }
}
