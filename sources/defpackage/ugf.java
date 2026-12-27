package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class ugf implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ugf(nk0 nk0Var, vf9 vf9Var, String str) {
        this.a = (byte) 3;
        this.b = vf9Var;
        this.c = str;
        Objects.requireNonNull(nk0Var);
        this.d = nk0Var;
    }

    private final Object a() {
        gkf gkfVar;
        int readInt;
        String str;
        nk0 nk0Var = (nk0) this.b;
        ey2 ey2Var = (ey2) this.c;
        dy2 dy2Var = (dy2) this.d;
        if (!nk0Var.n()) {
            yk0 yk0Var = pvf.h;
            nk0Var.x(2, 4, yk0Var);
            ey2Var.e(yk0Var);
            return null;
        }
        String str2 = dy2Var.b;
        try {
            vsf.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (nk0Var.a) {
                gkfVar = nk0Var.i;
            }
            if (gkfVar == null) {
                nk0Var.g(ey2Var, str2, pvf.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = nk0Var.n;
            Context context = nk0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = nk0Var.n;
                String str3 = nk0Var.c;
                String str4 = nk0Var.d;
                long longValue = nk0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    vsf.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((vjf) gkfVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = vsf.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                vjf vjfVar = (vjf) gkfVar;
                Parcel X = vjfVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = vjfVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            yk0 a = pvf.a(readInt, str);
            if (readInt == 0) {
                vsf.g("BillingClient", "Successfully consumed purchase.");
                ey2Var.e(a);
                return null;
            }
            nk0Var.g(ey2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            nk0Var.g(ey2Var, str2, pvf.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            nk0Var.g(ey2Var, str2, pvf.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugf.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugf.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        gkf gkfVar;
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
                nk0 nk0Var = (nk0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (nk0Var.a) {
                        gkfVar = nk0Var.i;
                    }
                    if (gkfVar == null) {
                        return vsf.c(107, pvf.h);
                    }
                    return ((vjf) gkfVar).a0(nk0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    yk0 yk0Var = pvf.h;
                    String a = xuf.a(e);
                    c = vsf.c(5, yk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    yk0 yk0Var2 = pvf.f;
                    String a2 = xuf.a(e2);
                    c = vsf.c(5, yk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public ugf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
