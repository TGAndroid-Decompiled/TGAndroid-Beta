package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class qcd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qcd(vi0 vi0Var, v09 v09Var, String str) {
        this.a = (byte) 3;
        this.b = v09Var;
        this.c = str;
        Objects.requireNonNull(vi0Var);
        this.d = vi0Var;
    }

    private final Object a() {
        ggd ggdVar;
        int readInt;
        String str;
        vi0 vi0Var = (vi0) this.b;
        su2 su2Var = (su2) this.c;
        ru2 ru2Var = (ru2) this.d;
        if (!vi0Var.n()) {
            gj0 gj0Var = qrd.h;
            vi0Var.x(2, 4, gj0Var);
            su2Var.d(gj0Var);
            return null;
        }
        String str2 = ru2Var.a;
        try {
            xod.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (vi0Var.a) {
                ggdVar = vi0Var.i;
            }
            if (ggdVar == null) {
                vi0Var.g(su2Var, str2, qrd.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = vi0Var.n;
            Context context = vi0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = vi0Var.n;
                String str3 = vi0Var.c;
                String str4 = vi0Var.d;
                long longValue = vi0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    xod.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((vfd) ggdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = xod.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                vfd vfdVar = (vfd) ggdVar;
                Parcel X = vfdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = vfdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            gj0 a = qrd.a(readInt, str);
            if (readInt == 0) {
                xod.g("BillingClient", "Successfully consumed purchase.");
                su2Var.d(a);
                return null;
            }
            vi0Var.g(su2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            vi0Var.g(su2Var, str2, qrd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            vi0Var.g(su2Var, str2, qrd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qcd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qcd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        ggd ggdVar;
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
                vi0 vi0Var = (vi0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (vi0Var.a) {
                        ggdVar = vi0Var.i;
                    }
                    if (ggdVar == null) {
                        return xod.c(107, qrd.h);
                    }
                    return ((vfd) ggdVar).a0(vi0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    gj0 gj0Var = qrd.h;
                    String a = yqd.a(e);
                    c = xod.c(5, gj0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    gj0 gj0Var2 = qrd.f;
                    String a2 = yqd.a(e2);
                    c = xod.c(5, gj0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public qcd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
