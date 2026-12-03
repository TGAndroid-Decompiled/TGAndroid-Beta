package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class qs2 extends ps2 {
    public final cia d;

    public qs2() {
        super((byte) 0);
        this.d = new cia(Shader.TileMode.CLAMP);
    }

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(s1dVar.c(), s1dVar);
        Bitmap a = s1dVar.a();
        cia ciaVar = this.d;
        boolean c = f | ciaVar.c(a);
        ciaVar.d.setLocalMatrix(s1dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ciaVar.d, ((cia) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, s1dVar);
    }
}
