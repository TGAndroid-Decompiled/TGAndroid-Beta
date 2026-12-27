package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class nv2 extends kv2 {
    public final gva d;
    public final gva e;

    public nv2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new gva(tileMode);
        this.e = new gva(tileMode);
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(m2fVar.k, m2fVar);
        Bitmap bitmap = m2fVar.h;
        gva gvaVar = this.d;
        boolean c = r | gvaVar.c(bitmap);
        Bitmap d = m2fVar.d();
        gva gvaVar2 = this.e;
        boolean c2 = c | gvaVar2.c(d);
        BitmapShader bitmapShader = gvaVar.d;
        Matrix matrix = m2fVar.c;
        bitmapShader.setLocalMatrix(matrix);
        gvaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(gvaVar.d, new ComposeShader(gvaVar2.d, ((gva) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, m2fVar);
    }
}
