package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class btf {
    public static final sod b = sod.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public btf(Context context, ysa ysaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (ytf.class) {
            if (ytf.b == null) {
                ytf.b = new ytf((byte) 0);
            }
        }
        this.a = "common";
        aj9.O();
        aj9.T(new ln7(this, (byte) 8));
        aj9.O();
        Objects.requireNonNull(ysaVar);
        aj9.T(new cdf(ysaVar, (byte) 3));
        sod sodVar = b;
        if (sodVar.containsKey("common")) {
            wv3.d(context, (String) sodVar.get("common"), false);
        }
    }
}
