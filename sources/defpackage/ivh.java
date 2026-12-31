package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class ivh {
    public static gw6 a(t73 t73Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        z73 z73Var;
        w4b w4bVar = new w4b(t73Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        a7i.l(parse, "The uri must be set.");
        z73 z73Var2 = new z73(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        z73 z73Var3 = z73Var2;
        while (true) {
            try {
                x73 x73Var = new x73(w4bVar, z73Var3);
                try {
                    b = r61.b(x73Var);
                    z73Var = z73Var2;
                } catch (yl5 e) {
                    e = e;
                }
                try {
                    td6 td6Var = new td6(-1L, z73Var, SystemClock.elapsedRealtime());
                    td6Var.d = w4bVar.c;
                    td6Var.e = w4bVar.d;
                    td6Var.g = b.length;
                    ud6 ud6Var = new ud6(td6Var);
                    oj3 oj3Var = new oj3(b);
                    oj3Var.c = ud6Var;
                    gw6 gw6Var = new gw6(oj3Var);
                    pjf.h(x73Var);
                    return gw6Var;
                } catch (yl5 e2) {
                    e = e2;
                    z73Var2 = z73Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 != null) {
                            i++;
                            y73 a = z73Var3.a();
                            a.a = Uri.parse(str2);
                            z73Var3 = a.a();
                            pjf.h(x73Var);
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        pjf.h(x73Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    pjf.h(x73Var);
                    throw th32;
                }
                pjf.h(x73Var);
            } catch (Exception e3) {
                throw new hw6(z73Var2, w4bVar.c, w4bVar.a.getResponseHeaders(), w4bVar.b, e3);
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
