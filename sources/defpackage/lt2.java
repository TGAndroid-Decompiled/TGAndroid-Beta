package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class lt2 extends kt2 {
    public final ama d;

    public lt2() {
        super((byte) 0);
        this.d = new ama(Shader.TileMode.CLAMP);
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(i6dVar.c(), i6dVar);
        Bitmap a = i6dVar.a();
        ama amaVar = this.d;
        boolean c = f | amaVar.c(a);
        amaVar.d.setLocalMatrix(i6dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(amaVar.d, ((ama) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, i6dVar);
    }
}
