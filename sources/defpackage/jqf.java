package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class jqf {
    public static final amd b = amd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public jqf(Context context, uqa uqaVar) {
        context.getPackageName();
        cp2.a(context);
        synchronized (grf.class) {
            if (grf.b == null) {
                grf.b = new grf((byte) 0);
            }
        }
        this.a = "common";
        in6.u0();
        in6.G0(new pl7(this, (byte) 8));
        in6.u0();
        Objects.requireNonNull(uqaVar);
        in6.G0(new laf(uqaVar, (byte) 3));
        amd amdVar = b;
        if (amdVar.containsKey("common")) {
            dv3.d(context, (String) amdVar.get("common"), false);
        }
    }
}
