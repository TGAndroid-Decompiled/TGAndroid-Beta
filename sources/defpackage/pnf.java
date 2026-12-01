package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class pnf {
    public static final hjd b = hjd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public pnf(Context context, loa loaVar) {
        context.getPackageName();
        ko2.a(context);
        synchronized (mof.class) {
            if (mof.b == null) {
                mof.b = new mof((byte) 0);
            }
        }
        this.a = "common";
        xl6.I0();
        xl6.O0(new fk7(this, (byte) 8));
        xl6.I0();
        Objects.requireNonNull(loaVar);
        xl6.O0(new r7f(loaVar, (byte) 3));
        hjd hjdVar = b;
        if (hjdVar.containsKey("common")) {
            du3.d(context, (String) hjdVar.get("common"), false);
        }
    }
}
