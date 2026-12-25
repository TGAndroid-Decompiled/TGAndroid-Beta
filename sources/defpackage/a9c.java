package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class a9c extends FrameLayout {
    public final int a;
    public final Rect b;
    public final y9c c;

    public a9c(y9c y9cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = y9cVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        y9c y9cVar = this.c;
        Drawable drawable = y9cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(y9cVar.a0.getLeft() - rect.left, 0, y9cVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        y9cVar.r.draw(canvas);
    }
}
