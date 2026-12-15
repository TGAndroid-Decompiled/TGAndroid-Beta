package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class b75 {
    public static b75 b;
    public final Context a;

    public b75(Context context) {
        this.a = context.getApplicationContext();
    }

    public static b75 a(Context context) {
        b75 b75Var;
        j7f.h(context);
        synchronized (b75.class) {
            b75Var = b;
            if (b75Var == null) {
                wkf.a(context);
                b75Var = new b75(context);
                b = b75Var;
            }
        }
        return b75Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b75.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static m2f c(PackageInfo packageInfo, m2f... m2fVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            t7f t7fVar = new t7f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < m2fVarArr.length; i++) {
                if (m2fVarArr[i].equals(t7fVar)) {
                    return m2fVarArr[i];
                }
            }
        }
        return null;
    }
}
