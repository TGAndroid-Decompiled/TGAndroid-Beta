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

    public pj0(Context context, mj0 mj0Var, ugc ugcVar) {
        this.a = context;
        this.c = mj0Var;
        this.d = ugcVar;
        this.e = new brf(this, true);
        this.f = new brf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((mea) this.f) != null) {
            Utilities.e.a((mea) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(yt5 yt5Var) {
        if (yt5Var == null) {
            return null;
        }
        return c(yt5Var.c, yt5Var.a, yt5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((mea) this.f) != null) {
                    return null;
                }
            }
            if (((mea) this.f) != null) {
                Utilities.e.a((mea) this.f);
            }
            this.a = str;
            tr3 tr3Var = Utilities.e;
            mea meaVar = new mea(this, bitmap, i, i2, str, z);
            this.f = meaVar;
            tr3Var.b(meaVar);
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
