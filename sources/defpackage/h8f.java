package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class h8f {
    public static b67 a(mc3 mc3Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        sc3 sc3Var;
        qlb qlbVar = new qlb(mc3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        alf.l(parse, "The uri must be set.");
        sc3 sc3Var2 = new sc3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        sc3 sc3Var3 = sc3Var2;
        while (true) {
            try {
                qc3 qc3Var = new qc3(qlbVar, sc3Var3);
                try {
                    b = m81.b(qc3Var);
                    sc3Var = sc3Var2;
                } catch (yu5 e) {
                    e = e;
                }
                try {
                    qn6 qn6Var = new qn6(-1L, sc3Var, SystemClock.elapsedRealtime());
                    qn6Var.d = qlbVar.c;
                    qn6Var.e = qlbVar.d;
                    qn6Var.g = b.length;
                    rn6 rn6Var = new rn6(qn6Var);
                    ct4 ct4Var = new ct4(b, (byte) 10);
                    ct4Var.c = rn6Var;
                    b67 b67Var = new b67(ct4Var);
                    ayc.h(qc3Var);
                    return b67Var;
                } catch (yu5 e2) {
                    e = e2;
                    sc3Var2 = sc3Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 != null) {
                            i++;
                            rc3 a = sc3Var3.a();
                            a.a = Uri.parse(str2);
                            sc3Var3 = a.a();
                            ayc.h(qc3Var);
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        ayc.h(qc3Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    ayc.h(qc3Var);
                    throw th32;
                }
                ayc.h(qc3Var);
            } catch (Exception e3) {
                throw new c67(sc3Var2, qlbVar.c, qlbVar.a.getResponseHeaders(), qlbVar.b, e3);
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
