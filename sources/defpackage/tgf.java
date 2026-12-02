package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class tgf {
    public final byte a;
    public final yx6 b;

    public tgf(yx6 yx6Var, byte b) {
        this.a = b;
        this.b = yx6Var;
    }

    public final void a(tj9 tj9Var) {
        byte b = this.a;
        yx6 yx6Var = this.b;
        iod iodVar = (iod) tj9Var;
        switch (b) {
            case 0:
                Status a = iodVar.a();
                int i = a.a;
                if (i != 0) {
                    ji6 ji6Var = yx6Var.a;
                    String str = a.b;
                    Log.w(ji6Var.a, ji6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                yx6Var.l = null;
                if (!yx6Var.h.isEmpty()) {
                    le9 le9Var = yx6Var.i;
                    yy3 yy3Var = yx6Var.j;
                    le9Var.removeCallbacks(yy3Var);
                    le9Var.postDelayed(yy3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = iodVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ji6 ji6Var2 = yx6Var.a;
                    String str2 = a2.b;
                    Log.w(ji6Var2.a, ji6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                yx6Var.k = null;
                if (!yx6Var.h.isEmpty()) {
                    le9 le9Var2 = yx6Var.i;
                    yy3 yy3Var2 = yx6Var.j;
                    le9Var2.removeCallbacks(yy3Var2);
                    le9Var2.postDelayed(yy3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
