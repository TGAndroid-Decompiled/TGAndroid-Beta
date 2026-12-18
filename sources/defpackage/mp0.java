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
public final class mp0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public mp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
                sp0 sp0Var = (sp0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                bk0 bk0Var = (bk0) obj4;
                sp0 sp0Var2 = (sp0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    sp0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    yj0.h().c(((n49) list.get(0)).c, new wd0(bk0Var, sp0Var2, (byte) 2));
                    yj0.h().h = new dp0(sp0Var, (byte) 1);
                    yj0 h = yj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(ztc.w0);
                    ?? obj9 = new Object();
                    obj9.W((n49) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(obj9.o()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                yvc yvcVar = (yvc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                bk0 bk0Var2 = (bk0) obj4;
                yvc yvcVar2 = (yvc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    yvcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    yj0.h().c(((n49) list2.get(0)).c, new wd0(bk0Var2, yvcVar2, (byte) 1));
                    yj0.h().h = new ip0(yvcVar, (byte) 2);
                    yj0 h2 = yj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(ztc.w0);
                    ?? obj10 = new Object();
                    obj10.W((n49) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(obj10.o()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                f71 f71Var = (f71) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                f6c f6cVar = (f6c) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    f71Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new ia2(str3, strArr, imageView, f6cVar, z2, iArr, f71Var, horizontalScrollView, zArr));
                return;
            case 3:
                wf5 wf5Var = (wf5) obj7;
                rf5 rf5Var = (rf5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((tf5) obj3).a;
                cd5 cd5Var = (cd5) obj2;
                pd5 pd5Var = (pd5) obj;
                if (wf5Var.c(rf5Var, tonconnectsession, str4, bArr) && ((str = rf5Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    wf5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new ue5(wf5Var, cd5Var, pd5Var, tonconnectsession, str4, bArr, rf5Var));
                    return;
                }
                cd5Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                wf5 wf5Var2 = (wf5) obj7;
                pd5 pd5Var2 = (pd5) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                rf5 rf5Var2 = (rf5) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                cd5 cd5Var2 = (cd5) obj;
                wf5Var2.getClass();
                try {
                    cm.f3(new wm7(wf5Var2, rf5Var2, tonconnectsession2, str6, bArr2, wf5.r(pd5Var2, tonconnectsession2, str6, bArr2, rf5Var2.a, rf5Var2.b, rf5Var2.d, tonconnectchallenge, wf5Var2.f.getCurrentTime()), cd5Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    cm.f3(new te5(cd5Var2, wf5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                wf5 wf5Var3 = (wf5) obj7;
                pd5 pd5Var3 = (pd5) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                ai2 ai2Var = (ai2) obj;
                wf5Var3.getClass();
                try {
                    cm.f3(new se5(wf5Var3, str7, bArr3, tonconnectsession3, wf5.s(pd5Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, wf5Var3.f.getCurrentTime()), ai2Var, pd5Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    ai2Var.a(null, wf5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                wf5 wf5Var4 = ((c) obj8).g;
                vh6 vh6Var = new vh6((bi6) obj7, (String) obj, (byte) 1);
                wf5Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                wf5Var4.f.sendRequestTyped(tonconnectcreatesession, new tc((byte) 0), new ve5(wf5Var4, vh6Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                t38 notificationsController = ((sr7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                t38.o0.b(new q65(notificationsController, (ArrayList) obj6, (cu6) obj8, (ArrayList) obj5, values, (byte) 29));
                return;
            case 8:
                e08 e08Var = (e08) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                so1 so1Var = (so1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                zu1 zu1Var = (zu1) obj;
                e08Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    zu1Var.b = new ww2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new el1(e08Var, so1Var, z, (byte) 12)), (byte) 3);
                    zu1Var.d();
                    return;
                }
                so1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                n49 n49Var = (n49) obj8;
                bk0 bk0Var3 = (bk0) obj4;
                c45 c45Var = (c45) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    yj0.h().c(n49Var.c, new wd0(bk0Var3, c45Var, (byte) 4));
                    yj0.h().h = new pdb(c45Var, (byte) 2);
                    yj0 h3 = yj0.h();
                    k5 a3 = k5.a(ztc.w0);
                    ?? obj11 = new Object();
                    obj11.W((n49) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(obj11.o()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    c45Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                c45Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                n49 n49Var2 = (n49) obj8;
                bk0 bk0Var4 = (bk0) obj4;
                ai2 ai2Var2 = (ai2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    yj0.h().c(n49Var2.c, new wd0(bk0Var4, ai2Var2, (byte) 5));
                    yj0.h().h = new udb(ai2Var2, (byte) 3);
                    yj0 h4 = yj0.h();
                    k5 a4 = k5.a(ztc.w0);
                    ?? obj12 = new Object();
                    obj12.W((n49) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(obj12.o()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    ai2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                ai2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).n0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public mp0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public mp0(TLObject tLObject, n49 n49Var, bk0 bk0Var, rvc rvcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = n49Var;
        this.e = bk0Var;
        this.n = rvcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
