package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class uqf {
    public static final mmd b = mmd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public uqf(Context context, jra jraVar) {
        context.getPackageName();
        hp2.a(context);
        synchronized (rrf.class) {
            if (rrf.b == null) {
                rrf.b = new rrf((byte) 0);
            }
        }
        this.a = "common";
        no6.P0();
        no6.U0(new im7(this, (byte) 8));
        no6.P0();
        Objects.requireNonNull(jraVar);
        no6.U0(new waf(jraVar, (byte) 3));
        mmd mmdVar = b;
        if (mmdVar.containsKey("common")) {
            fv3.d(context, (String) mmdVar.get("common"), false);
        }
    }
}
