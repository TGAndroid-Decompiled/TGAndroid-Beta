package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class ts2 extends qs2 {
    public final kja d;
    public final kja e;

    public ts2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new kja(tileMode);
        this.e = new kja(tileMode);
    }

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(j3dVar.k, j3dVar);
        Bitmap bitmap = j3dVar.h;
        kja kjaVar = this.d;
        boolean c = f | kjaVar.c(bitmap);
        Bitmap d = j3dVar.d();
        kja kjaVar2 = this.e;
        boolean c2 = c | kjaVar2.c(d);
        BitmapShader bitmapShader = kjaVar.d;
        Matrix matrix = j3dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        kjaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(kjaVar.d, new ComposeShader(kjaVar2.d, ((kja) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, j3dVar);
    }
}
