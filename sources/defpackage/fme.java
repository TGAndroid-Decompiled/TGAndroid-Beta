package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class fme {
    public static st6 a(q73 q73Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        w73 w73Var;
        p4b p4bVar = new p4b(q73Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        yye.l(parse, "The uri must be set.");
        w73 w73Var2 = new w73(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        w73 w73Var3 = w73Var2;
        while (true) {
            try {
                u73 u73Var = new u73(p4bVar, w73Var3);
                try {
                    b = k51.b(u73Var);
                    w73Var = w73Var2;
                } catch (mj5 e) {
                    e = e;
                }
                try {
                    mb6 mb6Var = new mb6(-1L, w73Var, SystemClock.elapsedRealtime());
                    mb6Var.d = p4bVar.c;
                    mb6Var.e = p4bVar.d;
                    mb6Var.g = b.length;
                    nb6 nb6Var = new nb6(mb6Var);
                    vn4 vn4Var = new vn4(b);
                    vn4Var.c = nb6Var;
                    st6 st6Var = new st6(vn4Var);
                    String str2 = xec.a;
                    try {
                        u73Var.close();
                    } catch (IOException unused) {
                    }
                    return st6Var;
                } catch (mj5 e2) {
                    e = e2;
                    w73Var2 = w73Var;
                    try {
                        int i2 = e.c;
                        String str3 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str3 = (String) list.get(0);
                        }
                        if (str3 != null) {
                            i++;
                            v73 a = w73Var3.a();
                            a.a = Uri.parse(str3);
                            w73Var3 = a.a();
                            String str4 = xec.a;
                            try {
                                u73Var.close();
                            } catch (IOException unused2) {
                            }
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        String str5 = xec.a;
                        try {
                            u73Var.close();
                        } catch (IOException unused3) {
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    String str52 = xec.a;
                    u73Var.close();
                    throw th32;
                }
            } catch (Exception e3) {
                throw new tt6(w73Var2, p4bVar.c, p4bVar.a.getResponseHeaders(), p4bVar.b, e3);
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
