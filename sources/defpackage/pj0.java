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

    public pj0(Context context, mj0 mj0Var, qec qecVar) {
        this.a = context;
        this.c = mj0Var;
        this.d = qecVar;
        this.e = new uof(this, true);
        this.f = new uof(this, false);
    }

    public final void a() {
        this.a = null;
        if (((cda) this.f) != null) {
            Utilities.e.a((cda) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(ys5 ys5Var) {
        if (ys5Var == null) {
            return null;
        }
        return c(ys5Var.c, ys5Var.a, ys5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((cda) this.f) != null) {
                    return null;
                }
            }
            if (((cda) this.f) != null) {
                Utilities.e.a((cda) this.f);
            }
            this.a = str;
            cr3 cr3Var = Utilities.e;
            cda cdaVar = new cda(this, bitmap, i, i2, str, z);
            this.f = cdaVar;
            cr3Var.b(cdaVar);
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
