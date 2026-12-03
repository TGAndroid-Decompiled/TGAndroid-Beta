package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class o52 extends EditTextBoldCursor {
    public final byte N1 = 2;
    public final tl O1;
    public int P1;
    public final un Q1;
    public final Object R1;

    public o52(k0d k0dVar, Activity activity) {
        super(activity);
        this.R1 = k0dVar;
        this.P1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, k63.h);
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
                    i = wtb.p7;
                } else {
                    i = wtb.P5;
                }
                unVar.u(tlVar.a(wtb.v0(i, ((q52) obj).c), false));
                int M = pl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                unVar.setBounds(M - pl.M(48.0f), height - Math.min(pl.M(44.0f), getHeight()), M, height);
                unVar.draw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i2 = wtb.p7;
                } else {
                    i2 = wtb.P5;
                }
                unVar.u(tlVar.a(wtb.v0(i2, ((vg6) obj).getResourceProvider()), false));
                unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                unVar.draw(canvas);
                return;
            case 2:
                super.dispatchDraw(canvas);
                if (this.P1 < 0) {
                    i3 = wtb.p7;
                } else {
                    i3 = wtb.P5;
                }
                unVar.u(tlVar.a(wtb.v0(i3, (stb) obj), false));
                unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                unVar.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                if (this.P1 <= 0) {
                    i4 = wtb.p7;
                } else {
                    i4 = wtb.P5;
                }
                unVar.u(tlVar.a(wtb.v0(i4, ((k0d) obj).getResourceProvider()), false));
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

    public o52(Activity activity, stb stbVar) {
        super(activity);
        this.R1 = stbVar;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    public o52(q52 q52Var, Context context) {
        super(context);
        this.R1 = q52Var;
        this.P1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        unVar.setCallback(this);
    }

    public o52(vg6 vg6Var, Activity activity) {
        super(activity);
        this.R1 = vg6Var;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }
}
