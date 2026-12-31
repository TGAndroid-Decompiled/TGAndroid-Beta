package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class lig implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lig(oj0 oj0Var, f39 f39Var, String str) {
        this.a = (byte) 3;
        this.b = f39Var;
        this.c = str;
        Objects.requireNonNull(oj0Var);
        this.d = oj0Var;
    }

    private final Object a() {
        wlg wlgVar;
        int readInt;
        String str;
        oj0 oj0Var = (oj0) this.b;
        yt2 yt2Var = (yt2) this.c;
        xt2 xt2Var = (xt2) this.d;
        if (!oj0Var.n()) {
            zj0 zj0Var = exg.h;
            oj0Var.x(2, 4, zj0Var);
            yt2Var.b(zj0Var);
            return null;
        }
        String str2 = xt2Var.b;
        try {
            mug.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (oj0Var.a) {
                wlgVar = oj0Var.i;
            }
            if (wlgVar == null) {
                oj0Var.g(yt2Var, str2, exg.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = oj0Var.n;
            Context context = oj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = oj0Var.n;
                String str3 = oj0Var.c;
                String str4 = oj0Var.d;
                long longValue = oj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    mug.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((llg) wlgVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = mug.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                llg llgVar = (llg) wlgVar;
                Parcel X = llgVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = llgVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            zj0 a = exg.a(readInt, str);
            if (readInt == 0) {
                mug.g("BillingClient", "Successfully consumed purchase.");
                yt2Var.b(a);
                return null;
            }
            oj0Var.g(yt2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            oj0Var.g(yt2Var, str2, exg.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            oj0Var.g(yt2Var, str2, exg.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lig.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lig.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        wlg wlgVar;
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
                oj0 oj0Var = (oj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (oj0Var.a) {
                        wlgVar = oj0Var.i;
                    }
                    if (wlgVar == null) {
                        return mug.c(107, exg.h);
                    }
                    return ((llg) wlgVar).a0(oj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    zj0 zj0Var = exg.h;
                    String a = nwg.a(e);
                    c = mug.c(5, zj0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    zj0 zj0Var2 = exg.f;
                    String a2 = nwg.a(e2);
                    c = mug.c(5, zj0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public lig(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
