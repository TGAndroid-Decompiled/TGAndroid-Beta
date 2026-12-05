package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class nhd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nhd(ti0 ti0Var, a59 a59Var, String str) {
        this.a = (byte) 3;
        this.b = a59Var;
        this.c = str;
        Objects.requireNonNull(ti0Var);
        this.d = ti0Var;
    }

    private final Object a() {
        eld eldVar;
        int readInt;
        String str;
        ti0 ti0Var = (ti0) this.b;
        jv2 jv2Var = (jv2) this.c;
        iv2 iv2Var = (iv2) this.d;
        if (!ti0Var.n()) {
            fj0 fj0Var = pwd.h;
            ti0Var.y(2, 4, fj0Var);
            jv2Var.d(fj0Var);
            return null;
        }
        String str2 = iv2Var.a;
        try {
            wtd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (ti0Var.a) {
                eldVar = ti0Var.i;
            }
            if (eldVar == null) {
                ti0Var.g(jv2Var, str2, pwd.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = ti0Var.n;
            Context context = ti0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = ti0Var.n;
                String str3 = ti0Var.c;
                String str4 = ti0Var.d;
                long longValue = ti0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    wtd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((tkd) eldVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = wtd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                tkd tkdVar = (tkd) eldVar;
                Parcel X = tkdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = tkdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            fj0 a = pwd.a(readInt, str);
            if (readInt == 0) {
                wtd.g("BillingClient", "Successfully consumed purchase.");
                jv2Var.d(a);
                return null;
            }
            ti0Var.g(jv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            ti0Var.g(jv2Var, str2, pwd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            ti0Var.g(jv2Var, str2, pwd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        eld eldVar;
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
                ti0 ti0Var = (ti0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (ti0Var.a) {
                        eldVar = ti0Var.i;
                    }
                    if (eldVar == null) {
                        return wtd.c(pwd.h, 107);
                    }
                    return ((tkd) eldVar).a0(ti0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    fj0 fj0Var = pwd.h;
                    String a = xvd.a(e);
                    c = wtd.c(fj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    fj0 fj0Var2 = pwd.f;
                    String a2 = xvd.a(e2);
                    c = wtd.c(fj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public nhd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
