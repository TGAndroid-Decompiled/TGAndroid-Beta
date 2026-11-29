package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class fj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public fj0(Context context, dj0 dj0Var, nmb nmbVar) {
        this.a = context;
        this.c = dj0Var;
        this.d = nmbVar;
        this.e = new gjf(this, true);
        this.f = new gjf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((d8a) this.f) != null) {
            Utilities.e.a((d8a) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(hp5 hp5Var) {
        if (hp5Var == null) {
            return null;
        }
        return c(hp5Var.c, hp5Var.a, hp5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((d8a) this.f) != null) {
                    return null;
                }
            }
            if (((d8a) this.f) != null) {
                Utilities.e.a((d8a) this.f);
            }
            this.a = str;
            aq3 aq3Var = Utilities.e;
            d8a d8aVar = new d8a(this, bitmap, i, i2, str, z);
            this.f = d8aVar;
            aq3Var.c(d8aVar);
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

    public fj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
