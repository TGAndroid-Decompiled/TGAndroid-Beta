package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class at2 extends zs2 {
    public final qka d;

    public at2() {
        super((byte) 0);
        this.d = new qka(Shader.TileMode.CLAMP);
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(l4dVar.c(), l4dVar);
        Bitmap a = l4dVar.a();
        qka qkaVar = this.d;
        boolean c = f | qkaVar.c(a);
        qkaVar.d.setLocalMatrix(l4dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(qkaVar.d, ((qka) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, l4dVar);
    }
}
