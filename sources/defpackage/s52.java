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
    public final yl O1;
    public int P1;
    public final zn Q1;
    public final Object R1;

    public s52(e2d e2dVar, Activity activity) {
        super(activity);
        this.R1 = e2dVar;
        this.P1 = 960;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        znVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.N1;
        Object obj = this.R1;
        yl ylVar = this.O1;
        zn znVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i = svb.p7;
                } else {
                    i = svb.P5;
                }
                znVar.u(ylVar.a(svb.w0(i, ((u52) obj).c), false));
                int M = ul.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                znVar.setBounds(M - ul.M(48.0f), height - Math.min(ul.M(44.0f), getHeight()), M, height);
                znVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = svb.p7;
                } else {
                    i2 = svb.P5;
                }
                znVar.u(ylVar.a(svb.w0(i2, ((kh6) obj).getResourceProvider()), false));
                znVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                znVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = svb.p7;
                } else {
                    i3 = svb.P5;
                }
                znVar.u(ylVar.a(svb.w0(i3, (nvb) obj), false));
                znVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                znVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = svb.p7;
                } else {
                    i4 = svb.P5;
                }
                znVar.u(ylVar.a(svb.w0(i4, ((e2d) obj).getResourceProvider()), false));
                int M2 = ul.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                znVar.setBounds(M2 - ul.M(48.0f), height2 - Math.min(ul.M(44.0f), getHeight()), M2, height2);
                znVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), 1073741824));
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
        zn znVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    znVar.a();
                    int i4 = this.P1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    znVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 96 - charSequence.length();
                    znVar.a();
                    if (this.P1 <= 12) {
                        str = String.valueOf(this.P1);
                    }
                    znVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 32 - charSequence.length();
                    znVar.a();
                    if (this.P1 <= 4) {
                        str = String.valueOf(this.P1);
                    }
                    znVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    znVar.a();
                    int i5 = this.P1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    znVar.t(str, isAttachedToWindow(), true);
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

    public s52(Activity activity, nvb nvbVar) {
        super(activity);
        this.R1 = nvbVar;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.setCallback(this);
        znVar.b = 5;
    }

    public s52(u52 u52Var, Context context) {
        super(context);
        this.R1 = u52Var;
        this.P1 = 960;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        znVar.setCallback(this);
    }

    public s52(kh6 kh6Var, Activity activity) {
        super(activity);
        this.R1 = kh6Var;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.setCallback(this);
        znVar.b = 5;
    }
}
