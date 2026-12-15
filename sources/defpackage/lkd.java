package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class lkd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lkd(ej0 ej0Var, o79 o79Var, String str) {
        this.a = (byte) 3;
        this.b = o79Var;
        this.c = str;
        Objects.requireNonNull(ej0Var);
        this.d = ej0Var;
    }

    private final Object a() {
        bod bodVar;
        int readInt;
        String str;
        ej0 ej0Var = (ej0) this.b;
        dw2 dw2Var = (dw2) this.c;
        cw2 cw2Var = (cw2) this.d;
        if (!ej0Var.n()) {
            qj0 qj0Var = mzd.h;
            ej0Var.y(2, 4, qj0Var);
            dw2Var.d(qj0Var);
            return null;
        }
        String str2 = cw2Var.a;
        try {
            swd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (ej0Var.a) {
                bodVar = ej0Var.i;
            }
            if (bodVar == null) {
                ej0Var.g(dw2Var, str2, mzd.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = ej0Var.n;
            Context context = ej0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = ej0Var.n;
                String str3 = ej0Var.c;
                String str4 = ej0Var.d;
                long longValue = ej0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    swd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((qnd) bodVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = swd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                qnd qndVar = (qnd) bodVar;
                Parcel X = qndVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = qndVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            qj0 a = mzd.a(readInt, str);
            if (readInt == 0) {
                swd.g("BillingClient", "Successfully consumed purchase.");
                dw2Var.d(a);
                return null;
            }
            ej0Var.g(dw2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            ej0Var.g(dw2Var, str2, mzd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            ej0Var.g(dw2Var, str2, mzd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lkd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lkd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        bod bodVar;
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
                ej0 ej0Var = (ej0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (ej0Var.a) {
                        bodVar = ej0Var.i;
                    }
                    if (bodVar == null) {
                        return swd.c(mzd.h, 107);
                    }
                    return ((qnd) bodVar).a0(ej0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    qj0 qj0Var = mzd.h;
                    String a = uyd.a(e);
                    c = swd.c(qj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    qj0 qj0Var2 = mzd.f;
                    String a2 = uyd.a(e2);
                    c = swd.c(qj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public lkd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
