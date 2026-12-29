package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class t85 {
    public static t85 b;
    public final Context a;

    public t85(Context context) {
        this.a = context.getApplicationContext();
    }

    public static t85 a(Context context) {
        t85 t85Var;
        ryh.h(context);
        synchronized (t85.class) {
            t85Var = b;
            if (t85Var == null) {
                bbi.a(context);
                t85Var = new t85(context);
                b = t85Var;
            }
        }
        return t85Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t85.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static rsh c(PackageInfo packageInfo, rsh... rshVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            yxh yxhVar = new yxh(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < rshVarArr.length; i++) {
                if (rshVarArr[i].equals(yxhVar)) {
                    return rshVarArr[i];
                }
            }
        }
        return null;
    }
}
