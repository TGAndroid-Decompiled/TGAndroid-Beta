package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class tv2 extends qv2 {
    public final oua d;
    public final oua e;

    public tv2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new oua(tileMode);
        this.e = new oua(tileMode);
    }

    @Override
    public final void t0(Canvas canvas, vhd vhdVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(vhdVar.k, vhdVar);
        Bitmap bitmap = vhdVar.h;
        oua ouaVar = this.d;
        boolean c = r | ouaVar.c(bitmap);
        Bitmap d = vhdVar.d();
        oua ouaVar2 = this.e;
        boolean c2 = c | ouaVar2.c(d);
        BitmapShader bitmapShader = ouaVar.d;
        Matrix matrix = vhdVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ouaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ouaVar.d, new ComposeShader(ouaVar2.d, ((oua) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, vhdVar);
    }
}
