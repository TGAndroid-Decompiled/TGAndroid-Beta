package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class j65 {
    public static j65 b;
    public final Context a;

    public j65(Context context) {
        this.a = context.getApplicationContext();
    }

    public static j65 a(Context context) {
        j65 j65Var;
        o5f.h(context);
        synchronized (j65.class) {
            j65Var = b;
            if (j65Var == null) {
                cjf.a(context);
                j65Var = new j65(context);
                b = j65Var;
            }
        }
        return j65Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j65.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static s0f c(PackageInfo packageInfo, s0f... s0fVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            z5f z5fVar = new z5f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < s0fVarArr.length; i++) {
                if (s0fVarArr[i].equals(z5fVar)) {
                    return s0fVarArr[i];
                }
            }
        }
        return null;
    }
}
