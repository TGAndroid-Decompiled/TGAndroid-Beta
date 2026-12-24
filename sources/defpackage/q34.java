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
import org.telegram.tlgen.TLMethod_account_confirmPhone;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_messages_saveGif;
import org.telegram.tlgen.TLMethod_messages_toggleDialogFilterTags;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class q34 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public q34(Object obj, Object obj2, byte b) {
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
                cn.g3(new x33((r34) this.b, (String) this.c, tLObject, (byte) 18));
                return;
            case 1:
                xg xgVar = (xg) this.b;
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
                ui4.e.postRunnable(new us7(xgVar, i2, arrayList, (byte) 25), 0L);
                return;
            case 2:
                cn.g3(new j34((bn4) this.b, (ef) this.c, (byte) 29));
                return;
            case 3:
                cn.g3(new ln4((go4) this.b, (ef) this.c, (byte) 3));
                return;
            case 4:
                cn.g3(new qn4((ao4) this.b, tL_error, (zn4) this.c, (byte) 1));
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) this.b;
                filtersSetupActivity.getClass();
                cn.g3(new ln4(filtersSetupActivity, (TLMethod_messages_toggleDialogFilterTags) this.c, (byte) 7));
                return;
            case 6:
                cn.g3(new dr1((nw4) this.b, tL_error, tLObject, (kyc) this.c, (byte) 18));
                return;
            case 7:
                cn.g3(new ln4((nw4) this.b, (Pair) this.c, (byte) 17));
                return;
            case 8:
                cn.g3(new qn4((h35) this.b, tLObject, (pq7) this.c));
                return;
            case 9:
                cn.g3(new qn4((g85) this.b, (String) this.c, tLObject, (byte) 10));
                return;
            case 10:
                cn.g3(new xi5((jl5) this.b, tL_error, tLObject, (String) this.c, (byte) 2));
                return;
            case 11:
                up5 up5Var = (up5) this.b;
                if (Objects.equals(up5Var.a.e, (String) this.c)) {
                    cn.g3(new ef5(up5Var, tLObject, (byte) 9));
                    return;
                }
                return;
            case 12:
                cn.g3(new xi5((dq5) this.b, tL_error, tLObject, (TLMethod_channels_getParticipants) this.c, (byte) 5));
                return;
            case 13:
                w46 w46Var = (w46) this.b;
                String str2 = (String) this.c;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            cn.g3(new qn4(w46Var, (TLRPC.TL_langPackString) langPackString, str2, (byte) 28));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                String str3 = LaunchActivity.J1;
                cn.g3(new xi5((ef) this.b, tLObject, (x8) this.c, tL_error, (byte) 9));
                return;
            case 15:
                String str4 = LaunchActivity.J1;
                cn.g3(new k56((LaunchActivity) this.b, tLObject, (k8c) this.c, (byte) 6));
                return;
            case 16:
                cn.g3(new xi5((pi6) this.b, (TLRPC.TL_chatInviteExported) this.c, tL_error, tLObject, (byte) 10));
                return;
            case 17:
                cn.g3(new k56((kj6) this.b, tLObject, (String) this.c, (byte) 14));
                return;
            case 18:
                cn.g3(new k56((Object) ((hj6) this.b), (Object) tLObject, (TLRPC.User) this.c, (byte) 17));
                return;
            case 19:
                cn.g3(new xi5((hj6) this.b, tLObject, (HashSet) this.c, tL_error));
                return;
            case 20:
                ev6 ev6Var = (ev6) this.b;
                Bundle bundle = (Bundle) this.c;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    cn.g3(new k56(ev6Var, bundle, tLObject, (byte) 26));
                    return;
                } else {
                    cn.g3(new tr6(ev6Var, (byte) 2));
                    return;
                }
            case 21:
                cn.g3(new xi5((it6) this.b, tLObject, (String) this.c, tL_error));
                return;
            case 22:
                cn.g3(new yt6((iu6) this.b, tL_error, (TLMethod_account_confirmPhone) this.c, (byte) 1));
                return;
            case 23:
                cn.g3(new yt6((byte) 6, (dv6) this.b, (HashMap) this.c, tLObject));
                return;
            case 24:
                cn.g3(new xi5((dv6) this.b, tL_error, tLObject, (String) this.c, (byte) 20));
                return;
            case 25:
                by6 by6Var = (by6) this.b;
                zx6 zx6Var = (zx6) this.c;
                synchronized (by6Var) {
                    if (tLObject instanceof Vector) {
                        by6Var.a(((Vector) tLObject).objects);
                    } else {
                        by6Var.k = false;
                    }
                    by6Var.h(zx6Var);
                }
                return;
            case 26:
                x57 x57Var = (x57) this.b;
                TLMethod_messages_saveGif tLMethod_messages_saveGif = (TLMethod_messages_saveGif) this.c;
                if (tL_error != null && ql4.r(tL_error.text)) {
                    x57Var.getFileRefController().u(new Object[]{tLMethod_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 27:
                cn.g3(new yt6((byte) 12, (x57) this.b, (TLRPC.Document) this.c, tLObject));
                return;
            case 28:
                x57 x57Var2 = (x57) this.b;
                p75 p75Var = (p75) this.c;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    x57Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    x57Var2.y1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (p75Var != null) {
                    cn.g3(p75Var);
                    return;
                }
                return;
            default:
                cn.g3(new yt6((cf7) this.b, (String) this.c, tLObject, (byte) 20));
                return;
        }
    }
}
