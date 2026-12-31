package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class mqi {
    public static final nmg b = nmg.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public mqi(Context context, yla ylaVar) {
        context.getPackageName();
        qn2.a(context);
        synchronized (jri.class) {
            if (jri.b == null) {
                jri.b = new jri((byte) 0);
            }
        }
        this.a = "common";
        tm6.A();
        tm6.E(new gk7(this, (byte) 8));
        tm6.A();
        Objects.requireNonNull(ylaVar);
        tm6.E(new rai(ylaVar, (byte) 3));
        nmg nmgVar = b;
        if (nmgVar.containsKey("common")) {
            vu3.d(context, (String) nmgVar.get("common"), false);
        }
    }
}
