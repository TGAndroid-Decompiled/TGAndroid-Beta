package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class s85 {
    public static s85 b;
    public final Context a;

    public s85(Context context) {
        this.a = context.getApplicationContext();
    }

    public static s85 a(Context context) {
        s85 s85Var;
        dvh.h(context);
        synchronized (s85.class) {
            s85Var = b;
            if (s85Var == null) {
                i7i.a(context);
                s85Var = new s85(context);
                b = s85Var;
            }
        }
        return s85Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s85.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static xoh c(PackageInfo packageInfo, xoh... xohVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            euh euhVar = new euh(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < xohVarArr.length; i++) {
                if (xohVarArr[i].equals(euhVar)) {
                    return xohVarArr[i];
                }
            }
        }
        return null;
    }
}
