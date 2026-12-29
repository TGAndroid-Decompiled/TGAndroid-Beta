package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class vag implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vag(uj0 uj0Var, o89 o89Var, String str) {
        this.a = (byte) 3;
        this.b = o89Var;
        this.c = str;
        Objects.requireNonNull(uj0Var);
        this.d = uj0Var;
    }

    private final Object a() {
        heg hegVar;
        int readInt;
        String str;
        uj0 uj0Var = (uj0) this.b;
        nv2 nv2Var = (nv2) this.c;
        mv2 mv2Var = (mv2) this.d;
        if (!uj0Var.n()) {
            fk0 fk0Var = qpg.h;
            uj0Var.x(2, 4, fk0Var);
            nv2Var.b(fk0Var);
            return null;
        }
        String str2 = mv2Var.b;
        try {
            xmg.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (uj0Var.a) {
                hegVar = uj0Var.i;
            }
            if (hegVar == null) {
                uj0Var.g(nv2Var, str2, qpg.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = uj0Var.n;
            Context context = uj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = uj0Var.n;
                String str3 = uj0Var.c;
                String str4 = uj0Var.d;
                long longValue = uj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    xmg.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((wdg) hegVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = xmg.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                wdg wdgVar = (wdg) hegVar;
                Parcel X = wdgVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = wdgVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            fk0 a = qpg.a(readInt, str);
            if (readInt == 0) {
                xmg.g("BillingClient", "Successfully consumed purchase.");
                nv2Var.b(a);
                return null;
            }
            uj0Var.g(nv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            uj0Var.g(nv2Var, str2, qpg.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            uj0Var.g(nv2Var, str2, qpg.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vag.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vag.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        heg hegVar;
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
                uj0 uj0Var = (uj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (uj0Var.a) {
                        hegVar = uj0Var.i;
                    }
                    if (hegVar == null) {
                        return xmg.c(107, qpg.h);
                    }
                    return ((wdg) hegVar).a0(uj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    fk0 fk0Var = qpg.h;
                    String a = yog.a(e);
                    c = xmg.c(5, fk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    fk0 fk0Var2 = qpg.f;
                    String a2 = yog.a(e2);
                    c = xmg.c(5, fk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public vag(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
