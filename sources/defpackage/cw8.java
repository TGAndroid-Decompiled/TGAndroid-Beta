package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class cw8 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public cw8(zia ziaVar) {
        this.a = (byte) 1;
        int L = hm.L(16.0f);
        int L2 = hm.L(16.0f);
        int i = brb.d6;
        wqb wqbVar = ziaVar.c;
        this.b = brb.c0(L, L2, brb.v(brb.v0(i, wqbVar), brb.p1(0.04f, brb.v0(brb.G6, wqbVar))));
        this.c = new Rect();
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        ShapeDrawable shapeDrawable = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                rect.set(getBounds());
                rect.inset(hm.L(2.0f), hm.L(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(hm.L(2.0f), hm.L(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
        }
    }

    @Override
    public final int getOpacity() {
        byte b = this.a;
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                this.b.setAlpha(i);
                return;
            default:
                this.b.setAlpha(i);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(ColorFilter colorFilter) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    public cw8(xia xiaVar) {
        this.a = (byte) 0;
        this.b = brb.c0(hm.L(16.0f), hm.L(16.0f), 0);
        this.c = new Rect();
    }
}
