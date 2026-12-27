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
public final class l34 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public l34(Object obj, Object obj2, byte b) {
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
                an.h3(new p33((m34) this.b, (String) this.c, tLObject, (byte) 18));
                return;
            case 1:
                wg wgVar = (wg) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                if (tL_error != null) {
                    str = tL_error.text;
                    i = tL_error.code;
                } else {
                    str = null;
                    i = 0;
                }
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i2 = -3;
                if (str == null) {
                    if (z) {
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
                ni4.e.postRunnable(new ps7(wgVar, i2, arrayList, (byte) 25), 0L);
                return;
            case 2:
                an.h3(new e34((um4) this.b, (df) this.c, (byte) 29));
                return;
            case 3:
                an.h3(new en4((zn4) this.b, (df) this.c, (byte) 3));
                return;
            case 4:
                an.h3(new jn4((tn4) this.b, tL_error, (sn4) this.c, (byte) 1));
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) this.b;
                filtersSetupActivity.getClass();
                an.h3(new en4(filtersSetupActivity, (ubd) this.c, (byte) 7));
                return;
            case 6:
                an.h3(new xq1((hw4) this.b, tL_error, tLObject, (qhe) this.c, (byte) 18));
                return;
            case 7:
                an.h3(new en4((hw4) this.b, (Pair) this.c, (byte) 17));
                return;
            case 8:
                an.h3(new jn4((b35) this.b, tLObject, (kq7) this.c));
                return;
            case 9:
                an.h3(new jn4((b85) this.b, (String) this.c, tLObject, (byte) 10));
                return;
            case 10:
                an.h3(new oi5((al5) this.b, tL_error, tLObject, (String) this.c, (byte) 2));
                return;
            case 11:
                lp5 lp5Var = (lp5) this.b;
                if (Objects.equals(lp5Var.a.e, (String) this.c)) {
                    an.h3(new xe5(lp5Var, tLObject, (byte) 9));
                    return;
                }
                return;
            case 12:
                an.h3(new oi5((up5) this.b, tL_error, tLObject, (wyc) this.c, (byte) 5));
                return;
            case 13:
                o46 o46Var = (o46) this.b;
                String str2 = (String) this.c;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            an.h3(new jn4(o46Var, (TLRPC.TL_langPackString) langPackString, str2, (byte) 28));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                String str3 = LaunchActivity.I1;
                an.h3(new oi5((df) this.b, tLObject, (x8) this.c, tL_error, (byte) 8));
                return;
            case 15:
                String str4 = LaunchActivity.I1;
                an.h3(new c56((LaunchActivity) this.b, tLObject, (nrd) this.c, (byte) 5));
                return;
            case 16:
                an.h3(new oi5((ji6) this.b, (TLRPC.TL_chatInviteExported) this.c, tL_error, tLObject, (byte) 10));
                return;
            case 17:
                an.h3(new c56((ej6) this.b, tLObject, (String) this.c, (byte) 14));
                return;
            case 18:
                an.h3(new c56((Object) ((bj6) this.b), (Object) tLObject, (TLRPC.User) this.c, (byte) 17));
                return;
            case 19:
                an.h3(new oi5((bj6) this.b, tLObject, (HashSet) this.c, tL_error));
                return;
            case 20:
                xu6 xu6Var = (xu6) this.b;
                Bundle bundle = (Bundle) this.c;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    an.h3(new c56(xu6Var, bundle, tLObject, (byte) 26));
                    return;
                } else {
                    an.h3(new mr6(xu6Var, (byte) 2));
                    return;
                }
            case 21:
                an.h3(new oi5((bt6) this.b, tLObject, (String) this.c, tL_error));
                return;
            case 22:
                an.h3(new rt6((cu6) this.b, tL_error, (nrc) this.c, (byte) 1));
                return;
            case 23:
                an.h3(new rt6((byte) 6, (wu6) this.b, (HashMap) this.c, tLObject));
                return;
            case 24:
                an.h3(new oi5((wu6) this.b, tL_error, tLObject, (String) this.c, (byte) 20));
                return;
            case 25:
                ux6 ux6Var = (ux6) this.b;
                sx6 sx6Var = (sx6) this.c;
                synchronized (ux6Var) {
                    if (tLObject instanceof Vector) {
                        ux6Var.a(((Vector) tLObject).objects);
                    } else {
                        ux6Var.k = false;
                    }
                    ux6Var.h(sx6Var);
                }
                return;
            case 26:
                q57 q57Var = (q57) this.b;
                nad nadVar = (nad) this.c;
                if (tL_error != null && jl4.r(tL_error.text)) {
                    q57Var.getFileRefController().u(new Object[]{nadVar}, "gif");
                    return;
                }
                return;
            case 27:
                an.h3(new rt6((byte) 12, (q57) this.b, (TLRPC.Document) this.c, tLObject));
                return;
            case 28:
                q57 q57Var2 = (q57) this.b;
                j75 j75Var = (j75) this.c;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    q57Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    q57Var2.y1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (j75Var != null) {
                    an.h3(j75Var);
                    return;
                }
                return;
            default:
                an.h3(new rt6((ue7) this.b, (String) this.c, tLObject, (byte) 20));
                return;
        }
    }
}
