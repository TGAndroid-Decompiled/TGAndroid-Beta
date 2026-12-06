package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class jj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jj0(Context context, gj0 gj0Var, bec becVar) {
        this.a = context;
        this.c = gj0Var;
        this.d = becVar;
        this.e = new jof(this, true);
        this.f = new jof(this, false);
    }

    public final void a() {
        this.a = null;
        if (((pca) this.f) != null) {
            Utilities.e.a((pca) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(vr5 vr5Var) {
        if (vr5Var == null) {
            return null;
        }
        return c(vr5Var.c, vr5Var.a, vr5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((pca) this.f) != null) {
                    return null;
                }
            }
            if (((pca) this.f) != null) {
                Utilities.e.a((pca) this.f);
            }
            this.a = str;
            ar3 ar3Var = Utilities.e;
            pca pcaVar = new pca(this, bitmap, i, i2, str, z);
            this.f = pcaVar;
            ar3Var.b(pcaVar);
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

    public jj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
