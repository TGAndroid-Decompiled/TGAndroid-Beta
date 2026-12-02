package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class j8 extends FrameLayout {
    public final Drawable a;

    public j8(int i, stb stbVar, Context context) {
        super(context);
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(xtb.b7, stbVar);
        this.a = xtb.V0(getContext(), 2131231235, v02);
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

    public j8(Context context, stb stbVar) {
        this(xtb.H8, stbVar, context);
    }
}
