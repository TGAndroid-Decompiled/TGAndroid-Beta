package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class usb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final stb c;

    public usb(stb stbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = stbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        stb stbVar = this.c;
        Drawable drawable = stbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(stbVar.X.getLeft() - rect.left, 0, stbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        stbVar.r.draw(canvas);
    }
}
