package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class j8 extends FrameLayout {
    public final Drawable a;

    public j8(int i, ule uleVar, Context context) {
        super(context);
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.V6, uleVar);
        this.a = yle.X0(getContext(), 2131231238, u02);
        setBackgroundColor(u0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getHeight());
            drawable.draw(canvas);
        }
    }

    public void setColor(int i) {
        setBackgroundColor(i);
    }

    public j8(Context context, ule uleVar) {
        this(yle.B8, uleVar, context);
    }
}
