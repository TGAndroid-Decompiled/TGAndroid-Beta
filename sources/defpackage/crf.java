package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class crf {
    public static final tmd b = tmd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public crf(Context context, qra qraVar) {
        context.getPackageName();
        hp2.a(context);
        synchronized (zrf.class) {
            if (zrf.b == null) {
                zrf.b = new zrf((byte) 0);
            }
        }
        this.a = "common";
        oo6.A0();
        oo6.G0(new vm7(this, (byte) 8));
        oo6.A0();
        Objects.requireNonNull(qraVar);
        oo6.G0(new ebf(qraVar, (byte) 3));
        tmd tmdVar = b;
        if (tmdVar.containsKey("common")) {
            hv3.d(context, (String) tmdVar.get("common"), false);
        }
    }
}
