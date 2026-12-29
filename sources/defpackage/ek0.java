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

    public ek0(Context context, ck0 ck0Var, uk9 uk9Var) {
        this.a = context;
        this.c = ck0Var;
        this.d = uk9Var;
        this.e = new bhi(this, true);
        this.f = new bhi(this, false);
    }

    public final void a() {
        this.a = null;
        if (((kfa) this.f) != null) {
            Utilities.e.a((kfa) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(cu5 cu5Var) {
        if (cu5Var == null) {
            return null;
        }
        return c(cu5Var.c, cu5Var.a, cu5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (TextUtils.equals((String) this.a, str)) {
                Bitmap bitmap2 = (Bitmap) this.c;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                if (((kfa) this.f) != null) {
                    return null;
                }
            }
            if (((kfa) this.f) != null) {
                Utilities.e.a((kfa) this.f);
            }
            this.a = str;
            js3 js3Var = Utilities.e;
            kfa kfaVar = new kfa(this, bitmap, i, i2, str, z);
            this.f = kfaVar;
            js3Var.b(kfaVar);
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
