package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class jt2 extends it2 {
    public final yna d;

    public jt2() {
        super((byte) 0);
        this.d = new yna(Shader.TileMode.CLAMP);
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(p9dVar.c(), p9dVar);
        Bitmap a = p9dVar.a();
        yna ynaVar = this.d;
        boolean c = f | ynaVar.c(a);
        ynaVar.d.setLocalMatrix(p9dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ynaVar.d, ((yna) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, p9dVar);
    }
}
