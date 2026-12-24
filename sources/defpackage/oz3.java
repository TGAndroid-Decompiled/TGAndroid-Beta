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
public final class oz3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public oz3(Object obj, Object obj2, byte b) {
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
                bm.g3(new n13((pz3) this.b, (String) this.c, tLObject, (byte) 18));
                return;
            case 1:
                wf wfVar = (wf) this.b;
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
                be4.e.postRunnable(new um7(wfVar, i2, arrayList, (byte) 25), 0L);
                return;
            case 2:
                bm.g3(new z24((fi4) this.b, (de) this.c, (byte) 25));
                return;
            case 3:
                bm.g3(new z24((kj4) this.b, (de) this.c, (byte) 29));
                return;
            case 4:
                bm.g3(new ui4((ej4) this.b, tL_error, (dj4) this.c, (byte) 1));
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) this.b;
                filtersSetupActivity.getClass();
                bm.g3(new pi4(filtersSetupActivity, (TLMethod_messages_toggleDialogFilterTags) this.c, (byte) 3));
                return;
            case 6:
                bm.g3(new hp1((mr4) this.b, tL_error, tLObject, (cqc) this.c, false, (byte) 18));
                return;
            case 7:
                bm.g3(new pi4((mr4) this.b, (Pair) this.c, (byte) 9));
                return;
            case 8:
                bm.g3(new ui4((gy4) this.b, tLObject, (pk7) this.c));
                return;
            case 9:
                bm.g3(new ui4((e35) this.b, (String) this.c, tLObject, (byte) 10));
                return;
            case 10:
                bm.g3(new hd5((tf5) this.b, tL_error, tLObject, (String) this.c, (byte) 2));
                return;
            case 11:
                gk5 gk5Var = (gk5) this.b;
                if (Objects.equals(gk5Var.a.e, (String) this.c)) {
                    bm.g3(new ek5(gk5Var, tLObject, (byte) 1));
                    return;
                }
                return;
            case 12:
                bm.g3(new hd5((pk5) this.b, tL_error, tLObject, (TLMethod_channels_getParticipants) this.c, (byte) 5));
                return;
            case 13:
                wy5 wy5Var = (wy5) this.b;
                String str2 = (String) this.c;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            bm.g3(new ui4(wy5Var, (TLRPC.TL_langPackString) langPackString, str2, (byte) 27));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                String str3 = LaunchActivity.G1;
                bm.g3(new hd5((de) this.b, tLObject, (x8) this.c, tL_error, (byte) 9));
                return;
            case 15:
                o0c o0cVar = (o0c) this.c;
                String str4 = LaunchActivity.G1;
                bm.g3(new sz5((LaunchActivity) this.b, tLObject, o0cVar, false, (byte) 5));
                return;
            case 16:
                bm.g3(new hd5((oc6) this.b, (TLRPC.TL_chatInviteExported) this.c, tL_error, tLObject, (byte) 10));
                return;
            case 17:
                bm.g3(new sz5((jd6) this.b, tLObject, (String) this.c, false, (byte) 13));
                return;
            case 18:
                bm.g3(new sz5((gd6) this.b, tLObject, (TLRPC.User) this.c, false, (byte) 16));
                return;
            case 19:
                bm.g3(new hd5((gd6) this.b, tLObject, (HashSet) this.c, tL_error));
                return;
            case 20:
                cp6 cp6Var = (cp6) this.b;
                Bundle bundle = (Bundle) this.c;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    bm.g3(new sz5(cp6Var, bundle, tLObject, (byte) 25));
                    return;
                } else {
                    bm.g3(new rl6(cp6Var, (byte) 2));
                    return;
                }
            case 21:
                bm.g3(new hd5((gn6) this.b, tLObject, (String) this.c, tL_error));
                return;
            case 22:
                bm.g3(new vn6((fo6) this.b, tL_error, (TLMethod_account_confirmPhone) this.c, (byte) 0));
                return;
            case 23:
                bm.g3(new vn6((bp6) this.b, tLObject, (HashMap) this.c, (byte) 5));
                return;
            case 24:
                bm.g3(new hd5((bp6) this.b, tL_error, tLObject, (String) this.c, (byte) 20));
                return;
            case 25:
                zr6 zr6Var = (zr6) this.b;
                xr6 xr6Var = (xr6) this.c;
                synchronized (zr6Var) {
                    if (tLObject instanceof Vector) {
                        zr6Var.a(((Vector) tLObject).objects);
                    } else {
                        zr6Var.k = false;
                    }
                    zr6Var.h(xr6Var);
                }
                return;
            case 26:
                uz6 uz6Var = (uz6) this.b;
                TLMethod_messages_saveGif tLMethod_messages_saveGif = (TLMethod_messages_saveGif) this.c;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    uz6Var.getFileRefController().u(new Object[]{tLMethod_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 27:
                bm.g3(new vn6((uz6) this.b, tLObject, (TLRPC.Document) this.c, (byte) 11));
                return;
            case 28:
                uz6 uz6Var2 = (uz6) this.b;
                n25 n25Var = (n25) this.c;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    uz6Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    uz6Var2.y1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (n25Var != null) {
                    bm.g3(n25Var);
                    return;
                }
                return;
            default:
                bm.g3(new vn6((b97) this.b, (String) this.c, tLObject, (byte) 19));
                return;
        }
    }
}
