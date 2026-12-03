package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class cwc extends EditTextBoldCursor {
    public int N1;
    public final tl O1;
    public final un P1;
    public final stb Q1;

    public cwc(Context context, stb stbVar) {
        super(context);
        this.Q1 = stbVar;
        this.N1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.P1 = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        unVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.N1 <= 0) {
            i = wtb.p7;
        } else {
            i = wtb.P5;
        }
        int a = this.O1.a(wtb.v0(i, this.Q1), false);
        un unVar = this.P1;
        unVar.u(a);
        int scrollX = getScrollX();
        int M = pl.M(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        unVar.setBounds(M - pl.M(48.0f), height - Math.min(pl.M(44.0f), getHeight()), M, height);
        unVar.draw(canvas);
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
        un unVar = this.P1;
        if (unVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        unVar.a();
        int i4 = this.N1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        unVar.t(str, isAttachedToWindow(), true);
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
