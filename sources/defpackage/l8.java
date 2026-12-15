package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, cyb cybVar, Context context) {
        super(context);
        int u0 = gyb.u0(i, cybVar);
        int u02 = gyb.u0(gyb.V6, cybVar);
        this.a = gyb.V0(getContext(), 2131231235, u02);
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

    public l8(Context context, cyb cybVar) {
        this(gyb.B8, cybVar, context);
    }
}
