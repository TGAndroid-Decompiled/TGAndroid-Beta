package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class hsb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final ftb c;

    public hsb(ftb ftbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = ftbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ftb ftbVar = this.c;
        Drawable drawable = ftbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(ftbVar.X.getLeft() - rect.left, 0, ftbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        ftbVar.r.draw(canvas);
    }
}
