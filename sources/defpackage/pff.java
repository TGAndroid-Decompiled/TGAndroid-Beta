package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class pff {
    public final byte a;
    public final fx6 b;

    public pff(fx6 fx6Var, byte b) {
        this.a = b;
        this.b = fx6Var;
    }

    public final void a(aj9 aj9Var) {
        byte b = this.a;
        fx6 fx6Var = this.b;
        end endVar = (end) aj9Var;
        switch (b) {
            case 0:
                Status a = endVar.a();
                int i = a.a;
                if (i != 0) {
                    oh6 oh6Var = fx6Var.a;
                    String str = a.b;
                    Log.w(oh6Var.a, oh6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                fx6Var.l = null;
                if (!fx6Var.h.isEmpty()) {
                    rd9 rd9Var = fx6Var.i;
                    ey3 ey3Var = fx6Var.j;
                    rd9Var.removeCallbacks(ey3Var);
                    rd9Var.postDelayed(ey3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = endVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    oh6 oh6Var2 = fx6Var.a;
                    String str2 = a2.b;
                    Log.w(oh6Var2.a, oh6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                fx6Var.k = null;
                if (!fx6Var.h.isEmpty()) {
                    rd9 rd9Var2 = fx6Var.i;
                    ey3 ey3Var2 = fx6Var.j;
                    rd9Var2.removeCallbacks(ey3Var2);
                    rd9Var2.postDelayed(ey3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
