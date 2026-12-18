package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class u5f {
    public static p47 a(ib3 ib3Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        ob3 ob3Var;
        sjb sjbVar = new sjb(ib3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        nif.l(parse, "The uri must be set.");
        ob3 ob3Var2 = new ob3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        ob3 ob3Var3 = ob3Var2;
        while (true) {
            try {
                mb3 mb3Var = new mb3(sjbVar, ob3Var3);
                try {
                    b = m71.b(mb3Var);
                    ob3Var = ob3Var2;
                } catch (rt5 e) {
                    e = e;
                }
                try {
                    hm6 hm6Var = new hm6(-1L, ob3Var, SystemClock.elapsedRealtime());
                    hm6Var.d = sjbVar.c;
                    hm6Var.e = sjbVar.d;
                    hm6Var.g = b.length;
                    im6 im6Var = new im6(hm6Var);
                    lu4 lu4Var = new lu4(b, (byte) 10);
                    lu4Var.c = im6Var;
                    p47 p47Var = new p47(lu4Var);
                    ovc.h(mb3Var);
                    return p47Var;
                } catch (rt5 e2) {
                    e = e2;
                    ob3Var2 = ob3Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 != null) {
                            i++;
                            nb3 a = ob3Var3.a();
                            a.a = Uri.parse(str2);
                            ob3Var3 = a.a();
                            ovc.h(mb3Var);
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        ovc.h(mb3Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    ovc.h(mb3Var);
                    throw th32;
                }
                ovc.h(mb3Var);
            } catch (Exception e3) {
                throw new q47(ob3Var2, sjbVar.c, sjbVar.a.getResponseHeaders(), sjbVar.b, e3);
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
