package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class dj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dj0(Context context, aj0 aj0Var, pib pibVar) {
        this.a = context;
        this.c = aj0Var;
        this.d = pibVar;
        this.e = new omf(this, true);
        this.f = new omf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((vaa) this.f) != null) {
            Utilities.e.a((vaa) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(fr5 fr5Var) {
        if (fr5Var == null) {
            return null;
        }
        return c(fr5Var.c, fr5Var.a, fr5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((vaa) this.f) != null) {
                    return null;
                }
            }
            if (((vaa) this.f) != null) {
                Utilities.e.a((vaa) this.f);
            }
            this.a = str;
            uq3 uq3Var = Utilities.e;
            vaa vaaVar = new vaa(this, bitmap, i, i2, str, z);
            this.f = vaaVar;
            uq3Var.c(vaaVar);
            return (Bitmap) this.c;
        }
        return null;
    }

    public final Bitmap d(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return null;
        }
        return c(imageReceiver.n(), imageReceiver.R, imageReceiver.V, imageReceiver.W, false);
    }

    public dj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
