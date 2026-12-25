package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class k4g {
    public static final g0e b = g0e.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public k4g(Context context, f1b f1bVar) {
        context.getPackageName();
        yr2.a(context);
        synchronized (h5g.class) {
            if (h5g.b == null) {
                h5g.b = new h5g((byte) 0);
            }
        }
        this.a = "common";
        bw6.b0();
        bw6.g0(new au7(this, (byte) 8));
        bw6.b0();
        Objects.requireNonNull(f1bVar);
        bw6.g0(new mof(f1bVar, (byte) 3));
        g0e g0eVar = b;
        if (g0eVar.containsKey("common")) {
            pz3.d(context, (String) g0eVar.get("common"), false);
        }
    }
}
