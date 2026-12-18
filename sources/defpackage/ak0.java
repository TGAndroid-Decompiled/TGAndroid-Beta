package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class ak0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ak0(Context context, yj0 yj0Var, iga igaVar) {
        this.a = context;
        this.c = yj0Var;
        this.d = igaVar;
        this.e = new h1g(this, true);
        this.f = new h1g(this, false);
    }

    public final void a() {
        this.a = null;
        if (((hma) this.f) != null) {
            Utilities.e.a((hma) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(sy5 sy5Var) {
        if (sy5Var == null) {
            return null;
        }
        return c(sy5Var.c, sy5Var.a, sy5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((hma) this.f) != null) {
                    return null;
                }
            }
            if (((hma) this.f) != null) {
                Utilities.e.a((hma) this.f);
            }
            this.a = str;
            iu3 iu3Var = Utilities.e;
            hma hmaVar = new hma(this, bitmap, i, i2, str, z);
            this.f = hmaVar;
            iu3Var.b(hmaVar);
            return (Bitmap) this.c;
        }
        return null;
    }

    public final Bitmap d(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return null;
        }
        return c(imageReceiver.m(), imageReceiver.U, imageReceiver.Y, imageReceiver.Z, false);
    }

    public ak0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
