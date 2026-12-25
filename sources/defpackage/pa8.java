package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class pa8 extends TextView {
    public final qa8 a;

    public pa8(qa8 qa8Var, Context context, int i) {
        super(context);
        this.a = qa8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        qa8 qa8Var = this.a;
        if (qa8Var.e.getAdapter() instanceof h84) {
            ((h84) qa8Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        qa8 qa8Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            d7c.G1(background, qa8Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(qa8Var.b(f));
    }
}
