package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class j8 extends FrameLayout {
    public final Drawable a;

    public j8(int i, atb atbVar, Context context) {
        super(context);
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.b7, atbVar);
        this.a = etb.V0(getContext(), 2131231235, v02);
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

    public j8(Context context, atb atbVar) {
        this(etb.H8, atbVar, context);
    }
}
