package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
public final class bb extends Drawable {
    public final byte a;
    public final mie b;
    public final db c;

    public bb(db dbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = dbVar;
                this.b = new mie(str, 14.0f, nm.o());
                return;
            default:
                this.c = dbVar;
                this.b = new mie(str, 14.0f, nm.o());
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        db dbVar = this.c;
        mie mieVar = this.b;
        switch (b) {
            case 0:
                int i = dbVar.s;
                this.b.c(getBounds().centerX() - (mieVar.c / 2.0f), getBounds().centerY(), 1.0f, i, canvas);
                return;
            default:
                int i2 = dbVar.s;
                this.b.c(getBounds().centerX() - (mieVar.c / 2.0f), getBounds().centerY(), 1.0f, i2, canvas);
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
        byte b = this.a;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }
}
