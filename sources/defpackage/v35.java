package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class v35 {
    public static v35 b;
    public final Context a;

    public v35(Context context) {
        this.a = context.getApplicationContext();
    }

    public static v35 a(Context context) {
        v35 v35Var;
        t1f.h(context);
        synchronized (v35.class) {
            v35Var = b;
            if (v35Var == null) {
                lff.a(context);
                v35Var = new v35(context);
                b = v35Var;
            }
        }
        return v35Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v35.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static cxe c(PackageInfo packageInfo, cxe... cxeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            j2f j2fVar = new j2f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < cxeVarArr.length; i++) {
                if (cxeVarArr[i].equals(j2fVar)) {
                    return cxeVarArr[i];
                }
            }
        }
        return null;
    }
}
