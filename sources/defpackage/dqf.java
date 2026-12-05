package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class dqf {
    public static final vld b = vld.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public dqf(Context context, hqa hqaVar) {
        context.getPackageName();
        yo2.a(context);
        synchronized (arf.class) {
            if (arf.b == null) {
                arf.b = new arf((byte) 0);
            }
        }
        this.a = "common";
        ng9.H0();
        ng9.N0(new jl7(this, (byte) 8));
        ng9.H0();
        Objects.requireNonNull(hqaVar);
        ng9.N0(new faf(hqaVar, (byte) 3));
        vld vldVar = b;
        if (vldVar.containsKey("common")) {
            zu3.d(context, (String) vldVar.get("common"), false);
        }
    }
}
