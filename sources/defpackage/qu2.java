package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class qu2 extends pu2 {
    public final yta d;

    public qu2() {
        super((byte) 0);
        this.d = new yta(Shader.TileMode.CLAMP);
    }

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(qgdVar.c(), qgdVar);
        Bitmap a = qgdVar.a();
        yta ytaVar = this.d;
        boolean c = r | ytaVar.c(a);
        ytaVar.d.setLocalMatrix(qgdVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ytaVar.d, ((yta) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, qgdVar);
    }
}
