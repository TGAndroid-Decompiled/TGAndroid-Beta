package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class uue {
    public static ty6 a(ca3 ca3Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        ia3 ia3Var;
        xbb xbbVar = new xbb(ca3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        k7f.l(parse, "The uri must be set.");
        ia3 ia3Var2 = new ia3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        ia3 ia3Var3 = ia3Var2;
        while (true) {
            try {
                ga3 ga3Var = new ga3(xbbVar, ia3Var3);
                try {
                    try {
                        b = v61.b(ga3Var);
                        ia3Var = ia3Var2;
                    } catch (wo5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ah6 ah6Var = new ah6(-1L, ia3Var, SystemClock.elapsedRealtime());
                    ah6Var.d = xbbVar.c;
                    ah6Var.e = xbbVar.d;
                    ah6Var.g = b.length;
                    bh6 bh6Var = new bh6(ah6Var);
                    qq4 qq4Var = new qq4(b);
                    qq4Var.c = bh6Var;
                    ty6 ty6Var = new ty6(qq4Var);
                    String str2 = nmc.a;
                    try {
                        ga3Var.close();
                    } catch (IOException unused) {
                    }
                    return ty6Var;
                } catch (wo5 e2) {
                    e = e2;
                    ia3Var2 = ia3Var;
                    int i2 = e.c;
                    String str3 = null;
                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str3 = (String) list.get(0);
                    }
                    if (str3 != null) {
                        i++;
                        ha3 a = ia3Var3.a();
                        a.a = Uri.parse(str3);
                        ia3Var3 = a.a();
                        String str4 = nmc.a;
                        try {
                            ga3Var.close();
                        } catch (IOException unused2) {
                        }
                    } else {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    String str5 = nmc.a;
                    try {
                        ga3Var.close();
                    } catch (IOException unused3) {
                    }
                    throw th3;
                }
            } catch (Exception e3) {
                throw new uy6(ia3Var2, xbbVar.c, xbbVar.a.getResponseHeaders(), xbbVar.b, e3);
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
