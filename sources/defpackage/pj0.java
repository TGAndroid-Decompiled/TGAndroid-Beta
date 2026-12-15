package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class pj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pj0(Context context, mj0 mj0Var, qgc qgcVar) {
        this.a = context;
        this.c = mj0Var;
        this.d = qgcVar;
        this.e = new xqf(this, true);
        this.f = new xqf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((jea) this.f) != null) {
            Utilities.e.a((jea) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(vt5 vt5Var) {
        if (vt5Var == null) {
            return null;
        }
        return c(vt5Var.c, vt5Var.a, vt5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((jea) this.f) != null) {
                    return null;
                }
            }
            if (((jea) this.f) != null) {
                Utilities.e.a((jea) this.f);
            }
            this.a = str;
            sr3 sr3Var = Utilities.e;
            jea jeaVar = new jea(this, bitmap, i, i2, str, z);
            this.f = jeaVar;
            sr3Var.b(jeaVar);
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

    public pj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
