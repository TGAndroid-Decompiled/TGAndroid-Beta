package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class coe {
    public static uu6 a(t73 t73Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        z73 z73Var;
        v5b v5bVar = new v5b(t73Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        u0f.l(parse, "The uri must be set.");
        z73 z73Var2 = new z73(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        z73 z73Var3 = z73Var2;
        while (true) {
            try {
                x73 x73Var = new x73(v5bVar, z73Var3);
                try {
                    b = k51.b(x73Var);
                    z73Var = z73Var2;
                } catch (qk5 e) {
                    e = e;
                }
                try {
                    qc6 qc6Var = new qc6(-1L, z73Var, SystemClock.elapsedRealtime());
                    qc6Var.d = v5bVar.c;
                    qc6Var.e = v5bVar.d;
                    qc6Var.g = b.length;
                    rc6 rc6Var = new rc6(qc6Var);
                    ao4 ao4Var = new ao4(b);
                    ao4Var.c = rc6Var;
                    uu6 uu6Var = new uu6(ao4Var);
                    String str2 = egc.a;
                    try {
                        x73Var.close();
                    } catch (IOException unused) {
                    }
                    return uu6Var;
                } catch (qk5 e2) {
                    e = e2;
                    z73Var2 = z73Var;
                    try {
                        int i2 = e.c;
                        String str3 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str3 = (String) list.get(0);
                        }
                        if (str3 != null) {
                            i++;
                            y73 a = z73Var3.a();
                            a.a = Uri.parse(str3);
                            z73Var3 = a.a();
                            String str4 = egc.a;
                            try {
                                x73Var.close();
                            } catch (IOException unused2) {
                            }
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        String str5 = egc.a;
                        try {
                            x73Var.close();
                        } catch (IOException unused3) {
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    String str52 = egc.a;
                    x73Var.close();
                    throw th32;
                }
            } catch (Exception e3) {
                throw new vu6(z73Var2, v5bVar.c, v5bVar.a.getResponseHeaders(), v5bVar.b, e3);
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
