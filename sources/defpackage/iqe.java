package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class iqe {
    public static lw6 a(g93 g93Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        m93 m93Var;
        u7b u7bVar = new u7b(g93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        w2f.l(parse, "The uri must be set.");
        m93 m93Var2 = new m93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        m93 m93Var3 = m93Var2;
        while (true) {
            try {
                k93 k93Var = new k93(u7bVar, m93Var3);
                try {
                    try {
                        b = h61.b(k93Var);
                        m93Var = m93Var2;
                    } catch (im5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ie6 ie6Var = new ie6(-1L, m93Var, SystemClock.elapsedRealtime());
                    ie6Var.d = u7bVar.c;
                    ie6Var.e = u7bVar.d;
                    ie6Var.g = b.length;
                    je6 je6Var = new je6(ie6Var);
                    em4 em4Var = new em4(b);
                    em4Var.c = je6Var;
                    lw6 lw6Var = new lw6(em4Var);
                    String str2 = hic.a;
                    try {
                        k93Var.close();
                    } catch (IOException unused) {
                    }
                    return lw6Var;
                } catch (im5 e2) {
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
                        String str4 = hic.a;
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
                    String str5 = hic.a;
                    try {
                        k93Var.close();
                    } catch (IOException unused3) {
                    }
                    throw th3;
                }
            } catch (Exception e3) {
                throw new mw6(m93Var2, u7bVar.c, u7bVar.a.getResponseHeaders(), u7bVar.b, e3);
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
