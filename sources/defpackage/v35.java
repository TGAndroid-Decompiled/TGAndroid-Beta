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
        x1f.h(context);
        synchronized (v35.class) {
            v35Var = b;
            if (v35Var == null) {
                pff.a(context);
                v35Var = new v35(context);
                b = v35Var;
            }
        }
        return v35Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v35.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static gxe c(PackageInfo packageInfo, gxe... gxeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            n2f n2fVar = new n2f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < gxeVarArr.length; i++) {
                if (gxeVarArr[i].equals(n2fVar)) {
                    return gxeVarArr[i];
                }
            }
        }
        return null;
    }
}
