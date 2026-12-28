package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class b7g implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public b7g(uj0 uj0Var, v69 v69Var, String str) {
        this.a = (byte) 3;
        this.b = v69Var;
        this.c = str;
        Objects.requireNonNull(uj0Var);
        this.d = uj0Var;
    }

    private final Object a() {
        nag nagVar;
        int readInt;
        String str;
        uj0 uj0Var = (uj0) this.b;
        mv2 mv2Var = (mv2) this.c;
        lv2 lv2Var = (lv2) this.d;
        if (!uj0Var.n()) {
            fk0 fk0Var = wlg.h;
            uj0Var.x(2, 4, fk0Var);
            mv2Var.b(fk0Var);
            return null;
        }
        String str2 = lv2Var.b;
        try {
            djg.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (uj0Var.a) {
                nagVar = uj0Var.i;
            }
            if (nagVar == null) {
                uj0Var.g(mv2Var, str2, wlg.h, 107, "Service has been reset to null.", null);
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
                    djg.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((cag) nagVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = djg.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                cag cagVar = (cag) nagVar;
                Parcel X = cagVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = cagVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            fk0 a = wlg.a(readInt, str);
            if (readInt == 0) {
                djg.g("BillingClient", "Successfully consumed purchase.");
                mv2Var.b(a);
                return null;
            }
            uj0Var.g(mv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            uj0Var.g(mv2Var, str2, wlg.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            uj0Var.g(mv2Var, str2, wlg.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7g.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7g.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        nag nagVar;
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
                        nagVar = uj0Var.i;
                    }
                    if (nagVar == null) {
                        return djg.c(107, wlg.h);
                    }
                    return ((cag) nagVar).a0(uj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    fk0 fk0Var = wlg.h;
                    String a = elg.a(e);
                    c = djg.c(5, fk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    fk0 fk0Var2 = wlg.f;
                    String a2 = elg.a(e2);
                    c = djg.c(5, fk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public b7g(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
