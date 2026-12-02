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
public final class ko0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ko0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
                qo0 qo0Var = (qo0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                ej0 ej0Var = (ej0) obj4;
                qo0 qo0Var2 = (qo0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    qo0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    aj0.h().c(((gu8) list.get(0)).c, new zc0(ej0Var, qo0Var2, (byte) 2));
                    aj0.h().h = new bo0(qo0Var, (byte) 1);
                    aj0 h = aj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(ygc.t0);
                    n17 n17Var = new n17((byte) 7, false);
                    n17Var.V((gu8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(n17Var.t()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                qic qicVar = (qic) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                ej0 ej0Var2 = (ej0) obj4;
                qic qicVar2 = (qic) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    qicVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    aj0.h().c(((gu8) list2.get(0)).c, new zc0(ej0Var2, qicVar2, (byte) 1));
                    aj0.h().h = new go0(qicVar, (byte) 2);
                    aj0 h2 = aj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(ygc.t0);
                    n17 n17Var2 = new n17((byte) 7, false);
                    n17Var2.V((gu8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(n17Var2.t()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                a61 a61Var = (a61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                stb stbVar = (stb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    a61Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new y82(str3, strArr, imageView, stbVar, z2, iArr, a61Var, horizontalScrollView, zArr));
                return;
            case 3:
                s85 s85Var = (s85) obj7;
                n85 n85Var = (n85) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((p85) obj3).a;
                u65 u65Var = (u65) obj2;
                m65 m65Var = (m65) obj;
                if (s85Var.c(n85Var, tonconnectsession, str4, bArr) && ((str = n85Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    s85Var.f.sendRequestTyped(tonconnectregisterkey, new pc((byte) 0), new r75(s85Var, u65Var, m65Var, tonconnectsession, str4, bArr, n85Var));
                    return;
                }
                u65Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                s85 s85Var2 = (s85) obj7;
                m65 m65Var2 = (m65) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                n85 n85Var2 = (n85) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                u65 u65Var2 = (u65) obj;
                s85Var2.getClass();
                try {
                    ol.d3(new ve7(s85Var2, n85Var2, tonconnectsession2, str6, bArr2, s85.r(m65Var2, tonconnectsession2, str6, bArr2, n85Var2.a, n85Var2.b, n85Var2.d, tonconnectchallenge, s85Var2.f.getCurrentTime()), u65Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    ol.d3(new q75(u65Var2, s85.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                s85 s85Var3 = (s85) obj7;
                m65 m65Var3 = (m65) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                gg2 gg2Var = (gg2) obj;
                s85Var3.getClass();
                try {
                    ol.d3(new p75(s85Var3, str7, bArr3, tonconnectsession3, s85.s(m65Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, s85Var3.f.getCurrentTime()), gg2Var, m65Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    gg2Var.a(null, s85.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                s85 s85Var4 = ((c) obj8).g;
                v96 v96Var = new v96((ca6) obj7, (String) obj, (byte) 1);
                s85Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                s85Var4.f.sendRequestTyped(tonconnectcreatesession, new pc((byte) 0), new s75(s85Var4, v96Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                fu7 notificationsController = ((pj7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().i4((ArrayList) obj4, true);
                notificationsController.getMessagesController().b4((ArrayList) obj3, true);
                notificationsController.getMessagesController().f4((ArrayList) obj2);
                fu7.l0.c(new zt7(notificationsController, (ArrayList) obj6, (am6) obj8, (ArrayList) obj5, values));
                return;
            case 8:
                gr7 gr7Var = (gr7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                qn1 qn1Var = (qn1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                cu1 cu1Var = (cu1) obj;
                gr7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    cu1Var.b = new wu2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new wj1(gr7Var, qn1Var, z, (byte) 10)), (byte) 3);
                    cu1Var.d();
                    return;
                }
                qn1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                gu8 gu8Var = (gu8) obj8;
                ej0 ej0Var3 = (ej0) obj4;
                ry4 ry4Var = (ry4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    aj0.h().c(gu8Var.c, new zc0(ej0Var3, ry4Var, (byte) 4));
                    aj0.h().h = new q1b(ry4Var, (byte) 2);
                    aj0 h3 = aj0.h();
                    k5 a3 = k5.a(ygc.t0);
                    n17 n17Var3 = new n17((byte) 7, false);
                    n17Var3.V((gu8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(n17Var3.t()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    ry4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                ry4Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                gu8 gu8Var2 = (gu8) obj8;
                ej0 ej0Var4 = (ej0) obj4;
                gg2 gg2Var2 = (gg2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    aj0.h().c(gu8Var2.c, new zc0(ej0Var4, gg2Var2, (byte) 5));
                    aj0.h().h = new v1b(gg2Var2, (byte) 3);
                    aj0 h4 = aj0.h();
                    k5 a4 = k5.a(ygc.t0);
                    n17 n17Var4 = new n17((byte) 7, false);
                    n17Var4.V((gu8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(n17Var4.t()));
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

    public ko0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public ko0(TLObject tLObject, gu8 gu8Var, ej0 ej0Var, jic jicVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = gu8Var;
        this.e = ej0Var;
        this.n = jicVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
