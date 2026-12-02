package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class pof {
    public static final gkd b = gkd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public pof(Context context, apa apaVar) {
        context.getPackageName();
        xo2.a(context);
        synchronized (mpf.class) {
            if (mpf.b == null) {
                mpf.b = new mpf((byte) 0);
            }
        }
        this.a = "common";
        if9.I0();
        if9.O0(new yk7(this, (byte) 8));
        if9.I0();
        Objects.requireNonNull(apaVar);
        if9.O0(new r8f(apaVar, (byte) 3));
        gkd gkdVar = b;
        if (gkdVar.containsKey("common")) {
            xu3.d(context, (String) gkdVar.get("common"), false);
        }
    }
}
