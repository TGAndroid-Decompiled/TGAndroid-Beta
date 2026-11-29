package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class glf {
    public static final xgd b = xgd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public glf(Context context, fma fmaVar) {
        context.getPackageName();
        oo2.a(context);
        synchronized (dmf.class) {
            if (dmf.b == null) {
                dmf.b = new dmf((byte) 0);
            }
        }
        this.a = "common";
        rk6.q();
        rk6.F(new xi7(this, (byte) 8));
        rk6.q();
        Objects.requireNonNull(fmaVar);
        rk6.F(new i5f(fmaVar, (byte) 3));
        xgd xgdVar = b;
        if (xgdVar.containsKey("common")) {
            eu3.d(context, (String) xgdVar.get("common"), false);
        }
    }
}
