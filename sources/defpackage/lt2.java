package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class lt2 extends kt2 {
    public final ula d;

    public lt2() {
        super((byte) 0);
        this.d = new ula(Shader.TileMode.CLAMP);
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(u5dVar.c(), u5dVar);
        Bitmap a = u5dVar.a();
        ula ulaVar = this.d;
        boolean c = f | ulaVar.c(a);
        ulaVar.d.setLocalMatrix(u5dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ulaVar.d, ((ula) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, u5dVar);
    }
}
