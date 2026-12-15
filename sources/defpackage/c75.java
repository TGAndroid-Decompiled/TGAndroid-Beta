package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class c75 {
    public static c75 b;
    public final Context a;

    public c75(Context context) {
        this.a = context.getApplicationContext();
    }

    public static c75 a(Context context) {
        c75 c75Var;
        l7f.h(context);
        synchronized (c75.class) {
            c75Var = b;
            if (c75Var == null) {
                ykf.a(context);
                c75Var = new c75(context);
                b = c75Var;
            }
        }
        return c75Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c75.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static o2f c(PackageInfo packageInfo, o2f... o2fVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            v7f v7fVar = new v7f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < o2fVarArr.length; i++) {
                if (o2fVarArr[i].equals(v7fVar)) {
                    return o2fVarArr[i];
                }
            }
        }
        return null;
    }
}
