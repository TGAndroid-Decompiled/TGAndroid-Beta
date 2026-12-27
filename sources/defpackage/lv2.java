package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class lv2 extends kv2 {
    public final gva d;

    public lv2() {
        super((byte) 0);
        this.d = new gva(Shader.TileMode.CLAMP);
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(m2fVar.c(), m2fVar);
        Bitmap a = m2fVar.a();
        gva gvaVar = this.d;
        boolean c = r | gvaVar.c(a);
        gvaVar.d.setLocalMatrix(m2fVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(gvaVar.d, ((gva) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, m2fVar);
    }
}
