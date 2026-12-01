package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class qi0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public qi0(Context context, ni0 ni0Var, pob pobVar) {
        this.a = context;
        this.c = ni0Var;
        this.d = pobVar;
        this.e = new olf(this, true);
        this.f = new olf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((gaa) this.f) != null) {
            Utilities.e.a((gaa) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(mq5 mq5Var) {
        if (mq5Var == null) {
            return null;
        }
        return c(mq5Var.c, mq5Var.a, mq5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((gaa) this.f) != null) {
                    return null;
                }
            }
            if (((gaa) this.f) != null) {
                Utilities.e.a((gaa) this.f);
            }
            this.a = str;
            aq3 aq3Var = Utilities.e;
            gaa gaaVar = new gaa(this, bitmap, i, i2, str, z);
            this.f = gaaVar;
            aq3Var.c(gaaVar);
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

    public qi0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
