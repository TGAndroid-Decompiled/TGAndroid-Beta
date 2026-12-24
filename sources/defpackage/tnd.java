package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class tnd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tnd(ej0 ej0Var, i99 i99Var, String str) {
        this.a = (byte) 3;
        this.b = i99Var;
        this.c = str;
        Objects.requireNonNull(ej0Var);
        this.d = ej0Var;
    }

    private final Object a() {
        jrd jrdVar;
        int readInt;
        String str;
        ej0 ej0Var = (ej0) this.b;
        bw2 bw2Var = (bw2) this.c;
        aw2 aw2Var = (aw2) this.d;
        if (!ej0Var.n()) {
            pj0 pj0Var = w2e.h;
            ej0Var.x(2, 4, pj0Var);
            bw2Var.d(pj0Var);
            return null;
        }
        String str2 = aw2Var.a;
        try {
            d0e.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (ej0Var.a) {
                jrdVar = ej0Var.i;
            }
            if (jrdVar == null) {
                ej0Var.g(bw2Var, str2, w2e.h, 107, "Service has been reset to null.", null);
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
                    d0e.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((yqd) jrdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = d0e.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                yqd yqdVar = (yqd) jrdVar;
                Parcel X = yqdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = yqdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            pj0 a = w2e.a(readInt, str);
            if (readInt == 0) {
                d0e.g("BillingClient", "Successfully consumed purchase.");
                bw2Var.d(a);
                return null;
            }
            ej0Var.g(bw2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            ej0Var.g(bw2Var, str2, w2e.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            ej0Var.g(bw2Var, str2, w2e.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tnd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tnd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        jrd jrdVar;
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
                        jrdVar = ej0Var.i;
                    }
                    if (jrdVar == null) {
                        return d0e.c(107, w2e.h);
                    }
                    return ((yqd) jrdVar).a0(ej0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    pj0 pj0Var = w2e.h;
                    String a = e2e.a(e);
                    c = d0e.c(5, pj0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    pj0 pj0Var2 = w2e.f;
                    String a2 = e2e.a(e2);
                    c = d0e.c(5, pj0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public tnd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
