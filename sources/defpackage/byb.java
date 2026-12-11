package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class byb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final zyb c;

    public byb(zyb zybVar, Context context, int i, Rect rect) {
        super(context);
        this.c = zybVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zyb zybVar = this.c;
        Drawable drawable = zybVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(zybVar.X.getLeft() - rect.left, 0, zybVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        zybVar.r.draw(canvas);
    }
}
