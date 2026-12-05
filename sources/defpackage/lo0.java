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
public final class lo0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public lo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
                ro0 ro0Var = (ro0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                fj0 fj0Var = (fj0) obj4;
                ro0 ro0Var2 = (ro0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    ro0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    bj0.h().c(((nv8) list.get(0)).c, new ad0(fj0Var, ro0Var2, (byte) 2));
                    bj0.h().h = new co0(ro0Var, (byte) 1);
                    bj0 h = bj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(nic.t0);
                    y17 y17Var = new y17((byte) 7, false);
                    y17Var.V((nv8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(y17Var.v()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                fkc fkcVar = (fkc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                fj0 fj0Var2 = (fj0) obj4;
                fkc fkcVar2 = (fkc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    fkcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    bj0.h().c(((nv8) list2.get(0)).c, new ad0(fj0Var2, fkcVar2, (byte) 1));
                    bj0.h().h = new ho0(fkcVar, (byte) 2);
                    bj0 h2 = bj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(nic.t0);
                    y17 y17Var2 = new y17((byte) 7, false);
                    y17Var2.V((nv8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(y17Var2.v()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                b61 b61Var = (b61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                hvb hvbVar = (hvb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    b61Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new y82(str3, strArr, imageView, hvbVar, z2, iArr, b61Var, horizontalScrollView, zArr));
                return;
            case 3:
                b95 b95Var = (b95) obj7;
                w85 w85Var = (w85) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((y85) obj3).a;
                d75 d75Var = (d75) obj2;
                v65 v65Var = (v65) obj;
                if (b95Var.c(w85Var, tonconnectsession, str4, bArr) && ((str = w85Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    b95Var.f.sendRequestTyped(tonconnectregisterkey, new qc((byte) 0), new a85(b95Var, d75Var, v65Var, tonconnectsession, str4, bArr, w85Var));
                    return;
                }
                d75Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                b95 b95Var2 = (b95) obj7;
                v65 v65Var2 = (v65) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                w85 w85Var2 = (w85) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                d75 d75Var2 = (d75) obj;
                b95Var2.getClass();
                try {
                    pl.e3(new gf7(b95Var2, w85Var2, tonconnectsession2, str6, bArr2, b95.r(v65Var2, tonconnectsession2, str6, bArr2, w85Var2.a, w85Var2.b, w85Var2.d, tonconnectchallenge, b95Var2.f.getCurrentTime()), d75Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    pl.e3(new z75(d75Var2, b95.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                b95 b95Var3 = (b95) obj7;
                v65 v65Var3 = (v65) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                gg2 gg2Var = (gg2) obj;
                b95Var3.getClass();
                try {
                    pl.e3(new y75(b95Var3, str7, bArr3, tonconnectsession3, b95.s(v65Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, b95Var3.f.getCurrentTime()), gg2Var, v65Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    gg2Var.a(null, b95.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                b95 b95Var4 = ((c) obj8).g;
                ga6 ga6Var = new ga6((na6) obj7, (String) obj, (byte) 1);
                b95Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                b95Var4.f.sendRequestTyped(tonconnectcreatesession, new qc((byte) 0), new b85(b95Var4, ga6Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                qv7 notificationsController = ((ak7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                qv7.l0.b(new kv7(notificationsController, (ArrayList) obj6, (lm6) obj8, (ArrayList) obj5, values));
                return;
            case 8:
                bs7 bs7Var = (bs7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                qn1 qn1Var = (qn1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                cu1 cu1Var = (cu1) obj;
                bs7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    cu1Var.b = new wu2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new wj1(bs7Var, qn1Var, z, (byte) 11)), (byte) 3);
                    cu1Var.d();
                    return;
                }
                qn1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                nv8 nv8Var = (nv8) obj8;
                fj0 fj0Var3 = (fj0) obj4;
                az4 az4Var = (az4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    bj0.h().c(nv8Var.c, new ad0(fj0Var3, az4Var, (byte) 4));
                    bj0.h().h = new d3b(az4Var, (byte) 2);
                    bj0 h3 = bj0.h();
                    k5 a3 = k5.a(nic.t0);
                    y17 y17Var3 = new y17((byte) 7, false);
                    y17Var3.V((nv8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(y17Var3.v()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    az4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                az4Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                nv8 nv8Var2 = (nv8) obj8;
                fj0 fj0Var4 = (fj0) obj4;
                gg2 gg2Var2 = (gg2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    bj0.h().c(nv8Var2.c, new ad0(fj0Var4, gg2Var2, (byte) 5));
                    bj0.h().h = new i3b(gg2Var2, (byte) 3);
                    bj0 h4 = bj0.h();
                    k5 a4 = k5.a(nic.t0);
                    y17 y17Var4 = new y17((byte) 7, false);
                    y17Var4.V((nv8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(y17Var4.v()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    gg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                gg2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).g0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public lo0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public lo0(TLObject tLObject, nv8 nv8Var, fj0 fj0Var, yjc yjcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = nv8Var;
        this.e = fj0Var;
        this.n = yjcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
