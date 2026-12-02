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

    public dj0(Context context, aj0 aj0Var, qib qibVar) {
        this.a = context;
        this.c = aj0Var;
        this.d = qibVar;
        this.e = new pmf(this, true);
        this.f = new pmf(this, false);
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

    public final Bitmap b(gr5 gr5Var) {
        if (gr5Var == null) {
            return null;
        }
        return c(gr5Var.c, gr5Var.a, gr5Var.e, 0, false);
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
            uq3 uq3Var = Utilities.e;
            waa waaVar = new waa(this, bitmap, i, i2, str, z);
            this.f = waaVar;
            uq3Var.c(waaVar);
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
