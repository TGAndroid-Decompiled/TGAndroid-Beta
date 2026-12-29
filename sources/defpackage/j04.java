package defpackage;

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class j04 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public j04(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        switch (this.a) {
            case 0:
                nm.h3(new ex2((k04) this.b, (String) this.c, tLObject, (byte) 19));
                return;
            case 1:
                tg tgVar = (tg) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                if (tL_error != null) {
                    str = tL_error.text;
                    i = tL_error.code;
                } else {
                    str = null;
                    i = 0;
                }
                boolean d = mob.d(psb.boolTrue, tLObject);
                int i2 = -3;
                if (str == null) {
                    if (d) {
                        i2 = -1;
                    }
                } else if (str.equals("ACCESS_DENIED")) {
                    i2 = -2;
                } else {
                    if (i == 420) {
                        try {
                            i2 = Math.max(0, Integer.parseInt(str.substring(str.lastIndexOf(95) + 1)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i < 0 || i >= 500 || str.contains("TIMEOUT") || str.equals("ENGINE_SWITCHED") || str.equals("TL_VERIFICATION_ERROR")) {
                        i2 = -4;
                    }
                }
                ve4.e.postRunnable(new qm7(tgVar, i2, arrayList, (byte) 25), 0L);
                return;
            case 2:
                nm.h3(new c04((dj4) this.b, (ze) this.c, (byte) 29));
                return;
            case 3:
                nm.h3(new nj4((ik4) this.b, (ze) this.c, (byte) 3));
                return;
            case 4:
                nm.h3(new oj4((ck4) this.b, tL_error, (bk4) this.c, (byte) 2));
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) this.b;
                filtersSetupActivity.getClass();
                nm.h3(new nj4(filtersSetupActivity, (p6e) this.c, (byte) 7));
                return;
            case 6:
                nm.h3(new qp1((js4) this.b, tL_error, tLObject, (ubf) this.c, false, (byte) 18));
                return;
            case 7:
                nm.h3(new nj4((js4) this.b, (Pair) this.c, (byte) 17));
                return;
            case 8:
                nm.h3(new oj4((cz4) this.b, tLObject, (mk7) this.c));
                return;
            case 9:
                nm.h3(new oj4((a45) this.b, (String) this.c, tLObject, (byte) 11));
                return;
            case 10:
                nm.h3(new me5((zf5) this.b, tL_error, tLObject, (String) this.c, (byte) 2));
                return;
            case 11:
                ak5 ak5Var = (ak5) this.b;
                if (Objects.equals(ak5Var.a.e, (String) this.c)) {
                    nm.h3(new va5(ak5Var, tLObject, (byte) 9));
                    return;
                }
                return;
            case 12:
                nm.h3(new me5((ik5) this.b, tL_error, tLObject, (utd) this.c, (byte) 5));
                return;
            case 13:
                bz5 bz5Var = (bz5) this.b;
                String str2 = (String) this.c;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        gdc gdcVar = (gdc) vector.objects.get(0);
                        if (gdcVar instanceof hdc) {
                            nm.h3(new oj4(bz5Var, (hdc) gdcVar, str2, (byte) 29));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                String str3 = LaunchActivity.I1;
                nm.h3(new me5((ze) this.b, tLObject, (v8) this.c, tL_error, (byte) 8));
                return;
            case 15:
                String str4 = LaunchActivity.I1;
                nm.h3(new hz5((LaunchActivity) this.b, tLObject, (xle) this.c, (byte) 6));
                return;
            case 16:
                nm.h3(new me5((jc6) this.b, (o2c) this.c, tL_error, tLObject, (byte) 10));
                return;
            case 17:
                nm.h3(new hz5((dd6) this.b, tLObject, (String) this.c, (byte) 15));
                return;
            case 18:
                nm.h3(new hz5((bd6) this.b, tLObject, (k2d) this.c, (byte) 18));
                return;
            case 19:
                nm.h3(new me5((bd6) this.b, tLObject, (HashSet) this.c, tL_error));
                return;
            case 20:
                kp6 kp6Var = (kp6) this.b;
                Bundle bundle = (Bundle) this.c;
                if (tLObject != null && !(((l8d) tLObject).type instanceof q8d)) {
                    nm.h3(new hz5(kp6Var, bundle, tLObject, (byte) 27));
                    return;
                } else {
                    nm.h3(new am6(kp6Var, (byte) 2));
                    return;
                }
            case 21:
                nm.h3(new me5((pn6) this.b, tLObject, (String) this.c, tL_error));
                return;
            case 22:
                nm.h3(new un6((po6) this.b, tL_error, (smd) this.c, (byte) 2));
                return;
            case 23:
                nm.h3(new un6((jp6) this.b, tLObject, (HashMap) this.c, (byte) 7));
                return;
            case 24:
                nm.h3(new me5((jp6) this.b, tL_error, tLObject, (String) this.c, (byte) 21));
                return;
            case 25:
                ds6 ds6Var = (ds6) this.b;
                bs6 bs6Var = (bs6) this.c;
                synchronized (ds6Var) {
                    if (tLObject instanceof Vector) {
                        ds6Var.a(((Vector) tLObject).objects);
                    } else {
                        ds6Var.k = false;
                    }
                    ds6Var.h(bs6Var);
                }
                return;
            case 26:
                zz6 zz6Var = (zz6) this.b;
                i5e i5eVar = (i5e) this.c;
                if (tL_error != null && rh4.r(tL_error.text)) {
                    zz6Var.getFileRefController().u(new Object[]{i5eVar}, "gif");
                    return;
                }
                return;
            case 27:
                nm.h3(new un6((zz6) this.b, tLObject, (TLRPC.Document) this.c, (byte) 13));
                return;
            case 28:
                zz6 zz6Var2 = (zz6) this.b;
                j35 j35Var = (j35) this.c;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof fsb) {
                    zz6Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof esb) {
                    esb esbVar = (esb) tLObject;
                    zz6Var2.y1(esbVar, esbVar.hash, currentTimeMillis, false);
                }
                if (j35Var != null) {
                    nm.h3(j35Var);
                    return;
                }
                return;
            default:
                nm.h3(new un6((d97) this.b, (String) this.c, tLObject, (byte) 21));
                return;
        }
    }
}
