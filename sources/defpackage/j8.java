package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class j8 extends FrameLayout {
    public final Drawable a;

    public j8(int i, trb trbVar, Context context) {
        super(context);
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(xrb.b7, trbVar);
        this.a = xrb.V0(getContext(), 2131231235, v02);
        setBackgroundColor(v0);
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

    public j8(Context context, trb trbVar) {
        this(xrb.H8, trbVar, context);
    }
}
