package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, k0c k0cVar, Context context) {
        super(context);
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.V6, k0cVar);
        this.a = p0c.W0(getContext(), 2131231237, u02);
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

    public l8(Context context, k0c k0cVar) {
        this(p0c.B8, k0cVar, context);
    }
}
