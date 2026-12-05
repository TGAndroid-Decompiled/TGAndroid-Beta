package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class rs2 extends qs2 {
    public final kja d;

    public rs2() {
        super((byte) 0);
        this.d = new kja(Shader.TileMode.CLAMP);
    }

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(j3dVar.c(), j3dVar);
        Bitmap a = j3dVar.a();
        kja kjaVar = this.d;
        boolean c = f | kjaVar.c(a);
        kjaVar.d.setLocalMatrix(j3dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(kjaVar.d, ((kja) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, j3dVar);
    }
}
