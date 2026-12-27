package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class vc5 {
    public static vc5 b;
    public final Context a;

    public vc5(Context context) {
        this.a = context.getApplicationContext();
    }

    public static vc5 a(Context context) {
        vc5 vc5Var;
        g4h.h(context);
        synchronized (vc5.class) {
            vc5Var = b;
            if (vc5Var == null) {
                ahh.a(context);
                vc5Var = new vc5(context);
                b = vc5Var;
            }
        }
        return vc5Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc5.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static qyg c(PackageInfo packageInfo, qyg... qygVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            x3h x3hVar = new x3h(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < qygVarArr.length; i++) {
                if (qygVarArr[i].equals(x3hVar)) {
                    return qygVarArr[i];
                }
            }
        }
        return null;
    }
}
