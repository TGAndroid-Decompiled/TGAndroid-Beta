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
public final class qy3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public qy3(Object obj, Object obj2, byte b) {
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
                pl.e3(new ex2((ry3) obj2, (String) obj, tLObject, (byte) 19));
                return;
            case 1:
                pl.e3(new d24((bh4) obj2, (qd) obj, (byte) 24));
                return;
            case 2:
                pl.e3(new d24((hi4) obj2, (qd) obj, (byte) 28));
                return;
            case 3:
                pl.e3(new ph4((bi4) obj2, tL_error, (zh4) obj, (byte) 1));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                pl.e3(new ji4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 2));
                return;
            case 5:
                pl.e3(new ep1((jq4) obj2, tL_error, tLObject, (qic) obj, false, (byte) 20));
                return;
            case 6:
                pl.e3(new ji4((jq4) obj2, (Pair) obj, (byte) 8));
                return;
            case 7:
                pl.e3(new ph4((byte) 8, (sw4) obj2, (ah7) obj, tLObject));
                return;
            case 8:
                pl.e3(new ph4((l05) obj2, (String) obj, tLObject, (byte) 9));
                return;
            case 9:
                pl.e3(new aa5((pc5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                eh5 eh5Var = (eh5) obj2;
                if (Objects.equals(eh5Var.a.e, (String) obj)) {
                    pl.e3(new ji4(eh5Var, tLObject, (byte) 26));
                    return;
                }
                return;
            case 11:
                pl.e3(new aa5((nh5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                uv5 uv5Var = (uv5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            pl.e3(new ph4(uv5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 27));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                pl.e3(new aa5((qd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                pl.e3(new qw5((LaunchActivity) obj2, tLObject, (vtb) obj, false, (byte) 5));
                return;
            case 15:
                pl.e3(new aa5((h96) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                pl.e3(new qw5((da6) obj2, tLObject, (String) obj, false, (byte) 11));
                return;
            case 17:
                pl.e3(new qw5((aa6) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                return;
            case 18:
                pl.e3(new aa5((aa6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                tl6 tl6Var = (tl6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    pl.e3(new qw5(tl6Var, bundle, tLObject, (byte) 21));
                    return;
                } else {
                    pl.e3(new li6(tl6Var, (byte) 2));
                    return;
                }
            case 20:
                pl.e3(new aa5((yj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                pl.e3(new qw5((wk6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                return;
            case 22:
                pl.e3(new kl6((sl6) obj2, tLObject, (HashMap) obj, (byte) 0));
                return;
            case 23:
                pl.e3(new aa5((sl6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                iw6 iw6Var = (iw6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && rf4.r(tL_error.text)) {
                    iw6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                pl.e3(new kl6((iw6) obj2, tLObject, (TLRPC.Document) obj, (byte) 6));
                return;
            case 26:
                iw6 iw6Var2 = (iw6) obj2;
                d05 d05Var = (d05) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    iw6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    iw6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (d05Var != null) {
                    pl.e3(d05Var);
                    return;
                }
                return;
            case 27:
                pl.e3(new kl6((byte) 14, (q57) obj2, (String) obj, tLObject));
                return;
            case 28:
                pl.e3(new kl6((ah7) obj2, tLObject, (ArrayList) obj, (byte) 17));
                return;
            default:
                ah7 ah7Var = (ah7) obj2;
                jp2 jp2Var = (jp2) obj;
                if (tL_error == null) {
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (jp2Var != null) {
                        pl.e3(jp2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
