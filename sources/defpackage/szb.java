package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class szb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final p0c c;

    public szb(p0c p0cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = p0cVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        p0c p0cVar = this.c;
        Drawable drawable = p0cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(p0cVar.X.getLeft() - rect.left, 0, p0cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        p0cVar.r.draw(canvas);
    }
}
