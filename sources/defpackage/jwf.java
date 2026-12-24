package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class jwf {
    public static final asd b = asd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public jwf(Context context, pua puaVar) {
        context.getPackageName();
        rp2.a(context);
        synchronized (gxf.class) {
            if (gxf.b == null) {
                gxf.b = new gxf((byte) 0);
            }
        }
        this.a = "common";
        cq6.Q();
        cq6.V(new no7(this, (byte) 8));
        cq6.Q();
        Objects.requireNonNull(puaVar);
        cq6.V(new kgf(puaVar, (byte) 3));
        asd asdVar = b;
        if (asdVar.containsKey("common")) {
            xv3.d(context, (String) asdVar.get("common"), false);
        }
    }
}
