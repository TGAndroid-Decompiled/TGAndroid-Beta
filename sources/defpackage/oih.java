package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class oih {
    public static wy6 a(h93 h93Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        n93 n93Var;
        cab cabVar = new cab(h93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        evh.l(parse, "The uri must be set.");
        n93 n93Var2 = new n93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        n93 n93Var3 = n93Var2;
        while (true) {
            try {
                l93 l93Var = new l93(cabVar, n93Var3);
                try {
                    b = c71.b(l93Var);
                    n93Var = n93Var2;
                } catch (ap5 e) {
                    e = e;
                }
                try {
                    dh6 dh6Var = new dh6(-1L, n93Var, SystemClock.elapsedRealtime());
                    dh6Var.d = cabVar.c;
                    dh6Var.e = cabVar.d;
                    dh6Var.g = b.length;
                    eh6 eh6Var = new eh6(dh6Var);
                    dy3 dy3Var = new dy3(b);
                    dy3Var.c = eh6Var;
                    wy6 wy6Var = new wy6(dy3Var);
                    t7f.h(l93Var);
                    return wy6Var;
                } catch (ap5 e2) {
                    e = e2;
                    n93Var2 = n93Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 != null) {
                            i++;
                            m93 a = n93Var3.a();
                            a.a = Uri.parse(str2);
                            n93Var3 = a.a();
                            t7f.h(l93Var);
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        t7f.h(l93Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    t7f.h(l93Var);
                    throw th32;
                }
                t7f.h(l93Var);
            } catch (Exception e3) {
                throw new xy6(n93Var2, cabVar.c, cabVar.a.getResponseHeaders(), cabVar.b, e3);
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
