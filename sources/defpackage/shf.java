package defpackage;

import android.content.Context;
import android.os.SystemClock;
public final class shf implements wj2, ar2, uu3 {
    public shf(Context context) {
    }

    @Override
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final le0 b(Context context, String str, tu3 tu3Var) {
        le0 le0Var = new le0();
        int a = tu3Var.a(context, str, true);
        le0Var.b = a;
        if (a != 0) {
            le0Var.c = 1;
            return le0Var;
        }
        int b = tu3Var.b(context, str);
        le0Var.a = b;
        if (b != 0) {
            le0Var.c = -1;
        }
        return le0Var;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        return new w64(hm2Var.d(zj7.class));
    }
}
