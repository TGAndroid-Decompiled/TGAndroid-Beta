package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class fpe {
    public static rv6 a(n83 n83Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        t83 t83Var;
        x6b x6bVar = new x6b(n83Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        u1f.l(parse, "The uri must be set.");
        t83 t83Var2 = new t83(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        t83 t83Var3 = t83Var2;
        while (true) {
            try {
                r83 r83Var = new r83(x6bVar, t83Var3);
                try {
                    b = v51.b(r83Var);
                    t83Var = t83Var2;
                } catch (nl5 e) {
                    e = e;
                }
                try {
                    nd6 nd6Var = new nd6(-1L, t83Var, SystemClock.elapsedRealtime());
                    nd6Var.d = x6bVar.c;
                    nd6Var.e = x6bVar.d;
                    nd6Var.g = b.length;
                    od6 od6Var = new od6(nd6Var);
                    jl4 jl4Var = new jl4(b);
                    jl4Var.c = od6Var;
                    rv6 rv6Var = new rv6(jl4Var);
                    String str2 = ghc.a;
                    try {
                        r83Var.close();
                    } catch (IOException unused) {
                    }
                    return rv6Var;
                } catch (nl5 e2) {
                    e = e2;
                    t83Var2 = t83Var;
                    try {
                        int i2 = e.c;
                        String str3 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str3 = (String) list.get(0);
                        }
                        if (str3 != null) {
                            i++;
                            s83 a = t83Var3.a();
                            a.a = Uri.parse(str3);
                            t83Var3 = a.a();
                            String str4 = ghc.a;
                            try {
                                r83Var.close();
                            } catch (IOException unused2) {
                            }
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        String str5 = ghc.a;
                        try {
                            r83Var.close();
                        } catch (IOException unused3) {
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    String str52 = ghc.a;
                    r83Var.close();
                    throw th32;
                }
            } catch (Exception e3) {
                throw new sv6(t83Var2, x6bVar.c, x6bVar.a.getResponseHeaders(), x6bVar.b, e3);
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
