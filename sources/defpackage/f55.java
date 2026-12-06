package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class f55 {
    public static f55 b;
    public final Context a;

    public f55(Context context) {
        this.a = context.getApplicationContext();
    }

    public static f55 a(Context context) {
        f55 f55Var;
        r4f.h(context);
        synchronized (f55.class) {
            f55Var = b;
            if (f55Var == null) {
                jif.a(context);
                f55Var = new f55(context);
                b = f55Var;
            }
        }
        return f55Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f55.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static yze c(PackageInfo packageInfo, yze... yzeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            f5f f5fVar = new f5f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < yzeVarArr.length; i++) {
                if (yzeVarArr[i].equals(f5fVar)) {
                    return yzeVarArr[i];
                }
            }
        }
        return null;
    }
}
