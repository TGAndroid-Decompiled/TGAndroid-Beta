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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class sx3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public sx3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hm.c3(new iw2((tx3) obj2, (String) obj, tLObject, (byte) 20));
                return;
            case 1:
                hm.c3(new lx3((lf4) obj2, (ie) obj, (byte) 26));
                return;
            case 2:
                hm.c3(new vf4((rg4) obj2, (ie) obj, (byte) 0));
                return;
            case 3:
                hm.c3(new wf4((Object) ((lg4) obj2), (Object) tL_error, (Object) ((jg4) obj), (byte) 2));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                hm.c3(new vf4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 4));
                return;
            case 5:
                hm.c3(new bp1((so4) obj2, tL_error, tLObject, (rfc) obj, false, (byte) 20));
                return;
            case 6:
                hm.c3(new vf4((so4) obj2, (Pair) obj, (byte) 10));
                return;
            case 7:
                hm.c3(new wf4((Object) ((bv4) obj2), tLObject, (Object) ((ye7) obj), (byte) 9));
                return;
            case 8:
                hm.c3(new wf4((uy4) obj2, (String) obj, tLObject, (byte) 10));
                return;
            case 9:
                hm.c3(new y75((oa5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                cf5 cf5Var = (cf5) obj2;
                if (Objects.equals(cf5Var.a.e, (String) obj)) {
                    hm.c3(new vf4(cf5Var, tLObject, (byte) 27));
                    return;
                }
                return;
            case 11:
                hm.c3(new y75((lf5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                tt5 tt5Var = (tt5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            hm.c3(new wf4((Object) tt5Var, (Object) ((TLRPC.TL_langPackString) langPackString), (Object) str, (byte) 28));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                hm.c3(new y75((ie) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                hm.c3(new gu5((LaunchActivity) obj2, tLObject, (arb) obj, (byte) 6));
                return;
            case 15:
                hm.c3(new y75((g76) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                hm.c3(new gu5((c86) obj2, tLObject, (String) obj, (byte) 12));
                return;
            case 17:
                hm.c3(new gu5((Object) ((y76) obj2), (Object) tLObject, (TLRPC.User) obj, (byte) 13));
                return;
            case 18:
                hm.c3(new y75((y76) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                rj6 rj6Var = (rj6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    hm.c3(new gu5(rj6Var, bundle, tLObject, (byte) 22));
                    return;
                } else {
                    hm.c3(new ig6(rj6Var, (byte) 2));
                    return;
                }
            case 20:
                hm.c3(new y75((wh6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                hm.c3(new gu5((vi6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 26));
                return;
            case 22:
                hm.c3(new aj6((qj6) obj2, tLObject, (HashMap) obj, (byte) 1));
                return;
            case 23:
                hm.c3(new y75((qj6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                iu6 iu6Var = (iu6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ae4.r(tL_error.text)) {
                    iu6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                hm.c3(new aj6((iu6) obj2, tLObject, (TLRPC.Document) obj, (byte) 7));
                return;
            case 26:
                iu6 iu6Var2 = (iu6) obj2;
                my4 my4Var = (my4) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    iu6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    iu6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (my4Var != null) {
                    hm.c3(my4Var);
                    return;
                }
                return;
            case 27:
                hm.c3(new aj6((p37) obj2, (String) obj, tLObject, (byte) 15));
                return;
            case 28:
                hm.c3(new aj6((ye7) obj2, tLObject, (ArrayList) obj, (byte) 19));
                return;
            default:
                ye7 ye7Var = (ye7) obj2;
                yo2 yo2Var = (yo2) obj;
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (yo2Var != null) {
                        hm.c3(yo2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
