package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class m2c extends FrameLayout {
    public final int a;
    public final Rect b;
    public final k3c c;

    public m2c(k3c k3cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = k3cVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        k3c k3cVar = this.c;
        Drawable drawable = k3cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(k3cVar.X.getLeft() - rect.left, 0, k3cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        k3cVar.r.draw(canvas);
    }
}
