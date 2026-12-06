package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;
public final class qo0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public qo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.n = obj6;
        this.f = obj7;
        this.r = obj8;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        String str2 = "SERVER_ERROR";
        boolean z = true;
        Object obj = this.r;
        Object obj2 = this.f;
        Object obj3 = this.n;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        Object obj8 = this.h;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                wo0 wo0Var = (wo0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                kj0 kj0Var = (kj0) obj4;
                wo0 wo0Var2 = (wo0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    wo0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    gj0.h().c(((sv8) list.get(0)).c, new fd0(kj0Var, wo0Var2, (byte) 2));
                    gj0.h().h = new ho0(wo0Var, (byte) 1);
                    gj0 h = gj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(uic.t0);
                    e27 e27Var = new e27((byte) 7, false);
                    e27Var.T((sv8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(e27Var.q()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                mkc mkcVar = (mkc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                kj0 kj0Var2 = (kj0) obj4;
                mkc mkcVar2 = (mkc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    mkcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    gj0.h().c(((sv8) list2.get(0)).c, new fd0(kj0Var2, mkcVar2, (byte) 1));
                    gj0.h().h = new mo0(mkcVar, (byte) 2);
                    gj0 h2 = gj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(uic.t0);
                    e27 e27Var2 = new e27((byte) 7, false);
                    e27Var2.T((sv8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(e27Var2.q()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                g61 g61Var = (g61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                nvb nvbVar = (nvb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    g61Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new d92(str3, strArr, imageView, nvbVar, z2, iArr, g61Var, horizontalScrollView, zArr));
                return;
            case 3:
                h95 h95Var = (h95) obj7;
                c95 c95Var = (c95) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((e95) obj3).a;
                j75 j75Var = (j75) obj2;
                b75 b75Var = (b75) obj;
                if (h95Var.c(c95Var, tonconnectsession, str4, bArr) && ((str = c95Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    h95Var.f.sendRequestTyped(tonconnectregisterkey, new sc((byte) 0), new g85(h95Var, j75Var, b75Var, tonconnectsession, str4, bArr, c95Var));
                    return;
                }
                j75Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                h95 h95Var2 = (h95) obj7;
                b75 b75Var2 = (b75) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                c95 c95Var2 = (c95) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                j75 j75Var2 = (j75) obj;
                h95Var2.getClass();
                try {
                    ul.e3(new lf7(h95Var2, c95Var2, tonconnectsession2, str6, bArr2, h95.r(b75Var2, tonconnectsession2, str6, bArr2, c95Var2.a, c95Var2.b, c95Var2.d, tonconnectchallenge, h95Var2.f.getCurrentTime()), j75Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    ul.e3(new f85(j75Var2, h95.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                h95 h95Var3 = (h95) obj7;
                b75 b75Var3 = (b75) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                lg2 lg2Var = (lg2) obj;
                h95Var3.getClass();
                try {
                    ul.e3(new e85(h95Var3, str7, bArr3, tonconnectsession3, h95.s(b75Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, h95Var3.f.getCurrentTime()), lg2Var, b75Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    lg2Var.a(null, h95.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                h95 h95Var4 = ((c) obj8).g;
                la6 la6Var = new la6((sa6) obj7, (String) obj, (byte) 1);
                h95Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                h95Var4.f.sendRequestTyped(tonconnectcreatesession, new sc((byte) 0), new h85(h95Var4, la6Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                xv7 notificationsController = ((gk7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                xv7.l0.b(new rv7(notificationsController, (ArrayList) obj6, (qm6) obj8, (ArrayList) obj5, values));
                return;
            case 8:
                hs7 hs7Var = (hs7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                wn1 wn1Var = (wn1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                hu1 hu1Var = (hu1) obj;
                hs7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    hu1Var.b = new bv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new ck1(hs7Var, wn1Var, z, (byte) 12)), (byte) 3);
                    hu1Var.d();
                    return;
                }
                wn1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                sv8 sv8Var = (sv8) obj8;
                kj0 kj0Var3 = (kj0) obj4;
                gz4 gz4Var = (gz4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    gj0.h().c(sv8Var.c, new fd0(kj0Var3, gz4Var, (byte) 4));
                    gj0.h().h = new m3b(gz4Var, (byte) 2);
                    gj0 h3 = gj0.h();
                    k5 a3 = k5.a(uic.t0);
                    e27 e27Var3 = new e27((byte) 7, false);
                    e27Var3.T((sv8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(e27Var3.q()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    gz4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                gz4Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                sv8 sv8Var2 = (sv8) obj8;
                kj0 kj0Var4 = (kj0) obj4;
                lg2 lg2Var2 = (lg2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    gj0.h().c(sv8Var2.c, new fd0(kj0Var4, lg2Var2, (byte) 5));
                    gj0.h().h = new r3b(lg2Var2, (byte) 3);
                    gj0 h4 = gj0.h();
                    k5 a4 = k5.a(uic.t0);
                    e27 e27Var4 = new e27((byte) 7, false);
                    e27Var4.T((sv8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(e27Var4.q()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    lg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                lg2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).g0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public qo0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.h = obj;
        this.b = tL_error;
        this.c = tLObject;
        this.d = tLObject2;
        this.e = obj2;
        this.n = obj3;
        this.f = obj4;
        this.r = obj5;
    }

    public qo0(TLObject tLObject, sv8 sv8Var, kj0 kj0Var, fkc fkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = sv8Var;
        this.e = kj0Var;
        this.n = fkcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
