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
    public final tl O1;
    public int P1;
    public final un Q1;
    public final Object R1;

    public n52(x1d x1dVar, Activity activity) {
        super(activity);
        this.R1 = x1dVar;
        this.P1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        unVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.N1;
        Object obj = this.R1;
        tl tlVar = this.O1;
        un unVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i = lvb.p7;
                } else {
                    i = lvb.P5;
                }
                unVar.u(tlVar.a(lvb.v0(i, ((p52) obj).c), false));
                int M = pl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                unVar.setBounds(M - pl.M(48.0f), height - Math.min(pl.M(44.0f), getHeight()), M, height);
                unVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = lvb.p7;
                } else {
                    i2 = lvb.P5;
                }
                unVar.u(tlVar.a(lvb.v0(i2, ((fh6) obj).getResourceProvider()), false));
                unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                unVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = lvb.p7;
                } else {
                    i3 = lvb.P5;
                }
                unVar.u(tlVar.a(lvb.v0(i3, (hvb) obj), false));
                unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                unVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = lvb.p7;
                } else {
                    i4 = lvb.P5;
                }
                unVar.u(tlVar.a(lvb.v0(i4, ((x1d) obj).getResourceProvider()), false));
                int M2 = pl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                unVar.setBounds(M2 - pl.M(48.0f), height2 - Math.min(pl.M(44.0f), getHeight()), M2, height2);
                unVar.draw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), 1073741824));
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
        un unVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    unVar.a();
                    int i4 = this.P1;
                    if (i4 <= 100) {
                        str = Integer.toString(i4);
                    }
                    unVar.t(str, isAttachedToWindow(), true);
                    invalidate();
                    return;
                }
                return;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 96 - charSequence.length();
                    unVar.a();
                    if (this.P1 <= 12) {
                        str = String.valueOf(this.P1);
                    }
                    unVar.t(str, true, true);
                    return;
                }
                return;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 32 - charSequence.length();
                    unVar.a();
                    if (this.P1 <= 4) {
                        str = String.valueOf(this.P1);
                    }
                    unVar.t(str, true, true);
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    unVar.a();
                    int i5 = this.P1;
                    if (i5 <= 100) {
                        str = Integer.toString(i5);
                    }
                    unVar.t(str, isAttachedToWindow(), true);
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

    public n52(Activity activity, hvb hvbVar) {
        super(activity);
        this.R1 = hvbVar;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    public n52(p52 p52Var, Context context) {
        super(context);
        this.R1 = p52Var;
        this.P1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        unVar.setCallback(this);
    }

    public n52(fh6 fh6Var, Activity activity) {
        super(activity);
        this.R1 = fh6Var;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }
}
