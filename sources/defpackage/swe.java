package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class swe extends EditTextBoldCursor {
    public int Q1;
    public final en R1;
    public final hp S1;
    public final krd T1;

    public swe(Context context, krd krdVar) {
        super(context);
        this.T1 = krdVar;
        this.Q1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.S1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        hpVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.Q1 <= 0) {
            i = ord.j7;
        } else {
            i = ord.J5;
        }
        int a = this.R1.a(ord.u0(i, this.T1), false);
        hp hpVar = this.S1;
        hpVar.u(a);
        int scrollX = getScrollX();
        int M = an.M(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        hpVar.setBounds(M - an.M(48.0f), height - Math.min(an.M(44.0f), getHeight()), M, height);
        hpVar.draw(canvas);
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
        hp hpVar = this.S1;
        if (hpVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        hpVar.a();
        int i4 = this.Q1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        hpVar.t(str, isAttachedToWindow(), true);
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
