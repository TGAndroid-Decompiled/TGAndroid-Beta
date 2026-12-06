package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class thd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public thd(yi0 yi0Var, j59 j59Var, String str) {
        this.a = (byte) 3;
        this.b = j59Var;
        this.c = str;
        Objects.requireNonNull(yi0Var);
        this.d = yi0Var;
    }

    private final Object a() {
        jld jldVar;
        int readInt;
        String str;
        yi0 yi0Var = (yi0) this.b;
        nv2 nv2Var = (nv2) this.c;
        mv2 mv2Var = (mv2) this.d;
        if (!yi0Var.n()) {
            kj0 kj0Var = uwd.h;
            yi0Var.y(2, 4, kj0Var);
            nv2Var.e(kj0Var);
            return null;
        }
        String str2 = mv2Var.a;
        try {
            bud.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (yi0Var.a) {
                jldVar = yi0Var.i;
            }
            if (jldVar == null) {
                yi0Var.g(nv2Var, str2, uwd.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = yi0Var.n;
            Context context = yi0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = yi0Var.n;
                String str3 = yi0Var.c;
                String str4 = yi0Var.d;
                long longValue = yi0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    bud.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((ykd) jldVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = bud.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                ykd ykdVar = (ykd) jldVar;
                Parcel X = ykdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = ykdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            kj0 a = uwd.a(readInt, str);
            if (readInt == 0) {
                bud.g("BillingClient", "Successfully consumed purchase.");
                nv2Var.e(a);
                return null;
            }
            yi0Var.g(nv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            yi0Var.g(nv2Var, str2, uwd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            yi0Var.g(nv2Var, str2, uwd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.thd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.thd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        jld jldVar;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((SharedPreferences) this.b).getBoolean((String) this.c, ((Boolean) this.d).booleanValue()));
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return Integer.valueOf(((SharedPreferences) this.b).getInt((String) this.c, ((Integer) this.d).intValue()));
            case 5:
                return Long.valueOf(((SharedPreferences) this.b).getLong((String) this.c, ((Long) this.d).longValue()));
            case 6:
                return ((SharedPreferences) this.b).getString((String) this.c, (String) this.d);
            default:
                yi0 yi0Var = (yi0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (yi0Var.a) {
                        jldVar = yi0Var.i;
                    }
                    if (jldVar == null) {
                        return bud.c(uwd.h, 107);
                    }
                    return ((ykd) jldVar).a0(yi0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    kj0 kj0Var = uwd.h;
                    String a = cwd.a(e);
                    c = bud.c(kj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    kj0 kj0Var2 = uwd.f;
                    String a2 = cwd.a(e2);
                    c = bud.c(kj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public thd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
