package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, z6c z6cVar, Context context) {
        super(context);
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.V6, z6cVar);
        this.a = d7c.X0(getContext(), 2131231238, u02);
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

    public l8(Context context, z6c z6cVar) {
        this(d7c.B8, z6cVar, context);
    }
}
