package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class nse {
    public static vx6 a(o93 o93Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        u93 u93Var;
        hab habVar = new hab(o93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        g5f.l(parse, "The uri must be set.");
        u93 u93Var2 = new u93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        u93 u93Var3 = u93Var2;
        while (true) {
            try {
                s93 s93Var = new s93(habVar, u93Var3);
                try {
                    b = s61.b(s93Var);
                    u93Var = u93Var2;
                } catch (zn5 e) {
                    e = e;
                }
                try {
                    cg6 cg6Var = new cg6(-1L, u93Var, SystemClock.elapsedRealtime());
                    cg6Var.d = habVar.c;
                    cg6Var.e = habVar.d;
                    cg6Var.g = b.length;
                    dg6 dg6Var = new dg6(cg6Var);
                    bq4 bq4Var = new bq4(b);
                    bq4Var.c = dg6Var;
                    vx6 vx6Var = new vx6(bq4Var);
                    String str2 = nkc.a;
                    try {
                        s93Var.close();
                    } catch (IOException unused) {
                    }
                    return vx6Var;
                } catch (zn5 e2) {
                    e = e2;
                    u93Var2 = u93Var;
                    try {
                        int i2 = e.c;
                        String str3 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str3 = (String) list.get(0);
                        }
                        if (str3 != null) {
                            i++;
                            t93 a = u93Var3.a();
                            a.a = Uri.parse(str3);
                            u93Var3 = a.a();
                            String str4 = nkc.a;
                            try {
                                s93Var.close();
                            } catch (IOException unused2) {
                            }
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        String str5 = nkc.a;
                        try {
                            s93Var.close();
                        } catch (IOException unused3) {
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    String str52 = nkc.a;
                    s93Var.close();
                    throw th32;
                }
            } catch (Exception e3) {
                throw new wx6(u93Var2, habVar.c, habVar.a.getResponseHeaders(), habVar.b, e3);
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
