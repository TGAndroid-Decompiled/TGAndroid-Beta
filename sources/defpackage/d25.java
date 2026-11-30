package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class d25 {
    public static d25 b;
    public final Context a;

    public d25(Context context) {
        this.a = context.getApplicationContext();
    }

    public static d25 a(Context context) {
        d25 d25Var;
        vye.h(context);
        synchronized (d25.class) {
            d25Var = b;
            if (d25Var == null) {
                ucf.a(context);
                d25Var = new d25(context);
                b = d25Var;
            }
        }
        return d25Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d25.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static kue c(PackageInfo packageInfo, kue... kueVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            rze rzeVar = new rze(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < kueVarArr.length; i++) {
                if (kueVarArr[i].equals(rzeVar)) {
                    return kueVarArr[i];
                }
            }
        }
        return null;
    }
}
