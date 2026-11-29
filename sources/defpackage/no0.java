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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;
public final class no0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public no0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 10;
        this.h = userInfoActivity;
        this.b = tL_error;
        this.c = tLObject;
        this.d = tL_birthday;
        this.e = userFull;
        this.n = tLObject2;
        this.f = iArr;
        this.r = arrayList;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        String str2 = "SERVER_ERROR";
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
                to0 to0Var = (to0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                gj0 gj0Var = (gj0) obj4;
                to0 to0Var2 = (to0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    to0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    dj0.h().c(((kr8) list.get(0)).c, new cd0(gj0Var, to0Var2, (byte) 2));
                    dj0.h().h = new eo0(to0Var, (byte) 1);
                    dj0 h = dj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(aec.t0);
                    si2 si2Var = new si2((byte) 9, false);
                    si2Var.T((kr8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(si2Var.u()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                rfc rfcVar = (rfc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                gj0 gj0Var2 = (gj0) obj4;
                rfc rfcVar2 = (rfc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    rfcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    dj0.h().c(((kr8) list2.get(0)).c, new cd0(gj0Var2, rfcVar2, (byte) 1));
                    dj0.h().h = new jo0(rfcVar, (byte) 2);
                    dj0 h2 = dj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(aec.t0);
                    si2 si2Var2 = new si2((byte) 9, false);
                    si2Var2.T((kr8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(si2Var2.u()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                c61 c61Var = (c61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                wqb wqbVar = (wqb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    c61Var.setEnabled(false);
                    return;
                }
                boolean z = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new m82(str3, strArr, imageView, wqbVar, z, iArr, c61Var, horizontalScrollView, zArr));
                return;
            case 3:
                s65 s65Var = (s65) obj7;
                n65 n65Var = (n65) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((p65) obj3).a;
                i45 i45Var = (i45) obj2;
                v45 v45Var = (v45) obj;
                if (s65Var.c(n65Var, tonconnectsession, str4, bArr) && ((str = n65Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    s65Var.f.sendRequestTyped(tonconnectregisterkey, new lc((byte) 0), new r55(s65Var, i45Var, v45Var, tonconnectsession, str4, bArr, n65Var));
                    return;
                }
                i45Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                s65 s65Var2 = (s65) obj7;
                v45 v45Var2 = (v45) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                n65 n65Var2 = (n65) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                i45 i45Var2 = (i45) obj;
                s65Var2.getClass();
                try {
                    hm.c3(new vc7(s65Var2, n65Var2, tonconnectsession2, str6, bArr2, s65.r(v45Var2, tonconnectsession2, str6, bArr2, n65Var2.a, n65Var2.b, n65Var2.d, tonconnectchallenge, s65Var2.f.getCurrentTime()), i45Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    hm.c3(new q55(i45Var2, s65.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                s65 s65Var3 = (s65) obj7;
                v45 v45Var3 = (v45) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                wf2 wf2Var = (wf2) obj;
                s65Var3.getClass();
                try {
                    hm.c3(new p55(s65Var3, str7, bArr3, tonconnectsession3, s65.s(v45Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, s65Var3.f.getCurrentTime()), wf2Var, v45Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    wf2Var.a(null, s65.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                s65 s65Var4 = ((c) obj8).g;
                v76 v76Var = new v76((c86) obj7, (String) obj, (byte) 1);
                s65Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                s65Var4.f.sendRequestTyped(tonconnectcreatesession, new lc((byte) 0), new s55(s65Var4, v76Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                nr7 notificationsController = ((nh7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                nr7.l0.c(new hr7(notificationsController, (ArrayList) obj6, (zj6) obj8, (ArrayList) obj5, values));
                return;
            case 8:
                TLObject tLObject3 = (TLObject) obj6;
                kr8 kr8Var = (kr8) obj8;
                gj0 gj0Var3 = (gj0) obj4;
                ax4 ax4Var = (ax4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    dj0.h().c(kr8Var.c, new cd0(gj0Var3, ax4Var, (byte) 4));
                    dj0.h().h = new sya(ax4Var, (byte) 2);
                    dj0 h3 = dj0.h();
                    k5 a3 = k5.a(aec.t0);
                    si2 si2Var3 = new si2((byte) 9, false);
                    si2Var3.T((kr8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(si2Var3.u()));
                    return;
                }
                boolean z2 = tLObject3 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z2) {
                    ax4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error3 != null) {
                    str2 = tL_error3.text;
                }
                ax4Var.a(bool, str2);
                return;
            case 9:
                TLObject tLObject4 = (TLObject) obj6;
                kr8 kr8Var2 = (kr8) obj8;
                gj0 gj0Var4 = (gj0) obj4;
                wf2 wf2Var2 = (wf2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    dj0.h().c(kr8Var2.c, new cd0(gj0Var4, wf2Var2, (byte) 5));
                    dj0.h().h = new xya(wf2Var2, (byte) 3);
                    dj0 h4 = dj0.h();
                    k5 a4 = k5.a(aec.t0);
                    si2 si2Var4 = new si2((byte) 9, false);
                    si2Var4.T((kr8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(si2Var4.u()));
                    return;
                }
                boolean z3 = tLObject4 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z3) {
                    wf2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                wf2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).g0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public no0(TLObject tLObject, kr8 kr8Var, gj0 gj0Var, kfc kfcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = kr8Var;
        this.e = gj0Var;
        this.n = kfcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }

    public no0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
}
