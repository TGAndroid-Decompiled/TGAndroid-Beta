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

    public qi0(Context context, ni0 ni0Var, qob qobVar) {
        this.a = context;
        this.c = ni0Var;
        this.d = qobVar;
        this.e = new plf(this, true);
        this.f = new plf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((haa) this.f) != null) {
            Utilities.e.a((haa) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(lq5 lq5Var) {
        if (lq5Var == null) {
            return null;
        }
        return c(lq5Var.c, lq5Var.a, lq5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((haa) this.f) != null) {
                    return null;
                }
            }
            if (((haa) this.f) != null) {
                Utilities.e.a((haa) this.f);
            }
            this.a = str;
            zp3 zp3Var = Utilities.e;
            haa haaVar = new haa(this, bitmap, i, i2, str, z);
            this.f = haaVar;
            zp3Var.c(haaVar);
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
