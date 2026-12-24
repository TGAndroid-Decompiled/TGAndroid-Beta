package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m52 extends EditTextBoldCursor {
    public final byte N1 = 2;
    public final fm O1;
    public int P1;
    public final io Q1;
    public final Object R1;

    public m52(e8d e8dVar, Activity activity) {
        super(activity);
        this.R1 = e8dVar;
        this.P1 = 960;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, a73.h);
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
                    i = p0c.j7;
                } else {
                    i = p0c.J5;
                }
                ioVar.u(fmVar.a(p0c.u0(i, ((o52) obj).c), false));
                int M = bm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                ioVar.setBounds(M - bm.M(48.0f), height - Math.min(bm.M(44.0f), getHeight()), M, height);
                ioVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = p0c.j7;
                } else {
                    i2 = p0c.J5;
                }
                ioVar.u(fmVar.a(p0c.u0(i2, ((bk6) obj).getResourceProvider()), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = p0c.j7;
                } else {
                    i3 = p0c.J5;
                }
                ioVar.u(fmVar.a(p0c.u0(i3, (k0c) obj), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = p0c.j7;
                } else {
                    i4 = p0c.J5;
                }
                ioVar.u(fmVar.a(p0c.u0(i4, ((e8d) obj).getResourceProvider()), false));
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

    public m52(Activity activity, k0c k0cVar) {
        super(activity);
        this.R1 = k0cVar;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, a73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    public m52(o52 o52Var, Context context) {
        super(context);
        this.R1 = o52Var;
        this.P1 = 960;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, a73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    public m52(bk6 bk6Var, Activity activity) {
        super(activity);
        this.R1 = bk6Var;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, a73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }
}
