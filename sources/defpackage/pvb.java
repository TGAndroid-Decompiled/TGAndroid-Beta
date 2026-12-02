package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class pvb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final nwb c;

    public pvb(nwb nwbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = nwbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        nwb nwbVar = this.c;
        Drawable drawable = nwbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(nwbVar.X.getLeft() - rect.left, 0, nwbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        nwbVar.r.draw(canvas);
    }
}
