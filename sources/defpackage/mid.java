package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class mid implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mid(dj0 dj0Var, r69 r69Var, String str) {
        this.a = (byte) 3;
        this.b = r69Var;
        this.c = str;
        Objects.requireNonNull(dj0Var);
        this.d = dj0Var;
    }

    private final Object a() {
        cmd cmdVar;
        int readInt;
        String str;
        dj0 dj0Var = (dj0) this.b;
        tv2 tv2Var = (tv2) this.c;
        sv2 sv2Var = (sv2) this.d;
        if (!dj0Var.n()) {
            pj0 pj0Var = nxd.h;
            dj0Var.y(2, 4, pj0Var);
            tv2Var.e(pj0Var);
            return null;
        }
        String str2 = sv2Var.b;
        try {
            tud.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (dj0Var.a) {
                cmdVar = dj0Var.i;
            }
            if (cmdVar == null) {
                dj0Var.g(tv2Var, str2, nxd.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = dj0Var.n;
            Context context = dj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = dj0Var.n;
                String str3 = dj0Var.c;
                String str4 = dj0Var.d;
                long longValue = dj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    tud.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((rld) cmdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = tud.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                rld rldVar = (rld) cmdVar;
                Parcel X = rldVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = rldVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            pj0 a = nxd.a(readInt, str);
            if (readInt == 0) {
                tud.g("BillingClient", "Successfully consumed purchase.");
                tv2Var.e(a);
                return null;
            }
            dj0Var.g(tv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            dj0Var.g(tv2Var, str2, nxd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            dj0Var.g(tv2Var, str2, nxd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mid.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mid.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        cmd cmdVar;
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
                dj0 dj0Var = (dj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (dj0Var.a) {
                        cmdVar = dj0Var.i;
                    }
                    if (cmdVar == null) {
                        return tud.c(nxd.h, 107);
                    }
                    return ((rld) cmdVar).a0(dj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    pj0 pj0Var = nxd.h;
                    String a = vwd.a(e);
                    c = tud.c(pj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    pj0 pj0Var2 = nxd.f;
                    String a2 = vwd.a(e2);
                    c = tud.c(pj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public mid(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
