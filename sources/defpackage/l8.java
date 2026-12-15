package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, ayb aybVar, Context context) {
        super(context);
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.V6, aybVar);
        this.a = eyb.V0(getContext(), 2131231235, u02);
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

    public l8(Context context, ayb aybVar) {
        this(eyb.B8, aybVar, context);
    }
}
