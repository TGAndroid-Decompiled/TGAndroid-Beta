package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class sb5 {
    public static sb5 b;
    public final Context a;

    public sb5(Context context) {
        this.a = context.getApplicationContext();
    }

    public static sb5 a(Context context) {
        sb5 sb5Var;
        mif.h(context);
        synchronized (sb5.class) {
            sb5Var = b;
            if (sb5Var == null) {
                hvf.a(context);
                sb5Var = new sb5(context);
                b = sb5Var;
            }
        }
        return sb5Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb5.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static xcf c(PackageInfo packageInfo, xcf... xcfVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            eif eifVar = new eif(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < xcfVarArr.length; i++) {
                if (xcfVarArr[i].equals(eifVar)) {
                    return xcfVarArr[i];
                }
            }
        }
        return null;
    }
}
