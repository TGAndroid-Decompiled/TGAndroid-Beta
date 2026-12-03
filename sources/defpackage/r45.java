package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class r45 {
    public static r45 b;
    public final Context a;

    public r45(Context context) {
        this.a = context.getApplicationContext();
    }

    public static r45 a(Context context) {
        r45 r45Var;
        u2f.h(context);
        synchronized (r45.class) {
            r45Var = b;
            if (r45Var == null) {
                ogf.a(context);
                r45Var = new r45(context);
                b = r45Var;
            }
        }
        return r45Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r45.b(android.content.pm.PackageInfo, boolean):boolean");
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
