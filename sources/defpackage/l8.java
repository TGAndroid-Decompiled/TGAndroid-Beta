package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, f6c f6cVar, Context context) {
        super(context);
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.V6, f6cVar);
        this.a = j6c.V0(getContext(), 2131231237, u02);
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

    public l8(Context context, f6c f6cVar) {
        this(j6c.B8, f6cVar, context);
    }
}
