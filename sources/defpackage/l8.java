package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class l8 extends FrameLayout {
    public final Drawable a;

    public l8(int i, nvb nvbVar, Context context) {
        super(context);
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.b7, nvbVar);
        this.a = svb.W0(getContext(), 2131231235, w02);
        setBackgroundColor(w0);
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

    public l8(Context context, nvb nvbVar) {
        this(svb.H8, nvbVar, context);
    }
}
