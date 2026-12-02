package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class qs2 extends ps2 {
    public final dia d;

    public qs2() {
        super((byte) 0);
        this.d = new dia(Shader.TileMode.CLAMP);
    }

    @Override
    public final void F(Canvas canvas, t1d t1dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(t1dVar.c(), t1dVar);
        Bitmap a = t1dVar.a();
        dia diaVar = this.d;
        boolean c = f | diaVar.c(a);
        diaVar.d.setLocalMatrix(t1dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(diaVar.d, ((dia) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, t1dVar);
    }
}
