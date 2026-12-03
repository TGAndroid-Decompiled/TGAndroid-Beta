package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ovb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final mwb c;

    public ovb(mwb mwbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = mwbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mwb mwbVar = this.c;
        Drawable drawable = mwbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(mwbVar.X.getLeft() - rect.left, 0, mwbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        mwbVar.r.draw(canvas);
    }
}
