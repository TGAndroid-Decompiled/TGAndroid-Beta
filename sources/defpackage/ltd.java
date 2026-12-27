package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ltd extends FrameLayout {
    public final int a;
    public final Rect b;
    public final jud c;

    public ltd(jud judVar, Context context, int i, Rect rect) {
        super(context);
        this.c = judVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        jud judVar = this.c;
        Drawable drawable = judVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(judVar.a0.getLeft() - rect.left, 0, judVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        judVar.r.draw(canvas);
    }
}
