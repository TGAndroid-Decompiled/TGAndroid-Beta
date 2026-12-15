package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class lt2 extends kt2 {
    public final xla d;

    public lt2() {
        super((byte) 0);
        this.d = new xla(Shader.TileMode.CLAMP);
    }

    @Override
    public final void H(Canvas canvas, e6d e6dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(e6dVar.c(), e6dVar);
        Bitmap a = e6dVar.a();
        xla xlaVar = this.d;
        boolean c = f | xlaVar.c(a);
        xlaVar.d.setLocalMatrix(e6dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(xlaVar.d, ((xla) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, e6dVar);
    }
}
