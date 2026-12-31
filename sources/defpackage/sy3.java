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
public final class sy3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public sy3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        String str;
        int i;
        switch (this.a) {
            case 0:
                pm.h3(new ov2((ty3) this.b, (String) this.c, tLObject, (byte) 19));
                return;
            case 1:
                ug ugVar = (ug) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                if (jxbVar != null) {
                    str = jxbVar.text;
                    i = jxbVar.code;
                } else {
                    str = null;
                    i = 0;
                }
                boolean d = loa.d(flb.boolTrue, tLObject);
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
                sc4.e.postRunnable(new rg7(ugVar, i2, arrayList, (byte) 25), 0L);
                return;
            case 2:
                pm.h3(new ly3((yg4) this.b, (bf) this.c, (byte) 29));
                return;
            case 3:
                pm.h3(new hh4((yh4) this.b, (bf) this.c, (byte) 3));
                return;
            case 4:
                pm.h3(new ih4((oh4) this.b, jxbVar, (uh4) this.c, (byte) 2));
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) this.b;
                filtersSetupActivity.getClass();
                pm.h3(new hh4(filtersSetupActivity, (qfe) this.c, (byte) 7));
                return;
            case 6:
                pm.h3(new wo1((vp4) this.b, jxbVar, tLObject, (yjf) this.c, (byte) 18));
                return;
            case 7:
                pm.h3(new hh4((vp4) this.b, (Pair) this.c, (byte) 18));
                return;
            case 8:
                pm.h3(new ih4((mw4) this.b, tLObject, (gg7) this.c));
                return;
            case 9:
                pm.h3(new ih4((i15) this.b, (String) this.c, tLObject, (byte) 11));
                return;
            case 10:
                pm.h3(new tb5((cd5) this.b, jxbVar, tLObject, (String) this.c, (byte) 2));
                return;
            case 11:
                ez4 ez4Var = (ez4) this.b;
                if (Objects.equals(((ah5) ez4Var.b).e, (String) this.c)) {
                    pm.h3(new b85(ez4Var, tLObject, (byte) 9));
                    return;
                }
                return;
            case 12:
                pm.h3(new tb5((gh5) this.b, jxbVar, tLObject, (w2e) this.c, (byte) 5));
                return;
            case 13:
                pv5 pv5Var = (pv5) this.b;
                String str2 = (String) this.c;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        l9c l9cVar = (l9c) vector.objects.get(0);
                        if (l9cVar instanceof m9c) {
                            pm.h3(new ih4(pv5Var, (m9c) l9cVar, str2, (byte) 29));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                String str3 = LaunchActivity.I1;
                pm.h3(new tb5((bf) this.b, tLObject, (x8) this.c, jxbVar, (byte) 9));
                return;
            case 15:
                String str4 = LaunchActivity.I1;
                pm.h3(new vv5((LaunchActivity) this.b, tLObject, (zue) this.c, (byte) 12));
                return;
            case 16:
                pm.h3(new tb5((w86) this.b, (kxb) this.c, jxbVar, tLObject, (byte) 10));
                return;
            case 17:
                pm.h3(new vv5((p96) this.b, tLObject, (String) this.c, (byte) 14));
                return;
            case 18:
                pm.h3(new vv5((n96) this.b, tLObject, (s8d) this.c, (byte) 18));
                return;
            case 19:
                pm.h3(new tb5((n96) this.b, tLObject, (HashSet) this.c, jxbVar));
                return;
            case 20:
                tl6 tl6Var = (tl6) this.b;
                Bundle bundle = (Bundle) this.c;
                if (tLObject != null && !(((ngd) tLObject).type instanceof sgd)) {
                    pm.h3(new vv5(tl6Var, bundle, tLObject, (byte) 27));
                    return;
                } else {
                    pm.h3(new ji6(tl6Var, (byte) 2));
                    return;
                }
            case 21:
                pm.h3(new tb5((yj6) this.b, tLObject, (String) this.c, jxbVar));
                return;
            case 22:
                pm.h3(new dk6((yk6) this.b, jxbVar, (uvd) this.c, (byte) 2));
                return;
            case 23:
                pm.h3(new dk6((sl6) this.b, tLObject, (HashMap) this.c, (byte) 7));
                return;
            case 24:
                pm.h3(new tb5((sl6) this.b, jxbVar, tLObject, (String) this.c, (byte) 21));
                return;
            case 25:
                ko6 ko6Var = (ko6) this.b;
                io6 io6Var = (io6) this.c;
                synchronized (ko6Var) {
                    if (tLObject instanceof Vector) {
                        ko6Var.a(((Vector) tLObject).objects);
                    } else {
                        ko6Var.k = false;
                    }
                    ko6Var.h(io6Var);
                }
                return;
            case 26:
                cw6 cw6Var = (cw6) this.b;
                jee jeeVar = (jee) this.c;
                if (jxbVar != null && nf4.r(jxbVar.text)) {
                    cw6Var.getFileRefController().u(new Object[]{jeeVar}, "gif");
                    return;
                }
                return;
            case 27:
                pm.h3(new dk6((cw6) this.b, tLObject, (TLRPC.Document) this.c, (byte) 11));
                return;
            case 28:
                cw6 cw6Var2 = (cw6) this.b;
                t05 t05Var = (t05) this.c;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof vkb) {
                    cw6Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof ukb) {
                    ukb ukbVar = (ukb) tLObject;
                    cw6Var2.y1(ukbVar, ukbVar.hash, currentTimeMillis, false);
                }
                if (t05Var != null) {
                    pm.h3(t05Var);
                    return;
                }
                return;
            default:
                pm.h3(new dk6((d57) this.b, (String) this.c, tLObject, (byte) 21));
                return;
        }
    }
}
