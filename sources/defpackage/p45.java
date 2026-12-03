package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class p45 {
    public static p45 b;
    public final Context a;

    public p45(Context context) {
        this.a = context.getApplicationContext();
    }

    public static p45 a(Context context) {
        p45 p45Var;
        u2f.h(context);
        synchronized (p45.class) {
            p45Var = b;
            if (p45Var == null) {
                ogf.a(context);
                p45Var = new p45(context);
                b = p45Var;
            }
        }
        return p45Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p45.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static dye c(PackageInfo packageInfo, dye... dyeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            k3f k3fVar = new k3f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < dyeVarArr.length; i++) {
                if (dyeVarArr[i].equals(k3fVar)) {
                    return dyeVarArr[i];
                }
            }
        }
        return null;
    }
}
