package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, h8c h8cVar, Context context) {
        super(context);
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.V6, h8cVar);
        this.a = l8c.X0(getContext(), 2131231238, u02);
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

    public l8(Context context, h8c h8cVar) {
        this(l8c.B8, h8cVar, context);
    }
}
