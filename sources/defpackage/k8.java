package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class k8 extends FrameLayout {
    public final Drawable a;

    public k8(int i, hvb hvbVar, Context context) {
        super(context);
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(lvb.b7, hvbVar);
        this.a = lvb.V0(getContext(), 2131231235, v02);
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

    public k8(Context context, hvb hvbVar) {
        this(lvb.H8, hvbVar, context);
    }
}
