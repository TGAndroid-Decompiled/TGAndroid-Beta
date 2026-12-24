package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class nxd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nxd(qk0 qk0Var, yf9 yf9Var, String str) {
        this.a = (byte) 3;
        this.b = yf9Var;
        this.c = str;
        Objects.requireNonNull(qk0Var);
        this.d = qk0Var;
    }

    private final Object a() {
        z0e z0eVar;
        int readInt;
        String str;
        qk0 qk0Var = (qk0) this.b;
        my2 my2Var = (my2) this.c;
        ly2 ly2Var = (ly2) this.d;
        if (!qk0Var.n()) {
            bl0 bl0Var = hce.h;
            qk0Var.x(2, 4, bl0Var);
            my2Var.d(bl0Var);
            return null;
        }
        String str2 = ly2Var.a;
        try {
            o9e.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (qk0Var.a) {
                z0eVar = qk0Var.i;
            }
            if (z0eVar == null) {
                qk0Var.g(my2Var, str2, hce.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = qk0Var.n;
            Context context = qk0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = qk0Var.n;
                String str3 = qk0Var.c;
                String str4 = qk0Var.d;
                long longValue = qk0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    o9e.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((o0e) z0eVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = o9e.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                o0e o0eVar = (o0e) z0eVar;
                Parcel X = o0eVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = o0eVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            bl0 a = hce.a(readInt, str);
            if (readInt == 0) {
                o9e.g("BillingClient", "Successfully consumed purchase.");
                my2Var.d(a);
                return null;
            }
            qk0Var.g(my2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            qk0Var.g(my2Var, str2, hce.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            qk0Var.g(my2Var, str2, hce.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        z0e z0eVar;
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
                qk0 qk0Var = (qk0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (qk0Var.a) {
                        z0eVar = qk0Var.i;
                    }
                    if (z0eVar == null) {
                        return o9e.c(107, hce.h);
                    }
                    return ((o0e) z0eVar).a0(qk0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    bl0 bl0Var = hce.h;
                    String a = pbe.a(e);
                    c = o9e.c(5, bl0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    bl0 bl0Var2 = hce.f;
                    String a2 = pbe.a(e2);
                    c = o9e.c(5, bl0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public nxd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
