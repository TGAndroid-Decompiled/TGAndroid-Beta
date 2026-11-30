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
public final class nn0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public nn0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
                tn0 tn0Var = (tn0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                gi0 gi0Var = (gi0) obj4;
                tn0 tn0Var2 = (tn0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    tn0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    di0.h().c(((ls8) list.get(0)).c, new cc0(gi0Var, tn0Var2, (byte) 2));
                    di0.h().h = new en0(tn0Var, (byte) 1);
                    di0 h = di0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(wec.t0);
                    vz6 vz6Var = new vz6((byte) 7, false);
                    vz6Var.O((ls8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(vz6Var.e()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                ngc ngcVar = (ngc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                gi0 gi0Var2 = (gi0) obj4;
                ngc ngcVar2 = (ngc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    ngcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    di0.h().c(((ls8) list2.get(0)).c, new cc0(gi0Var2, ngcVar2, (byte) 1));
                    di0.h().h = new jn0(ngcVar, (byte) 2);
                    di0 h2 = di0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(wec.t0);
                    vz6 vz6Var2 = new vz6((byte) 7, false);
                    vz6Var2.O((ls8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(vz6Var2.e()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                d51 d51Var = (d51) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                trb trbVar = (trb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    d51Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new q72(str3, strArr, imageView, trbVar, z2, iArr, d51Var, horizontalScrollView, zArr));
                return;
            case 3:
                a75 a75Var = (a75) obj7;
                v65 v65Var = (v65) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((x65) obj3).a;
                c55 c55Var = (c55) obj2;
                u45 u45Var = (u45) obj;
                if (a75Var.c(v65Var, tonconnectsession, str4, bArr) && ((str = v65Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    a75Var.f.sendRequestTyped(tonconnectregisterkey, new ic((byte) 0), new z55(a75Var, c55Var, u45Var, tonconnectsession, str4, bArr, v65Var));
                    return;
                }
                c55Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                a75 a75Var2 = (a75) obj7;
                u45 u45Var2 = (u45) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                v65 v65Var2 = (v65) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                c55 c55Var2 = (c55) obj;
                a75Var2.getClass();
                try {
                    hl.d3(new bd7(a75Var2, v65Var2, tonconnectsession2, str6, bArr2, a75.r(u45Var2, tonconnectsession2, str6, bArr2, v65Var2.a, v65Var2.b, v65Var2.d, tonconnectchallenge, a75Var2.f.getCurrentTime()), c55Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    hl.d3(new y55(c55Var2, a75.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                a75 a75Var3 = (a75) obj7;
                u45 u45Var3 = (u45) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                af2 af2Var = (af2) obj;
                a75Var3.getClass();
                try {
                    hl.d3(new x55(a75Var3, str7, bArr3, tonconnectsession3, a75.s(u45Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, a75Var3.f.getCurrentTime()), af2Var, u45Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    af2Var.a(null, a75.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                a75 a75Var4 = ((c) obj8).g;
                e86 e86Var = new e86((k86) obj7, (String) obj, (byte) 1);
                a75Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                a75Var4.f.sendRequestTyped(tonconnectcreatesession, new ic((byte) 0), new a65(a75Var4, e86Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                ls7 notificationsController = ((uh7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().j4((ArrayList) obj4, true);
                notificationsController.getMessagesController().c4((ArrayList) obj3, true);
                notificationsController.getMessagesController().g4((ArrayList) obj2);
                ls7.l0.c(new fs7(notificationsController, (ArrayList) obj6, (ik6) obj8, (ArrayList) obj5, values));
                return;
            case 8:
                np7 np7Var = (np7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                rm1 rm1Var = (rm1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                dt1 dt1Var = (dt1) obj;
                np7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    dt1Var.b = new kt2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new xi1(np7Var, rm1Var, z, (byte) 10)), (byte) 3);
                    dt1Var.d();
                    return;
                }
                rm1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                ls8 ls8Var = (ls8) obj8;
                gi0 gi0Var3 = (gi0) obj4;
                ax4 ax4Var = (ax4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    di0.h().c(ls8Var.c, new cc0(gi0Var3, ax4Var, (byte) 4));
                    di0.h().h = new sza(ax4Var, (byte) 2);
                    di0 h3 = di0.h();
                    k5 a3 = k5.a(wec.t0);
                    vz6 vz6Var3 = new vz6((byte) 7, false);
                    vz6Var3.O((ls8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(vz6Var3.e()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    ax4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                ax4Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                ls8 ls8Var2 = (ls8) obj8;
                gi0 gi0Var4 = (gi0) obj4;
                af2 af2Var2 = (af2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    di0.h().c(ls8Var2.c, new cc0(gi0Var4, af2Var2, (byte) 5));
                    di0.h().h = new xza(af2Var2, (byte) 3);
                    di0 h4 = di0.h();
                    k5 a4 = k5.a(wec.t0);
                    vz6 vz6Var4 = new vz6((byte) 7, false);
                    vz6Var4.O((ls8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(vz6Var4.e()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    af2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                af2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).f0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public nn0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public nn0(TLObject tLObject, ls8 ls8Var, gi0 gi0Var, ggc ggcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = ls8Var;
        this.e = gi0Var;
        this.n = ggcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
