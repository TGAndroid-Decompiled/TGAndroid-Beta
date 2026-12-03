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
public final class py3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public py3(Object obj, Object obj2, byte b) {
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
                ol.d3(new dx2((qy3) obj2, (String) obj, tLObject, (byte) 19));
                return;
            case 1:
                ol.d3(new c24((ah4) obj2, (pd) obj, (byte) 24));
                return;
            case 2:
                ol.d3(new c24((gi4) obj2, (pd) obj, (byte) 28));
                return;
            case 3:
                ol.d3(new oh4((ai4) obj2, tL_error, (yh4) obj, (byte) 1));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                ol.d3(new ii4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 2));
                return;
            case 5:
                ol.d3(new cp1((hq4) obj2, tL_error, tLObject, (pic) obj, false, (byte) 20));
                return;
            case 6:
                ol.d3(new ii4((hq4) obj2, (Pair) obj, (byte) 8));
                return;
            case 7:
                ol.d3(new oh4((byte) 8, (qw4) obj2, (yg7) obj, tLObject));
                return;
            case 8:
                ol.d3(new oh4((j05) obj2, (String) obj, tLObject, (byte) 9));
                return;
            case 9:
                ol.d3(new y95((nc5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                ch5 ch5Var = (ch5) obj2;
                if (Objects.equals(ch5Var.a.e, (String) obj)) {
                    ol.d3(new ii4(ch5Var, tLObject, (byte) 26));
                    return;
                }
                return;
            case 11:
                ol.d3(new y95((lh5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                sv5 sv5Var = (sv5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            ol.d3(new oh4(sv5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 27));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                ol.d3(new y95((pd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                ol.d3(new ow5((LaunchActivity) obj2, tLObject, (vtb) obj, false, (byte) 5));
                return;
            case 15:
                ol.d3(new y95((f96) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                ol.d3(new ow5((ba6) obj2, tLObject, (String) obj, false, (byte) 11));
                return;
            case 17:
                ol.d3(new ow5((y96) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                return;
            case 18:
                ol.d3(new y95((y96) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                rl6 rl6Var = (rl6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    ol.d3(new ow5(rl6Var, bundle, tLObject, (byte) 21));
                    return;
                } else {
                    ol.d3(new ji6(rl6Var, (byte) 2));
                    return;
                }
            case 20:
                ol.d3(new y95((wj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                ol.d3(new ow5((uk6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                return;
            case 22:
                ol.d3(new il6((ql6) obj2, tLObject, (HashMap) obj, (byte) 0));
                return;
            case 23:
                ol.d3(new y95((ql6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                gw6 gw6Var = (gw6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && pf4.r(tL_error.text)) {
                    gw6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                ol.d3(new il6((gw6) obj2, tLObject, (TLRPC.Document) obj, (byte) 6));
                return;
            case 26:
                gw6 gw6Var2 = (gw6) obj2;
                b05 b05Var = (b05) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    gw6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    gw6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (b05Var != null) {
                    ol.d3(b05Var);
                    return;
                }
                return;
            case 27:
                ol.d3(new il6((byte) 14, (o57) obj2, (String) obj, tLObject));
                return;
            case 28:
                ol.d3(new il6((yg7) obj2, tLObject, (ArrayList) obj, (byte) 18));
                return;
            default:
                yg7 yg7Var = (yg7) obj2;
                ip2 ip2Var = (ip2) obj;
                if (tL_error == null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    if (ip2Var != null) {
                        ol.d3(ip2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
