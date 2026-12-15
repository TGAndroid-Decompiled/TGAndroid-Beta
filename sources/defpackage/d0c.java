package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class d0c extends FrameLayout {
    public final int a;
    public final Rect b;
    public final a1c c;

    public d0c(a1c a1cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = a1cVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a1c a1cVar = this.c;
        Drawable drawable = a1cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(a1cVar.X.getLeft() - rect.left, 0, a1cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        a1cVar.r.draw(canvas);
    }
}
