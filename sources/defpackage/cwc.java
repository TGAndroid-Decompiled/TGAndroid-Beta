package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class cwc extends EditTextBoldCursor {
    public int N1;
    public final sl O1;
    public final tn P1;
    public final stb Q1;

    public cwc(Context context, stb stbVar) {
        super(context);
        this.Q1 = stbVar;
        this.N1 = 960;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.P1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        tnVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.N1 <= 0) {
            i = xtb.p7;
        } else {
            i = xtb.P5;
        }
        int a = this.O1.a(xtb.v0(i, this.Q1), false);
        tn tnVar = this.P1;
        tnVar.u(a);
        int scrollX = getScrollX();
        int M = ol.M(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        tnVar.setBounds(M - ol.M(48.0f), height - Math.min(ol.M(44.0f), getHeight()), M, height);
        tnVar.draw(canvas);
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
        tn tnVar = this.P1;
        if (tnVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        tnVar.a();
        int i4 = this.N1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        tnVar.t(str, isAttachedToWindow(), true);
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
