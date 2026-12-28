package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class ek0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ek0(Context context, ck0 ck0Var, cj9 cj9Var) {
        this.a = context;
        this.c = ck0Var;
        this.d = cj9Var;
        this.e = new hdi(this, true);
        this.f = new hdi(this, false);
    }

    public final void a() {
        this.a = null;
        if (((rda) this.f) != null) {
            Utilities.e.a((rda) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(au5 au5Var) {
        if (au5Var == null) {
            return null;
        }
        return c(au5Var.c, au5Var.a, au5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((rda) this.f) != null) {
                    return null;
                }
            }
            if (((rda) this.f) != null) {
                Utilities.e.a((rda) this.f);
            }
            this.a = str;
            is3 is3Var = Utilities.e;
            rda rdaVar = new rda(this, bitmap, i, i2, str, z);
            this.f = rdaVar;
            is3Var.b(rdaVar);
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

    public ek0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
