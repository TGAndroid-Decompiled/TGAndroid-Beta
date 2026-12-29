package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class dmh {
    public static d07 a(i93 i93Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        o93 o93Var;
        vbb vbbVar = new vbb(i93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        wyh.l(parse, "The uri must be set.");
        o93 o93Var2 = new o93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        o93 o93Var3 = o93Var2;
        while (true) {
            try {
                m93 m93Var = new m93(vbbVar, o93Var3);
                try {
                    b = d71.b(m93Var);
                    o93Var = o93Var2;
                } catch (cp5 e) {
                    e = e;
                }
                try {
                    hh6 hh6Var = new hh6(-1L, o93Var, SystemClock.elapsedRealtime());
                    hh6Var.d = vbbVar.c;
                    hh6Var.e = vbbVar.d;
                    hh6Var.g = b.length;
                    ih6 ih6Var = new ih6(hh6Var);
                    ey3 ey3Var = new ey3(b);
                    ey3Var.c = ih6Var;
                    d07 d07Var = new d07(ey3Var);
                    lbf.h(m93Var);
                    return d07Var;
                } catch (cp5 e2) {
                    e = e2;
                    o93Var2 = o93Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 != null) {
                            i++;
                            n93 a = o93Var3.a();
                            a.a = Uri.parse(str2);
                            o93Var3 = a.a();
                            lbf.h(m93Var);
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        lbf.h(m93Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    lbf.h(m93Var);
                    throw th32;
                }
                lbf.h(m93Var);
            } catch (Exception e3) {
                throw new e07(o93Var2, vbbVar.c, vbbVar.a.getResponseHeaders(), vbbVar.b, e3);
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
