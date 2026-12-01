package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class afd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public afd(fi0 fi0Var, a39 a39Var, String str) {
        this.a = (byte) 3;
        this.b = a39Var;
        this.c = str;
        Objects.requireNonNull(fi0Var);
        this.d = fi0Var;
    }

    private final Object a() {
        qid qidVar;
        int readInt;
        String str;
        fi0 fi0Var = (fi0) this.b;
        qu2 qu2Var = (qu2) this.c;
        pu2 pu2Var = (pu2) this.d;
        if (!fi0Var.n()) {
            ri0 ri0Var = bud.h;
            fi0Var.y(2, 4, ri0Var);
            qu2Var.d(ri0Var);
            return null;
        }
        String str2 = pu2Var.a;
        try {
            hrd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (fi0Var.a) {
                qidVar = fi0Var.i;
            }
            if (qidVar == null) {
                fi0Var.g(qu2Var, str2, bud.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = fi0Var.n;
            Context context = fi0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = fi0Var.n;
                String str3 = fi0Var.c;
                String str4 = fi0Var.d;
                long longValue = fi0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    hrd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((fid) qidVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = hrd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                fid fidVar = (fid) qidVar;
                Parcel X = fidVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = fidVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            ri0 a = bud.a(readInt, str);
            if (readInt == 0) {
                hrd.g("BillingClient", "Successfully consumed purchase.");
                qu2Var.d(a);
                return null;
            }
            fi0Var.g(qu2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            fi0Var.g(qu2Var, str2, bud.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            fi0Var.g(qu2Var, str2, bud.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.afd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.afd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        qid qidVar;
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
                fi0 fi0Var = (fi0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (fi0Var.a) {
                        qidVar = fi0Var.i;
                    }
                    if (qidVar == null) {
                        return hrd.c(bud.h, 107);
                    }
                    return ((fid) qidVar).a0(fi0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    ri0 ri0Var = bud.h;
                    String a = jtd.a(e);
                    c = hrd.c(ri0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    ri0 ri0Var2 = bud.f;
                    String a2 = jtd.a(e2);
                    c = hrd.c(ri0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public afd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
