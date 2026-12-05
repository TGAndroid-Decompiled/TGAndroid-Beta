package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class exb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final cyb c;

    public exb(cyb cybVar, Context context, int i, Rect rect) {
        super(context);
        this.c = cybVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cyb cybVar = this.c;
        Drawable drawable = cybVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(cybVar.X.getLeft() - rect.left, 0, cybVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        cybVar.r.draw(canvas);
    }
}
