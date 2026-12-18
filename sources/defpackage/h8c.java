package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class h8c extends FrameLayout {
    public final int a;
    public final Rect b;
    public final f9c c;

    public h8c(f9c f9cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = f9cVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        f9c f9cVar = this.c;
        Drawable drawable = f9cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(f9cVar.a0.getLeft() - rect.left, 0, f9cVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        f9cVar.r.draw(canvas);
    }
}
