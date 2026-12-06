package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class cse {
    public static cx6 a(l93 l93Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        r93 r93Var;
        q9b q9bVar = new q9b(l93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        u4f.l(parse, "The uri must be set.");
        r93 r93Var2 = new r93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        r93 r93Var3 = r93Var2;
        while (true) {
            try {
                p93 p93Var = new p93(q9bVar, r93Var3);
                try {
                    try {
                        b = n61.b(p93Var);
                        r93Var = r93Var2;
                    } catch (wm5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ye6 ye6Var = new ye6(-1L, r93Var, SystemClock.elapsedRealtime());
                    ye6Var.d = q9bVar.c;
                    ye6Var.e = q9bVar.d;
                    ye6Var.g = b.length;
                    ze6 ze6Var = new ze6(ye6Var);
                    xp4 xp4Var = new xp4(b);
                    xp4Var.c = ze6Var;
                    cx6 cx6Var = new cx6(xp4Var);
                    String str2 = dkc.a;
                    try {
                        p93Var.close();
                    } catch (IOException unused) {
                    }
                    return cx6Var;
                } catch (wm5 e2) {
                    e = e2;
                    r93Var2 = r93Var;
                    int i2 = e.c;
                    String str3 = null;
                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str3 = (String) list.get(0);
                    }
                    if (str3 != null) {
                        i++;
                        q93 a = r93Var3.a();
                        a.a = Uri.parse(str3);
                        r93Var3 = a.a();
                        String str4 = dkc.a;
                        try {
                            p93Var.close();
                        } catch (IOException unused2) {
                        }
                    } else {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    String str5 = dkc.a;
                    try {
                        p93Var.close();
                    } catch (IOException unused3) {
                    }
                    throw th3;
                }
            } catch (Exception e3) {
                throw new dx6(r93Var2, q9bVar.c, q9bVar.a.getResponseHeaders(), q9bVar.b, e3);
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
