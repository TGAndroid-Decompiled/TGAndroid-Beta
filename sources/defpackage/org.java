package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class org {
    public static u57 a(ec3 ec3Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        kc3 kc3Var;
        jlb jlbVar = new jlb(ec3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        i4h.l(parse, "The uri must be set.");
        kc3 kc3Var2 = new kc3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        kc3 kc3Var3 = kc3Var2;
        while (true) {
            try {
                ic3 ic3Var = new ic3(jlbVar, kc3Var3);
                try {
                    b = g81.b(ic3Var);
                    kc3Var = kc3Var2;
                } catch (pu5 e) {
                    e = e;
                }
                try {
                    jn6 jn6Var = new jn6(-1L, kc3Var, SystemClock.elapsedRealtime());
                    jn6Var.d = jlbVar.c;
                    jn6Var.e = jlbVar.d;
                    jn6Var.g = b.length;
                    kn6 kn6Var = new kn6(jn6Var);
                    us4 us4Var = new us4(b, (byte) 10);
                    us4Var.c = kn6Var;
                    u57 u57Var = new u57(us4Var);
                    ghe.h(ic3Var);
                    return u57Var;
                } catch (pu5 e2) {
                    e = e2;
                    kc3Var2 = kc3Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 != null) {
                            i++;
                            jc3 a = kc3Var3.a();
                            a.a = Uri.parse(str2);
                            kc3Var3 = a.a();
                            ghe.h(ic3Var);
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        ghe.h(ic3Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    ghe.h(ic3Var);
                    throw th32;
                }
                ghe.h(ic3Var);
            } catch (Exception e3) {
                throw new v57(kc3Var2, jlbVar.c, jlbVar.a.getResponseHeaders(), jlbVar.b, e3);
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
