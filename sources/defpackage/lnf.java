package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class lnf {
    public static final djd b = djd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public lnf(Context context, hoa hoaVar) {
        context.getPackageName();
        ko2.a(context);
        synchronized (iof.class) {
            if (iof.b == null) {
                iof.b = new iof((byte) 0);
            }
        }
        this.a = "common";
        xl6.I0();
        xl6.O0(new ek7(this, (byte) 8));
        xl6.I0();
        Objects.requireNonNull(hoaVar);
        xl6.O0(new n7f(hoaVar, (byte) 3));
        djd djdVar = b;
        if (djdVar.containsKey("common")) {
            du3.d(context, (String) djdVar.get("common"), false);
        }
    }
}
