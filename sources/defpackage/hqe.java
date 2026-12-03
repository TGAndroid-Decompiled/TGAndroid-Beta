package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class hqe {
    public static kw6 a(g93 g93Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        m93 m93Var;
        t7b t7bVar = new t7b(g93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        v2f.l(parse, "The uri must be set.");
        m93 m93Var2 = new m93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        m93 m93Var3 = m93Var2;
        while (true) {
            try {
                k93 k93Var = new k93(t7bVar, m93Var3);
                try {
                    try {
                        b = h61.b(k93Var);
                        m93Var = m93Var2;
                    } catch (hm5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    he6 he6Var = new he6(-1L, m93Var, SystemClock.elapsedRealtime());
                    he6Var.d = t7bVar.c;
                    he6Var.e = t7bVar.d;
                    he6Var.g = b.length;
                    ie6 ie6Var = new ie6(he6Var);
                    dm4 dm4Var = new dm4(b);
                    dm4Var.c = ie6Var;
                    kw6 kw6Var = new kw6(dm4Var);
                    String str2 = gic.a;
                    try {
                        k93Var.close();
                    } catch (IOException unused) {
                    }
                    return kw6Var;
                } catch (hm5 e2) {
                    e = e2;
                    m93Var2 = m93Var;
                    int i2 = e.c;
                    String str3 = null;
                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str3 = (String) list.get(0);
                    }
                    if (str3 != null) {
                        i++;
                        l93 a = m93Var3.a();
                        a.a = Uri.parse(str3);
                        m93Var3 = a.a();
                        String str4 = gic.a;
                        try {
                            k93Var.close();
                        } catch (IOException unused2) {
                        }
                    } else {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    String str5 = gic.a;
                    try {
                        k93Var.close();
                    } catch (IOException unused3) {
                    }
                    throw th3;
                }
            } catch (Exception e3) {
                throw new lw6(m93Var2, t7bVar.c, t7bVar.a.getResponseHeaders(), t7bVar.b, e3);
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
