package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class ewd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ewd(qk0 qk0Var, ze9 ze9Var, String str) {
        this.a = (byte) 3;
        this.b = ze9Var;
        this.c = str;
        Objects.requireNonNull(qk0Var);
        this.d = qk0Var;
    }

    private final Object a() {
        qzd qzdVar;
        int readInt;
        String str;
        qk0 qk0Var = (qk0) this.b;
        ky2 ky2Var = (ky2) this.c;
        jy2 jy2Var = (jy2) this.d;
        if (!qk0Var.n()) {
            bl0 bl0Var = zae.h;
            qk0Var.x(2, 4, bl0Var);
            ky2Var.d(bl0Var);
            return null;
        }
        String str2 = jy2Var.a;
        try {
            f8e.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (qk0Var.a) {
                qzdVar = qk0Var.i;
            }
            if (qzdVar == null) {
                qk0Var.g(ky2Var, str2, zae.h, 107, "Service has been reset to null.", null);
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
                    f8e.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((fzd) qzdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = f8e.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                fzd fzdVar = (fzd) qzdVar;
                Parcel X = fzdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = fzdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            bl0 a = zae.a(readInt, str);
            if (readInt == 0) {
                f8e.g("BillingClient", "Successfully consumed purchase.");
                ky2Var.d(a);
                return null;
            }
            qk0Var.g(ky2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            qk0Var.g(ky2Var, str2, zae.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            qk0Var.g(ky2Var, str2, zae.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        qzd qzdVar;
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
                        qzdVar = qk0Var.i;
                    }
                    if (qzdVar == null) {
                        return f8e.c(107, zae.h);
                    }
                    return ((fzd) qzdVar).a0(qk0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    bl0 bl0Var = zae.h;
                    String a = hae.a(e);
                    c = f8e.c(5, bl0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    bl0 bl0Var2 = zae.f;
                    String a2 = hae.a(e2);
                    c = f8e.c(5, bl0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public ewd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
