package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class m75 {
    public static m75 b;
    public final Context a;

    public m75(Context context) {
        this.a = context.getApplicationContext();
    }

    public static m75 a(Context context) {
        m75 m75Var;
        saf.h(context);
        synchronized (m75.class) {
            m75Var = b;
            if (m75Var == null) {
                jof.a(context);
                m75Var = new m75(context);
                b = m75Var;
            }
        }
        return m75Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m75.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static z5f c(PackageInfo packageInfo, z5f... z5fVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            gbf gbfVar = new gbf(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < z5fVarArr.length; i++) {
                if (z5fVarArr[i].equals(gbfVar)) {
                    return z5fVarArr[i];
                }
            }
        }
        return null;
    }
}
