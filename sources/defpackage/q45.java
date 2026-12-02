package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class q45 {
    public static q45 b;
    public final Context a;

    public q45(Context context) {
        this.a = context.getApplicationContext();
    }

    public static q45 a(Context context) {
        q45 q45Var;
        v2f.h(context);
        synchronized (q45.class) {
            q45Var = b;
            if (q45Var == null) {
                pgf.a(context);
                q45Var = new q45(context);
                b = q45Var;
            }
        }
        return q45Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q45.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static eye c(PackageInfo packageInfo, eye... eyeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            l3f l3fVar = new l3f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < eyeVarArr.length; i++) {
                if (eyeVarArr[i].equals(l3fVar)) {
                    return eyeVarArr[i];
                }
            }
        }
        return null;
    }
}
