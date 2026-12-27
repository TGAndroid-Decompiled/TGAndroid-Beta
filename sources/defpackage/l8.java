package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, krd krdVar, Context context) {
        super(context);
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.V6, krdVar);
        this.a = ord.X0(getContext(), 2131231238, u02);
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

    public l8(Context context, krd krdVar) {
        this(ord.B8, krdVar, context);
    }
}
