package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class tv2 extends sv2 {
    public final ova d;

    public tv2() {
        super((byte) 0);
        this.d = new ova(Shader.TileMode.CLAMP);
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(fjdVar.c(), fjdVar);
        Bitmap a = fjdVar.a();
        ova ovaVar = this.d;
        boolean c = r | ovaVar.c(a);
        ovaVar.d.setLocalMatrix(fjdVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ovaVar.d, ((ova) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, fjdVar);
    }
}
