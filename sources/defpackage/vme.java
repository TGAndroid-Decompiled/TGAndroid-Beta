package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class vme {
    public static mu6 a(p83 p83Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        v83 v83Var;
        v4b v4bVar = new v4b(p83Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        kze.l(parse, "The uri must be set.");
        v83 v83Var2 = new v83(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        v83 v83Var3 = v83Var2;
        while (true) {
            try {
                t83 t83Var = new t83(v4bVar, v83Var3);
                try {
                    try {
                        b = j61.b(t83Var);
                        v83Var = v83Var2;
                    } catch (hk5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    hc6 hc6Var = new hc6(-1L, v83Var, SystemClock.elapsedRealtime());
                    hc6Var.d = v4bVar.c;
                    hc6Var.e = v4bVar.d;
                    hc6Var.g = b.length;
                    ic6 ic6Var = new ic6(hc6Var);
                    pk4 pk4Var = new pk4(b);
                    pk4Var.c = ic6Var;
                    mu6 mu6Var = new mu6(pk4Var);
                    String str2 = ifc.a;
                    try {
                        t83Var.close();
                    } catch (IOException unused) {
                    }
                    return mu6Var;
                } catch (hk5 e2) {
                    e = e2;
                    v83Var2 = v83Var;
                    int i2 = e.c;
                    String str3 = null;
                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str3 = (String) list.get(0);
                    }
                    if (str3 != null) {
                        i++;
                        u83 a = v83Var3.a();
                        a.a = Uri.parse(str3);
                        v83Var3 = a.a();
                        String str4 = ifc.a;
                        try {
                            t83Var.close();
                        } catch (IOException unused2) {
                        }
                    } else {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    String str5 = ifc.a;
                    try {
                        t83Var.close();
                    } catch (IOException unused3) {
                    }
                    throw th3;
                }
            } catch (Exception e3) {
                throw new nu6(v83Var2, v4bVar.c, v4bVar.a.getResponseHeaders(), v4bVar.b, e3);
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
