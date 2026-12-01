package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class onf {
    public static final gjd b = gjd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public onf(Context context, koa koaVar) {
        context.getPackageName();
        ko2.a(context);
        synchronized (lof.class) {
            if (lof.b == null) {
                lof.b = new lof((byte) 0);
            }
        }
        this.a = "common";
        yl6.I0();
        yl6.O0(new fk7(this, (byte) 8));
        yl6.I0();
        Objects.requireNonNull(koaVar);
        yl6.O0(new q7f(koaVar, (byte) 3));
        gjd gjdVar = b;
        if (gjdVar.containsKey("common")) {
            eu3.d(context, (String) gjdVar.get("common"), false);
        }
    }
}
