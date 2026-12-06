package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ayc extends EditTextBoldCursor {
    public int N1;
    public final yl O1;
    public final zn P1;
    public final nvb Q1;

    public ayc(Context context, nvb nvbVar) {
        super(context);
        this.Q1 = nvbVar;
        this.N1 = 960;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.P1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        znVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.N1 <= 0) {
            i = svb.p7;
        } else {
            i = svb.P5;
        }
        int a = this.O1.a(svb.w0(i, this.Q1), false);
        zn znVar = this.P1;
        znVar.u(a);
        int scrollX = getScrollX();
        int M = ul.M(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        znVar.setBounds(M - ul.M(48.0f), height - Math.min(ul.M(44.0f), getHeight()), M, height);
        znVar.draw(canvas);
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
        zn znVar = this.P1;
        if (znVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        znVar.a();
        int i4 = this.N1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        znVar.t(str, isAttachedToWindow(), true);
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
