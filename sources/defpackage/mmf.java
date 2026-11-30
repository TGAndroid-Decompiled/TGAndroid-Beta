package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class mmf {
    public static final did b = did.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public mmf(Context context, ena enaVar) {
        context.getPackageName();
        sn2.a(context);
        synchronized (jnf.class) {
            if (jnf.b == null) {
                jnf.b = new jnf((byte) 0);
            }
        }
        this.a = "common";
        al6.u();
        al6.F(new ej7(this, (byte) 8));
        al6.u();
        Objects.requireNonNull(enaVar);
        al6.F(new o6f(enaVar, (byte) 3));
        did didVar = b;
        if (didVar.containsKey("common")) {
            jt3.d(context, (String) didVar.get("common"), false);
        }
    }
}
