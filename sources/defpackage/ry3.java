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
public final class ry3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ry3(Object obj, Object obj2, byte b) {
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
                pl.e3(new dx2((sy3) obj2, (String) obj, tLObject, (byte) 19));
                return;
            case 1:
                pl.e3(new d24((lh4) obj2, (qd) obj, (byte) 26));
                return;
            case 2:
                pl.e3(new vh4((ri4) obj2, (qd) obj, (byte) 0));
                return;
            case 3:
                pl.e3(new ai4((Object) ((li4) obj2), (Object) tL_error, (Object) ((ji4) obj), (byte) 1));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                pl.e3(new vh4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 4));
                return;
            case 5:
                pl.e3(new dp1((rq4) obj2, tL_error, tLObject, (fkc) obj, false, (byte) 20));
                return;
            case 6:
                pl.e3(new vh4((rq4) obj2, (Pair) obj, (byte) 10));
                return;
            case 7:
                pl.e3(new ai4((Object) ((bx4) obj2), tLObject, (Object) ((kh7) obj), (byte) 8));
                return;
            case 8:
                pl.e3(new ai4((t05) obj2, (String) obj, tLObject, (byte) 9));
                return;
            case 9:
                pl.e3(new ia5((yc5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                lh5 lh5Var = (lh5) obj2;
                if (Objects.equals(lh5Var.a.e, (String) obj)) {
                    pl.e3(new vh4(lh5Var, tLObject, (byte) 28));
                    return;
                }
                return;
            case 11:
                pl.e3(new ia5((vh5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                cw5 cw5Var = (cw5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            pl.e3(new ai4((Object) cw5Var, (Object) ((TLRPC.TL_langPackString) langPackString), (Object) str, (byte) 27));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                pl.e3(new ia5((qd) obj2, tLObject, (v8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                pl.e3(new yw5((LaunchActivity) obj2, tLObject, (kvb) obj, false, (byte) 6));
                return;
            case 15:
                pl.e3(new ia5((r96) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                pl.e3(new yw5((na6) obj2, tLObject, (String) obj, false, (byte) 12));
                return;
            case 17:
                pl.e3(new yw5((ja6) obj2, tLObject, (TLRPC.User) obj, false, (byte) 13));
                return;
            case 18:
                pl.e3(new ia5((ja6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                dm6 dm6Var = (dm6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    pl.e3(new yw5(dm6Var, bundle, tLObject, (byte) 22));
                    return;
                } else {
                    pl.e3(new vi6(dm6Var, (byte) 2));
                    return;
                }
            case 20:
                pl.e3(new ia5((ik6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                pl.e3(new yw5((gl6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 26));
                return;
            case 22:
                pl.e3(new ll6((cm6) obj2, tLObject, (HashMap) obj, (byte) 1));
                return;
            case 23:
                pl.e3(new ia5((cm6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                sw6 sw6Var = (sw6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ag4.r(tL_error.text)) {
                    sw6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                pl.e3(new ll6((sw6) obj2, tLObject, (TLRPC.Document) obj, (byte) 7));
                return;
            case 26:
                sw6 sw6Var2 = (sw6) obj2;
                l05 l05Var = (l05) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    sw6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    sw6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (l05Var != null) {
                    pl.e3(l05Var);
                    return;
                }
                return;
            case 27:
                pl.e3(new ll6((a67) obj2, (String) obj, tLObject, (byte) 15));
                return;
            case 28:
                pl.e3(new ll6((kh7) obj2, tLObject, (ArrayList) obj, (byte) 20));
                return;
            default:
                kh7 kh7Var = (kh7) obj2;
                jp2 jp2Var = (jp2) obj;
                if (tL_error == null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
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
