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
public final class o34 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public o34(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cn.g3(new v33((p34) obj2, (String) obj, tLObject, (byte) 18));
                return;
            case 1:
                xg xgVar = (xg) obj2;
                ArrayList arrayList = (ArrayList) obj;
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
                si4.e.postRunnable(new gs7(xgVar, i2, arrayList, (byte) 25), 0L);
                return;
            case 2:
                cn.g3(new h34((zm4) obj2, (ef) obj, (byte) 29));
                return;
            case 3:
                cn.g3(new jn4((eo4) obj2, (ef) obj, (byte) 3));
                return;
            case 4:
                cn.g3(new on4((yn4) obj2, tL_error, (xn4) obj, (byte) 1));
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                cn.g3(new jn4(filtersSetupActivity, (TLMethod_messages_toggleDialogFilterTags) obj, (byte) 7));
                return;
            case 6:
                cn.g3(new br1((lw4) obj2, tL_error, tLObject, (cxc) obj, (byte) 18));
                return;
            case 7:
                cn.g3(new jn4((lw4) obj2, (Pair) obj, (byte) 17));
                return;
            case 8:
                cn.g3(new on4((f35) obj2, tLObject, (cq7) obj));
                return;
            case 9:
                cn.g3(new on4((e85) obj2, (String) obj, tLObject, (byte) 10));
                return;
            case 10:
                cn.g3(new ti5((fl5) obj2, tL_error, tLObject, (String) obj, (byte) 2));
                return;
            case 11:
                qp5 qp5Var = (qp5) obj2;
                if (Objects.equals(qp5Var.a.e, (String) obj)) {
                    cn.g3(new af5(qp5Var, tLObject, (byte) 9));
                    return;
                }
                return;
            case 12:
                cn.g3(new ti5((zp5) obj2, tL_error, tLObject, (TLMethod_channels_getParticipants) obj, (byte) 5));
                return;
            case 13:
                t46 t46Var = (t46) obj2;
                String str2 = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            cn.g3(new on4(t46Var, (TLRPC.TL_langPackString) langPackString, str2, (byte) 28));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                String str3 = LaunchActivity.I1;
                cn.g3(new ti5((ef) obj2, tLObject, (x8) obj, tL_error, (byte) 8));
                return;
            case 15:
                String str4 = LaunchActivity.I1;
                cn.g3(new h56((LaunchActivity) obj2, tLObject, (c7c) obj, (byte) 5));
                return;
            case 16:
                cn.g3(new ti5((ni6) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 10));
                return;
            case 17:
                cn.g3(new h56((ij6) obj2, tLObject, (String) obj, (byte) 14));
                return;
            case 18:
                cn.g3(new h56((Object) ((fj6) obj2), (Object) tLObject, (TLRPC.User) obj, (byte) 17));
                return;
            case 19:
                cn.g3(new ti5((fj6) obj2, tLObject, (HashSet) obj, tL_error));
                return;
            case 20:
                bv6 bv6Var = (bv6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    cn.g3(new h56(bv6Var, bundle, tLObject, (byte) 26));
                    return;
                } else {
                    cn.g3(new qr6(bv6Var, (byte) 2));
                    return;
                }
            case 21:
                cn.g3(new ti5((ft6) obj2, tLObject, (String) obj, tL_error));
                return;
            case 22:
                cn.g3(new vt6((Object) ((fu6) obj2), (Object) tL_error, (Object) ((TLMethod_account_confirmPhone) obj), (byte) 1));
                return;
            case 23:
                cn.g3(new vt6((Object) ((av6) obj2), tLObject, (Object) ((HashMap) obj), (byte) 6));
                return;
            case 24:
                cn.g3(new ti5((av6) obj2, tL_error, tLObject, (String) obj, (byte) 20));
                return;
            case 25:
                i57 i57Var = (i57) obj2;
                TLMethod_messages_saveGif tLMethod_messages_saveGif = (TLMethod_messages_saveGif) obj;
                if (tL_error != null && ol4.r(tL_error.text)) {
                    i57Var.getFileRefController().u(new Object[]{tLMethod_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 26:
                cn.g3(new vt6((Object) ((i57) obj2), tLObject, (Object) ((TLRPC.Document) obj), (byte) 12));
                return;
            case 27:
                i57 i57Var2 = (i57) obj2;
                m75 m75Var = (m75) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    i57Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    i57Var2.y1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (m75Var != null) {
                    cn.g3(m75Var);
                    return;
                }
                return;
            case 28:
                cn.g3(new vt6((ne7) obj2, (String) obj, tLObject, (byte) 20));
                return;
            default:
                cn.g3(new vt6((Object) ((cq7) obj2), tLObject, (Object) ((ArrayList) obj), (byte) 26));
                return;
        }
    }
}
