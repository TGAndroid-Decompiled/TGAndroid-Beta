package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class su2 extends pu2 {
    public final yta d;
    public final yta e;

    public su2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new yta(tileMode);
        this.e = new yta(tileMode);
    }

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(qgdVar.k, qgdVar);
        Bitmap bitmap = qgdVar.h;
        yta ytaVar = this.d;
        boolean c = r | ytaVar.c(bitmap);
        Bitmap d = qgdVar.d();
        yta ytaVar2 = this.e;
        boolean c2 = c | ytaVar2.c(d);
        BitmapShader bitmapShader = ytaVar.d;
        Matrix matrix = qgdVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ytaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ytaVar.d, new ComposeShader(ytaVar2.d, ((yta) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, qgdVar);
    }
}
