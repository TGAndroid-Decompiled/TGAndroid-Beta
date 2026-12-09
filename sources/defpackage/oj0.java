package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class oj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public oj0(Context context, lj0 lj0Var, vec vecVar) {
        this.a = context;
        this.c = lj0Var;
        this.d = vecVar;
        this.e = new cpf(this, true);
        this.f = new cpf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((jda) this.f) != null) {
            Utilities.e.a((jda) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(zs5 zs5Var) {
        if (zs5Var == null) {
            return null;
        }
        return c(zs5Var.c, zs5Var.a, zs5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((jda) this.f) != null) {
                    return null;
                }
            }
            if (((jda) this.f) != null) {
                Utilities.e.a((jda) this.f);
            }
            this.a = str;
            dr3 dr3Var = Utilities.e;
            jda jdaVar = new jda(this, bitmap, i, i2, str, z);
            this.f = jdaVar;
            dr3Var.b(jdaVar);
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

    public oj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
