package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class e75 {
    public static e75 b;
    public final Context a;

    public e75(Context context) {
        this.a = context.getApplicationContext();
    }

    public static e75 a(Context context) {
        e75 e75Var;
        n7f.h(context);
        synchronized (e75.class) {
            e75Var = b;
            if (e75Var == null) {
                alf.a(context);
                e75Var = new e75(context);
                b = e75Var;
            }
        }
        return e75Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e75.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static q2f c(PackageInfo packageInfo, q2f... q2fVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            x7f x7fVar = new x7f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < q2fVarArr.length; i++) {
                if (q2fVarArr[i].equals(x7fVar)) {
                    return q2fVarArr[i];
                }
            }
        }
        return null;
    }
}
