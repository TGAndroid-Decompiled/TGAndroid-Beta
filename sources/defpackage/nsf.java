package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class nsf {
    public static final fod b = fod.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public nsf(Context context, ssa ssaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (ktf.class) {
            if (ktf.b == null) {
                ktf.b = new ktf((byte) 0);
            }
        }
        this.a = "common";
        ui9.O();
        ui9.T(new fn7(this, (byte) 8));
        ui9.O();
        Objects.requireNonNull(ssaVar);
        ui9.T(new ocf(ssaVar, (byte) 3));
        fod fodVar = b;
        if (fodVar.containsKey("common")) {
            tv3.d(context, (String) fodVar.get("common"), false);
        }
    }
}
