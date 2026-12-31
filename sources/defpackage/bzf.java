package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bzf extends EditTextBoldCursor {
    public int Q1;
    public final tm R1;
    public final wo S1;
    public final wue T1;

    public bzf(Context context, wue wueVar) {
        super(context);
        this.T1 = wueVar;
        this.Q1 = 960;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.S1 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        woVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.Q1 <= 0) {
            i = ave.j7;
        } else {
            i = ave.J5;
        }
        int a = this.R1.a(ave.u0(i, this.T1), false);
        wo woVar = this.S1;
        woVar.u(a);
        int scrollX = getScrollX();
        int M = pm.M(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        woVar.setBounds(M - pm.M(48.0f), height - Math.min(pm.M(44.0f), getHeight()), M, height);
        woVar.draw(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String str;
        super.onTextChanged(charSequence, i, i2, i3);
        wo woVar = this.S1;
        if (woVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        woVar.a();
        int i4 = this.Q1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        woVar.t(str, isAttachedToWindow(), true);
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.S1 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
