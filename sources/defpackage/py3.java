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
                ol.d3(new c24((bh4) obj2, (pd) obj, (byte) 24));
                return;
            case 2:
                ol.d3(new c24((hi4) obj2, (pd) obj, (byte) 28));
                return;
            case 3:
                ol.d3(new ph4((bi4) obj2, tL_error, (zh4) obj, (byte) 1));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                ol.d3(new ji4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 2));
                return;
            case 5:
                ol.d3(new cp1((iq4) obj2, tL_error, tLObject, (qic) obj, false, (byte) 20));
                return;
            case 6:
                ol.d3(new ji4((iq4) obj2, (Pair) obj, (byte) 8));
                return;
            case 7:
                ol.d3(new ph4((byte) 8, (rw4) obj2, (zg7) obj, tLObject));
                return;
            case 8:
                ol.d3(new ph4((k05) obj2, (String) obj, tLObject, (byte) 9));
                return;
            case 9:
                ol.d3(new z95((oc5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                dh5 dh5Var = (dh5) obj2;
                if (Objects.equals(dh5Var.a.e, (String) obj)) {
                    ol.d3(new ji4(dh5Var, tLObject, (byte) 26));
                    return;
                }
                return;
            case 11:
                ol.d3(new z95((mh5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                tv5 tv5Var = (tv5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            ol.d3(new ph4(tv5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 27));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                ol.d3(new z95((pd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                ol.d3(new pw5((LaunchActivity) obj2, tLObject, (wtb) obj, false, (byte) 5));
                return;
            case 15:
                ol.d3(new z95((g96) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                ol.d3(new pw5((ca6) obj2, tLObject, (String) obj, false, (byte) 11));
                return;
            case 17:
                ol.d3(new pw5((z96) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                return;
            case 18:
                ol.d3(new z95((z96) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                sl6 sl6Var = (sl6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    ol.d3(new pw5(sl6Var, bundle, tLObject, (byte) 21));
                    return;
                } else {
                    ol.d3(new ki6(sl6Var, (byte) 2));
                    return;
                }
            case 20:
                ol.d3(new z95((xj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                ol.d3(new pw5((vk6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                return;
            case 22:
                ol.d3(new jl6((rl6) obj2, tLObject, (HashMap) obj, (byte) 0));
                return;
            case 23:
                ol.d3(new z95((rl6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                hw6 hw6Var = (hw6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && qf4.r(tL_error.text)) {
                    hw6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                ol.d3(new jl6((hw6) obj2, tLObject, (TLRPC.Document) obj, (byte) 6));
                return;
            case 26:
                hw6 hw6Var2 = (hw6) obj2;
                c05 c05Var = (c05) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    hw6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    hw6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (c05Var != null) {
                    ol.d3(c05Var);
                    return;
                }
                return;
            case 27:
                ol.d3(new jl6((byte) 14, (p57) obj2, (String) obj, tLObject));
                return;
            case 28:
                ol.d3(new jl6((zg7) obj2, tLObject, (ArrayList) obj, (byte) 18));
                return;
            default:
                zg7 zg7Var = (zg7) obj2;
                ip2 ip2Var = (ip2) obj;
                if (tL_error == null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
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
