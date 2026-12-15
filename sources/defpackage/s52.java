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
    public final fm O1;
    public int P1;
    public final io Q1;
    public final Object R1;

    public s52(t4d t4dVar, Activity activity) {
        super(activity);
        this.R1 = t4dVar;
        this.P1 = 960;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.N1;
        Object obj = this.R1;
        fm fmVar = this.O1;
        io ioVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i = cyb.j7;
                } else {
                    i = cyb.J5;
                }
                ioVar.u(fmVar.a(cyb.u0(i, ((u52) obj).c), false));
                int M = bm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                ioVar.setBounds(M - bm.M(48.0f), height - Math.min(bm.M(44.0f), getHeight()), M, height);
                ioVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = cyb.j7;
                } else {
                    i2 = cyb.J5;
                }
                ioVar.u(fmVar.a(cyb.u0(i2, ((mj6) obj).getResourceProvider()), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = cyb.j7;
                } else {
                    i3 = cyb.J5;
                }
                ioVar.u(fmVar.a(cyb.u0(i3, (yxb) obj), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = cyb.j7;
                } else {
                    i4 = cyb.J5;
                }
                ioVar.u(fmVar.a(cyb.u0(i4, ((t4d) obj).getResourceProvider()), false));
                int M2 = bm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                ioVar.setBounds(M2 - bm.M(48.0f), height2 - Math.min(bm.M(44.0f), getHeight()), M2, height2);
                ioVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824));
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
        io ioVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    ioVar.a();
                    int i4 = this.P1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    ioVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 96 - charSequence.length();
                    ioVar.a();
                    if (this.P1 <= 12) {
                        str = String.valueOf(this.P1);
                    }
                    ioVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 32 - charSequence.length();
                    ioVar.a();
                    if (this.P1 <= 4) {
                        str = String.valueOf(this.P1);
                    }
                    ioVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    ioVar.a();
                    int i5 = this.P1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    ioVar.t(str, isAttachedToWindow(), true);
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

    public s52(Activity activity, yxb yxbVar) {
        super(activity);
        this.R1 = yxbVar;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    public s52(u52 u52Var, Context context) {
        super(context);
        this.R1 = u52Var;
        this.P1 = 960;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    public s52(mj6 mj6Var, Activity activity) {
        super(activity);
        this.R1 = mj6Var;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }
}
