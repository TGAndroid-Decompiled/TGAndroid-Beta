package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class dtc extends EditTextBoldCursor {
    public int N1;
    public final lm O1;
    public final io P1;
    public final wqb Q1;

    public dtc(Context context, wqb wqbVar) {
        super(context);
        this.Q1 = wqbVar;
        this.N1 = 960;
        this.O1 = new lm(this);
        io ioVar = new io(false, true, true);
        this.P1 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.N1 <= 0) {
            i = brb.p7;
        } else {
            i = brb.P5;
        }
        int a = this.O1.a(brb.v0(i, this.Q1), false);
        io ioVar = this.P1;
        ioVar.u(a);
        int scrollX = getScrollX();
        int L = hm.L(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        ioVar.setBounds(L - hm.L(48.0f), height - Math.min(hm.L(44.0f), getHeight()), L, height);
        ioVar.draw(canvas);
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
        io ioVar = this.P1;
        if (ioVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        ioVar.a();
        int i4 = this.N1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        ioVar.t(str, isAttachedToWindow(), true);
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.P1 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
