package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class fyb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final dzb c;

    public fyb(dzb dzbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = dzbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        dzb dzbVar = this.c;
        Drawable drawable = dzbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(dzbVar.X.getLeft() - rect.left, 0, dzbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        dzbVar.r.draw(canvas);
    }
}
