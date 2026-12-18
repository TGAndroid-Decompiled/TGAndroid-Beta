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
public final class i24 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public i24(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new l43((j24) this.b, (String) this.c, tLObject, (byte) 17));
                return;
            case 1:
                cm.f3(new s34((xl4) this.b, (ee) this.c, (byte) 28));
                return;
            case 2:
                cm.f3(new hm4((bn4) this.b, (ee) this.c, (byte) 2));
                return;
            case 3:
                cm.f3(new l43((vm4) this.b, tL_error, (um4) this.c, (byte) 29));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) this.b;
                filtersSetupActivity.getClass();
                cm.f3(new hm4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) this.c, (byte) 6));
                return;
            case 5:
                cm.f3(new eq1((jv4) this.b, tL_error, tLObject, (yvc) this.c, (byte) 20));
                return;
            case 6:
                cm.f3(new hm4((jv4) this.b, (Pair) this.c, (byte) 16));
                return;
            case 7:
                cm.f3(new dn4((d25) this.b, tLObject, (ep7) this.c, (byte) 6));
                return;
            case 8:
                cm.f3(new dn4((y65) this.b, (String) this.c, tLObject, (byte) 8));
                return;
            case 9:
                cm.f3(new yf5((bk5) this.b, tL_error, tLObject, (String) this.c, (byte) 4));
                return;
            case 10:
                no5 no5Var = (no5) this.b;
                if (Objects.equals(no5Var.a.e, (String) this.c)) {
                    cm.f3(new dg5(no5Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 11:
                cm.f3(new yf5((wo5) this.b, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) this.c, (byte) 7));
                return;
            case 12:
                o36 o36Var = (o36) this.b;
                String str = (String) this.c;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            cm.f3(new dn4(o36Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 26));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                x8 x8Var = (x8) this.c;
                String str2 = LaunchActivity.G1;
                cm.f3(new yf5((ee) this.b, tLObject, x8Var, tL_error, (byte) 10));
                return;
            case 14:
                i6c i6cVar = (i6c) this.c;
                String str3 = LaunchActivity.G1;
                cm.f3(new t46((LaunchActivity) this.b, tLObject, i6cVar, false, (byte) 3));
                return;
            case 15:
                cm.f3(new yf5((gh6) this.b, (TLRPC.TL_chatInviteExported) this.c, tL_error, tLObject, (byte) 12));
                return;
            case 16:
                cm.f3(new t46((bi6) this.b, tLObject, (String) this.c, false, (byte) 12));
                return;
            case 17:
                cm.f3(new t46((yh6) this.b, tLObject, (TLRPC.User) this.c, false, (byte) 15));
                return;
            case 18:
                cm.f3(new yf5((yh6) this.b, tLObject, (HashSet) this.c, tL_error, (byte) 14));
                return;
            case 19:
                ut6 ut6Var = (ut6) this.b;
                Bundle bundle = (Bundle) this.c;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    cm.f3(new t46(ut6Var, bundle, tLObject, (byte) 24));
                    return;
                } else {
                    cm.f3(new kq6(ut6Var, (byte) 2));
                    return;
                }
            case 20:
                cm.f3(new yf5((yr6) this.b, tLObject, (String) this.c, tL_error, (byte) 18));
                return;
            case 21:
                cm.f3(new t46((ys6) this.b, tL_error, (TL_account.confirmPhone) this.c, (byte) 28));
                return;
            case 22:
                cm.f3(new qs6((Object) ((tt6) this.b), tLObject, (Object) ((HashMap) this.c), (byte) 3));
                return;
            case 23:
                cm.f3(new yf5((tt6) this.b, tL_error, tLObject, (String) this.c, (byte) 22));
                return;
            case 24:
                qw6 qw6Var = (qw6) this.b;
                ow6 ow6Var = (ow6) this.c;
                synchronized (qw6Var) {
                    if (tLObject instanceof Vector) {
                        qw6Var.a(((Vector) tLObject).objects);
                    } else {
                        qw6Var.k = false;
                    }
                    qw6Var.h(ow6Var);
                }
                return;
            case 25:
                l47 l47Var = (l47) this.b;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) this.c;
                if (tL_error != null && mk4.r(tL_error.text)) {
                    l47Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 26:
                cm.f3(new qs6((Object) ((l47) this.b), tLObject, (Object) ((TLRPC.Document) this.c), (byte) 9));
                return;
            case 27:
                l47 l47Var2 = (l47) this.b;
                q65 q65Var = (q65) this.c;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    l47Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    l47Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (q65Var != null) {
                    cm.f3(q65Var);
                    return;
                }
                return;
            case 28:
                cm.f3(new qs6((pd7) this.b, (String) this.c, tLObject, (byte) 17));
                return;
            default:
                cm.f3(new qs6((Object) ((ep7) this.b), tLObject, (Object) ((ArrayList) this.c), (byte) 20));
                return;
        }
    }
}
