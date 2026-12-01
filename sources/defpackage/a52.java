package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a52 extends EditTextBoldCursor {
    public final byte N1 = 2;
    public final kl O1;
    public int P1;
    public final gn Q1;
    public final Object R1;

    public a52(pzc pzcVar, Activity activity) {
        super(activity);
        this.R1 = pzcVar;
        this.P1 = 960;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        gnVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.N1;
        Object obj = this.R1;
        kl klVar = this.O1;
        gn gnVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i = etb.p7;
                } else {
                    i = etb.P5;
                }
                gnVar.u(klVar.a(etb.v0(i, ((c52) obj).c), false));
                int M = gl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                gnVar.setBounds(M - gl.M(48.0f), height - Math.min(gl.M(44.0f), getHeight()), M, height);
                gnVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = etb.p7;
                } else {
                    i2 = etb.P5;
                }
                gnVar.u(klVar.a(etb.v0(i2, ((zf6) obj).getResourceProvider()), false));
                gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                gnVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = etb.p7;
                } else {
                    i3 = etb.P5;
                }
                gnVar.u(klVar.a(etb.v0(i3, (atb) obj), false));
                gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                gnVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = etb.p7;
                } else {
                    i4 = etb.P5;
                }
                gnVar.u(klVar.a(etb.v0(i4, ((pzc) obj).getResourceProvider()), false));
                int M2 = gl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                gnVar.setBounds(M2 - gl.M(48.0f), height2 - Math.min(gl.M(44.0f), getHeight()), M2, height2);
                gnVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824));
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
        gn gnVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    gnVar.a();
                    int i4 = this.P1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    gnVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 96 - charSequence.length();
                    gnVar.a();
                    if (this.P1 <= 12) {
                        str = String.valueOf(this.P1);
                    }
                    gnVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 32 - charSequence.length();
                    gnVar.a();
                    if (this.P1 <= 4) {
                        str = String.valueOf(this.P1);
                    }
                    gnVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    gnVar.a();
                    int i5 = this.P1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    gnVar.t(str, isAttachedToWindow(), true);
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

    public a52(Activity activity, atb atbVar) {
        super(activity);
        this.R1 = atbVar;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }

    public a52(c52 c52Var, Context context) {
        super(context);
        this.R1 = c52Var;
        this.P1 = 960;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        gnVar.setCallback(this);
    }

    public a52(zf6 zf6Var, Activity activity) {
        super(activity);
        this.R1 = zf6Var;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }
}
