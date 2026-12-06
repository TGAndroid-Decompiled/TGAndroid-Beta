package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class lxb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final jyb c;

    public lxb(jyb jybVar, Context context, int i, Rect rect) {
        super(context);
        this.c = jybVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        jyb jybVar = this.c;
        Drawable drawable = jybVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(jybVar.X.getLeft() - rect.left, 0, jybVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        jybVar.r.draw(canvas);
    }
}
