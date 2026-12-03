package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class hqe {
    public static mw6 a(h93 h93Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        n93 n93Var;
        u7b u7bVar = new u7b(h93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        v2f.l(parse, "The uri must be set.");
        n93 n93Var2 = new n93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        n93 n93Var3 = n93Var2;
        while (true) {
            try {
                l93 l93Var = new l93(u7bVar, n93Var3);
                try {
                    try {
                        b = i61.b(l93Var);
                        n93Var = n93Var2;
                    } catch (jm5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    je6 je6Var = new je6(-1L, n93Var, SystemClock.elapsedRealtime());
                    je6Var.d = u7bVar.c;
                    je6Var.e = u7bVar.d;
                    je6Var.g = b.length;
                    ke6 ke6Var = new ke6(je6Var);
                    em4 em4Var = new em4(b);
                    em4Var.c = ke6Var;
                    mw6 mw6Var = new mw6(em4Var);
                    String str2 = hic.a;
                    try {
                        l93Var.close();
                    } catch (IOException unused) {
                    }
                    return mw6Var;
                } catch (jm5 e2) {
                    e = e2;
                    n93Var2 = n93Var;
                    int i2 = e.c;
                    String str3 = null;
                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str3 = (String) list.get(0);
                    }
                    if (str3 != null) {
                        i++;
                        m93 a = n93Var3.a();
                        a.a = Uri.parse(str3);
                        n93Var3 = a.a();
                        String str4 = hic.a;
                        try {
                            l93Var.close();
                        } catch (IOException unused2) {
                        }
                    } else {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    String str5 = hic.a;
                    try {
                        l93Var.close();
                    } catch (IOException unused3) {
                    }
                    throw th3;
                }
            } catch (Exception e3) {
                throw new nw6(n93Var2, u7bVar.c, u7bVar.a.getResponseHeaders(), u7bVar.b, e3);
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
