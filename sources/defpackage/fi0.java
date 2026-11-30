package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class fi0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public fi0(Context context, di0 di0Var, qkc qkcVar) {
        this.a = context;
        this.c = di0Var;
        this.d = qkcVar;
        this.e = new uif(this, true);
        this.f = new uif(this, false);
    }

    public final void a() {
        this.a = null;
        if (((w7a) this.f) != null) {
            Utilities.e.a((w7a) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(lo5 lo5Var) {
        if (lo5Var == null) {
            return null;
        }
        return c(lo5Var.c, lo5Var.a, lo5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((w7a) this.f) != null) {
                    return null;
                }
            }
            if (((w7a) this.f) != null) {
                Utilities.e.a((w7a) this.f);
            }
            this.a = str;
            dp3 dp3Var = Utilities.e;
            w7a w7aVar = new w7a(this, bitmap, i, i2, str, z);
            this.f = w7aVar;
            dp3Var.c(w7aVar);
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

    public fi0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
