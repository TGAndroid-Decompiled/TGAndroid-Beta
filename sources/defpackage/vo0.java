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
public final class vo0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public vo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
                bp0 bp0Var = (bp0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                pj0 pj0Var = (pj0) obj4;
                bp0 bp0Var2 = (bp0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    bp0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    lj0.h().c(((xw8) list.get(0)).c, new kd0(pj0Var, bp0Var2, (byte) 2));
                    lj0.h().h = new mo0(bp0Var, (byte) 1);
                    lj0 h = lj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(njc.t0);
                    i37 i37Var = new i37((byte) 7, false);
                    i37Var.T((xw8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(i37Var.f()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                glc glcVar = (glc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                pj0 pj0Var2 = (pj0) obj4;
                glc glcVar2 = (glc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    glcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    lj0.h().c(((xw8) list2.get(0)).c, new kd0(pj0Var2, glcVar2, (byte) 1));
                    lj0.h().h = new ro0(glcVar, (byte) 2);
                    lj0 h2 = lj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(njc.t0);
                    i37 i37Var2 = new i37((byte) 7, false);
                    i37Var2.T((xw8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(i37Var2.f()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                l61 l61Var = (l61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                iwb iwbVar = (iwb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    l61Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new h92(str3, strArr, imageView, iwbVar, z2, iArr, l61Var, horizontalScrollView, zArr));
                return;
            case 3:
                ma5 ma5Var = (ma5) obj7;
                ha5 ha5Var = (ha5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((ja5) obj3).a;
                u75 u75Var = (u75) obj2;
                h85 h85Var = (h85) obj;
                if (ma5Var.c(ha5Var, tonconnectsession, str4, bArr) && ((str = ha5Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    ma5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new l95(ma5Var, u75Var, h85Var, tonconnectsession, str4, bArr, ha5Var));
                    return;
                }
                u75Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                ma5 ma5Var2 = (ma5) obj7;
                h85 h85Var2 = (h85) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                ha5 ha5Var2 = (ha5) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                u75 u75Var2 = (u75) obj;
                ma5Var2.getClass();
                try {
                    bm.f3(new rg7(ma5Var2, ha5Var2, tonconnectsession2, str6, bArr2, ma5.r(h85Var2, tonconnectsession2, str6, bArr2, ha5Var2.a, ha5Var2.b, ha5Var2.d, tonconnectchallenge, ma5Var2.f.getCurrentTime()), u75Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    bm.f3(new k95(u75Var2, ma5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                ma5 ma5Var3 = (ma5) obj7;
                h85 h85Var3 = (h85) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                pg2 pg2Var = (pg2) obj;
                ma5Var3.getClass();
                try {
                    bm.f3(new j95(ma5Var3, str7, bArr3, tonconnectsession3, ma5.s(h85Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, ma5Var3.f.getCurrentTime()), pg2Var, h85Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    pg2Var.a(null, ma5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                ma5 ma5Var4 = ((c) obj8).g;
                rb6 rb6Var = new rb6((xb6) obj7, (String) obj, (byte) 1);
                ma5Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                ma5Var4.f.sendRequestTyped(tonconnectcreatesession, new tc((byte) 0), new m95(ma5Var4, rb6Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                cx7 notificationsController = ((ml7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                cx7.l0.b(new ww7(notificationsController, (ArrayList) obj6, (wn6) obj8, (ArrayList) obj5, values));
                return;
            case 8:
                nt7 nt7Var = (nt7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                bo1 bo1Var = (bo1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                lu1 lu1Var = (lu1) obj;
                nt7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    lu1Var.b = new gv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new ik1(nt7Var, bo1Var, z, (byte) 12)), (byte) 3);
                    lu1Var.d();
                    return;
                }
                bo1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                xw8 xw8Var = (xw8) obj8;
                pj0 pj0Var3 = (pj0) obj4;
                kz4 kz4Var = (kz4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    lj0.h().c(xw8Var.c, new kd0(pj0Var3, kz4Var, (byte) 4));
                    lj0.h().h = new h4b(kz4Var, (byte) 2);
                    lj0 h3 = lj0.h();
                    k5 a3 = k5.a(njc.t0);
                    i37 i37Var3 = new i37((byte) 7, false);
                    i37Var3.T((xw8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(i37Var3.f()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    kz4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                kz4Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                xw8 xw8Var2 = (xw8) obj8;
                pj0 pj0Var4 = (pj0) obj4;
                pg2 pg2Var2 = (pg2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    lj0.h().c(xw8Var2.c, new kd0(pj0Var4, pg2Var2, (byte) 5));
                    lj0.h().h = new m4b(pg2Var2, (byte) 3);
                    lj0 h4 = lj0.h();
                    k5 a4 = k5.a(njc.t0);
                    i37 i37Var4 = new i37((byte) 7, false);
                    i37Var4.T((xw8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(i37Var4.f()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    pg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                pg2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).g0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public vo0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public vo0(TLObject tLObject, xw8 xw8Var, pj0 pj0Var, zkc zkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = xw8Var;
        this.e = pj0Var;
        this.n = zkcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
