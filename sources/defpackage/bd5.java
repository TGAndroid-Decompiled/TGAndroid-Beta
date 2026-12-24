package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class bd5 {
    public static bd5 b;
    public final Context a;

    public bd5(Context context) {
        this.a = context.getApplicationContext();
    }

    public static bd5 a(Context context) {
        bd5 bd5Var;
        zkf.h(context);
        synchronized (bd5.class) {
            bd5Var = b;
            if (bd5Var == null) {
                uxf.a(context);
                bd5Var = new bd5(context);
                b = bd5Var;
            }
        }
        return bd5Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd5.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static kff c(PackageInfo packageInfo, kff... kffVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            rkf rkfVar = new rkf(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < kffVarArr.length; i++) {
                if (kffVarArr[i].equals(rkfVar)) {
                    return kffVarArr[i];
                }
            }
        }
        return null;
    }
}
