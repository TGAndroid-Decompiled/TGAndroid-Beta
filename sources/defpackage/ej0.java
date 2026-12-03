package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class ej0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ej0(Context context, bj0 bj0Var, qib qibVar) {
        this.a = context;
        this.c = bj0Var;
        this.d = qibVar;
        this.e = new omf(this, true);
        this.f = new omf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((waa) this.f) != null) {
            Utilities.e.a((waa) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(hr5 hr5Var) {
        if (hr5Var == null) {
            return null;
        }
        return c(hr5Var.c, hr5Var.a, hr5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((waa) this.f) != null) {
                    return null;
                }
            }
            if (((waa) this.f) != null) {
                Utilities.e.a((waa) this.f);
            }
            this.a = str;
            vq3 vq3Var = Utilities.e;
            waa waaVar = new waa(this, bitmap, i, i2, str, z);
            this.f = waaVar;
            vq3Var.b(waaVar);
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

    public ej0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
