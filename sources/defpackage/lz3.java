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
public final class lz3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public lz3(Object obj, Object obj2, byte b) {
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
                bm.f3(new g33((mz3) obj2, (String) obj, tLObject, (byte) 17));
                return;
            case 1:
                bm.f3(new x24((fi4) obj2, (de) obj, (byte) 25));
                return;
            case 2:
                bm.f3(new x24((kj4) obj2, (de) obj, (byte) 29));
                return;
            case 3:
                bm.f3(new g33((ej4) obj2, tL_error, (cj4) obj, (byte) 29));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                bm.f3(new pi4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 3));
                return;
            case 5:
                bm.f3(new kp1((kr4) obj2, tL_error, tLObject, (qmc) obj, false, (byte) 20));
                return;
            case 6:
                bm.f3(new pi4((kr4) obj2, (Pair) obj, (byte) 9));
                return;
            case 7:
                bm.f3(new mj4((xx4) obj2, tLObject, (ij7) obj, (byte) 6));
                return;
            case 8:
                bm.f3(new mj4((r25) obj2, (String) obj, tLObject, (byte) 8));
                return;
            case 9:
                bm.f3(new eb5((df5) obj2, tL_error, tLObject, (String) obj, (byte) 4));
                return;
            case 10:
                qj5 qj5Var = (qj5) obj2;
                if (Objects.equals(qj5Var.a.e, (String) obj)) {
                    bm.f3(new pj5(qj5Var, tLObject, (byte) 0));
                    return;
                }
                return;
            case 11:
                bm.f3(new eb5((zj5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 7));
                return;
            case 12:
                gy5 gy5Var = (gy5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            bm.f3(new mj4(gy5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 25));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.D1;
                bm.f3(new eb5((de) obj2, tLObject, (x8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.D1;
                bm.f3(new pz5((LaunchActivity) obj2, tLObject, (uxb) obj, (byte) 2));
                return;
            case 15:
                bm.f3(new eb5((xb6) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 12));
                return;
            case 16:
                bm.f3(new pz5((sc6) obj2, tLObject, (String) obj, (byte) 11));
                return;
            case 17:
                bm.f3(new pz5((pc6) obj2, tLObject, (TLRPC.User) obj, (byte) 14));
                return;
            case 18:
                bm.f3(new eb5((pc6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 14));
                return;
            case 19:
                io6 io6Var = (io6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    bm.f3(new pz5(io6Var, bundle, tLObject, (byte) 23));
                    return;
                } else {
                    bm.f3(new al6(io6Var, (byte) 2));
                    return;
                }
            case 20:
                bm.f3(new eb5((om6) obj2, tLObject, (String) obj, tL_error, (byte) 18));
                return;
            case 21:
                bm.f3(new pz5((mn6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 27));
                return;
            case 22:
                bm.f3(new rn6((ho6) obj2, tLObject, (HashMap) obj, (byte) 2));
                return;
            case 23:
                bm.f3(new eb5((ho6) obj2, tL_error, tLObject, (String) obj, (byte) 22));
                return;
            case 24:
                my6 my6Var = (my6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    my6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                bm.f3(new rn6((my6) obj2, tLObject, (TLRPC.Document) obj, (byte) 8));
                return;
            case 26:
                my6 my6Var2 = (my6) obj2;
                j25 j25Var = (j25) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    my6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    my6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (j25Var != null) {
                    bm.f3(j25Var);
                    return;
                }
                return;
            case 27:
                bm.f3(new rn6((byte) 16, (t77) obj2, (String) obj, tLObject));
                return;
            case 28:
                bm.f3(new rn6((ij7) obj2, tLObject, (ArrayList) obj, (byte) 19));
                return;
            default:
                ij7 ij7Var = (ij7) obj2;
                dq2 dq2Var = (dq2) obj;
                if (tL_error == null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (dq2Var != null) {
                        bm.f3(dq2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
