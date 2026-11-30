package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ptb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final nub c;

    public ptb(nub nubVar, Context context, int i, Rect rect) {
        super(context);
        this.c = nubVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        nub nubVar = this.c;
        Drawable drawable = nubVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(nubVar.X.getLeft() - rect.left, 0, nubVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        nubVar.r.draw(canvas);
    }
}
