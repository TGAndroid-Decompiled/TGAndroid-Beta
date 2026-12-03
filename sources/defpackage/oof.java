package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class oof {
    public static final fkd b = fkd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public oof(Context context, apa apaVar) {
        context.getPackageName();
        yo2.a(context);
        synchronized (lpf.class) {
            if (lpf.b == null) {
                lpf.b = new lpf((byte) 0);
            }
        }
        this.a = "common";
        if9.I0();
        if9.O0(new yk7(this, (byte) 8));
        if9.I0();
        Objects.requireNonNull(apaVar);
        if9.O0(new q8f(apaVar, (byte) 3));
        fkd fkdVar = b;
        if (fkdVar.containsKey("common")) {
            yu3.d(context, (String) fkdVar.get("common"), false);
        }
    }
}
