package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, yxb yxbVar, Context context) {
        super(context);
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(cyb.V6, yxbVar);
        this.a = cyb.V0(getContext(), 2131231235, u02);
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

    public l8(Context context, yxb yxbVar) {
        this(cyb.B8, yxbVar, context);
    }
}
