package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class vs2 extends us2 {
    public final vja d;

    public vs2() {
        super((byte) 0);
        this.d = new vja(Shader.TileMode.CLAMP);
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(q3dVar.c(), q3dVar);
        Bitmap a = q3dVar.a();
        vja vjaVar = this.d;
        boolean c = f | vjaVar.c(a);
        vjaVar.d.setLocalMatrix(q3dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(vjaVar.d, ((vja) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, q3dVar);
    }
}
