package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class vse {
    public static hy6 a(q93 q93Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        w93 w93Var;
        mab mabVar = new mab(q93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        p5f.l(parse, "The uri must be set.");
        w93 w93Var2 = new w93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        w93 w93Var3 = w93Var2;
        while (true) {
            try {
                u93 u93Var = new u93(mabVar, w93Var3);
                try {
                    try {
                        b = s61.b(u93Var);
                        w93Var = w93Var2;
                    } catch (ao5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    dg6 dg6Var = new dg6(-1L, w93Var, SystemClock.elapsedRealtime());
                    dg6Var.d = mabVar.c;
                    dg6Var.e = mabVar.d;
                    dg6Var.g = b.length;
                    eg6 eg6Var = new eg6(dg6Var);
                    dq4 dq4Var = new dq4(b);
                    dq4Var.c = eg6Var;
                    hy6 hy6Var = new hy6(dq4Var);
                    String str2 = wkc.a;
                    try {
                        u93Var.close();
                    } catch (IOException unused) {
                    }
                    return hy6Var;
                } catch (ao5 e2) {
                    e = e2;
                    w93Var2 = w93Var;
                    int i2 = e.c;
                    String str3 = null;
                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str3 = (String) list.get(0);
                    }
                    if (str3 != null) {
                        i++;
                        v93 a = w93Var3.a();
                        a.a = Uri.parse(str3);
                        w93Var3 = a.a();
                        String str4 = wkc.a;
                        try {
                            u93Var.close();
                        } catch (IOException unused2) {
                        }
                    } else {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    String str5 = wkc.a;
                    try {
                        u93Var.close();
                    } catch (IOException unused3) {
                    }
                    throw th3;
                }
            } catch (Exception e3) {
                throw new iy6(w93Var2, mabVar.c, mabVar.a.getResponseHeaders(), mabVar.b, e3);
            }
        }
    }

    public static boolean b(Throwable th) {
        if (Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(")) {
            return true;
        }
        return false;
    }

    public static boolean c(Throwable th) {
        if (Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(")) {
            return true;
        }
        return false;
    }
}
