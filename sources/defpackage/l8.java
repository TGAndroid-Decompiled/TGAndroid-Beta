package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, wue wueVar, Context context) {
        super(context);
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.V6, wueVar);
        this.a = ave.X0(getContext(), 2131231238, u02);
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

    public l8(Context context, wue wueVar) {
        this(ave.B8, wueVar, context);
    }
}
