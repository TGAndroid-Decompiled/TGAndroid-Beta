package defpackage;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_getGiveawayInfo;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getPremiumGiftCodeOptions;
import org.telegram.tlgen.TLMethod_premium_applyBoost;
import org.telegram.ui.ActionBar.e;
public abstract class vo0 {
    public static HashMap a;

    public static void a(long j, List list, cqc cqcVar, cqc cqcVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
        pk7 u1 = pk7.u1(znc.t0);
        TLMethod_premium_applyBoost tLMethod_premium_applyBoost = new TLMethod_premium_applyBoost();
        tLMethod_premium_applyBoost.peer = u1.l1(-j);
        tLMethod_premium_applyBoost.flags |= 1;
        tLMethod_premium_applyBoost.slots.addAll(list);
        connectionsManager.sendRequest(tLMethod_premium_applyBoost, new mo0(cqcVar2, u1, cqcVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) pk7.u1(znc.t0).n4.L0.f();
    }

    public static ArrayList c(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) it.next();
            String str = tL_premiumGiftCodeOption.store_product;
            if (tL_premiumGiftCodeOption.users == i) {
                arrayList.add(tL_premiumGiftCodeOption);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) it2.next();
                if (tL_premiumGiftCodeOption2.users == 1) {
                    arrayList.add(tL_premiumGiftCodeOption2);
                }
            }
        }
        return arrayList;
    }

    public static List d(ArrayList arrayList) {
        if (j()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                if (tL_premiumGiftCodeOption.store_product != null) {
                    arrayList2.add(tL_premiumGiftCodeOption);
                }
            }
            return arrayList2;
        }
        return arrayList;
    }

    public static void e(fc7 fc7Var, cqc cqcVar, cqc cqcVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
        pk7 u1 = pk7.u1(znc.t0);
        TLMethod_payments_getGiveawayInfo tLMethod_payments_getGiveawayInfo = new TLMethod_payments_getGiveawayInfo();
        tLMethod_payments_getGiveawayInfo.msg_id = fc7Var.i1();
        tLMethod_payments_getGiveawayInfo.peer = u1.l1(fc7.F1(fc7Var.k.peer_id));
        connectionsManager.sendRequest(tLMethod_payments_getGiveawayInfo, new oo0(cqcVar2, cqcVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        pk7 u1 = pk7.u1(znc.t0);
        ArrayList arrayList2 = u1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i);
            if (qi3.y(dialog.id) && bf2.R(u1.M0(Long.valueOf(-dialog.id)))) {
                long j2 = dialog.id;
                if ((-j2) != j) {
                    arrayList.add(u1.l1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return pk7.u1(znc.t0).n4.O0.f();
    }

    public static int h() {
        return (int) pk7.u1(znc.t0).n4.M0.f();
    }

    public static long i() {
        return pk7.u1(znc.t0).n4.P0.f();
    }

    public static boolean j() {
        if (l21.b()) {
            return false;
        }
        return mj0.h().j();
    }

    public static boolean k() {
        if (pk7.u1(znc.t0).n4.L0.f() > 0) {
            return true;
        }
        return false;
    }

    public static int l(int i, TLRPC.Chat chat, cqc cqcVar) {
        Pair pair;
        if (chat == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                cqcVar.a(list);
                return -1;
            }
        }
        pk7 u1 = pk7.u1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        TLMethod_payments_getPremiumGiftCodeOptions tLMethod_payments_getPremiumGiftCodeOptions = new TLMethod_payments_getPremiumGiftCodeOptions();
        if (chat != null) {
            tLMethod_payments_getPremiumGiftCodeOptions.boost_peer = u1.l1(-chat.id);
        }
        return connectionsManager.sendRequest(tLMethod_payments_getPremiumGiftCodeOptions, new aj7(chat, i, cqcVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption, TLRPC.Chat chat, TLRPC.TL_textWithEntities tL_textWithEntities, e eVar, cqc cqcVar, cqc cqcVar2) {
        int i = znc.t0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = znc.t0;
        if (!j) {
            pk7 u1 = pk7.u1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
            TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = new TLRPC.TL_inputStorePaymentPremiumGiftCode();
            tL_inputStorePaymentPremiumGiftCode.users = new ArrayList<>();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.User) {
                    tL_inputStorePaymentPremiumGiftCode.users.add(u1.s1((TLRPC.User) tLObject));
                }
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputStorePaymentPremiumGiftCode.flags |= 2;
                tL_inputStorePaymentPremiumGiftCode.message = tL_textWithEntities;
            }
            if (chat != null) {
                tL_inputStorePaymentPremiumGiftCode.flags |= 1;
                tL_inputStorePaymentPremiumGiftCode.boost_peer = u1.l1(-chat.id);
            }
            tL_inputStorePaymentPremiumGiftCode.currency = tL_premiumGiftCodeOption.currency;
            tL_inputStorePaymentPremiumGiftCode.amount = tL_premiumGiftCodeOption.amount;
            tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiftCode;
            tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption;
            JSONObject u = by0.u(eVar.getResourceProvider(), false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftCode;
            connectionsManager.sendRequest(tLMethod_payments_getPaymentForm, new po0(cqcVar2, u1, tL_inputInvoicePremiumGiftCode, eVar, cqcVar, (byte) 1));
            return;
        }
        pk7 u12 = pk7.u1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(znc.t0);
        TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode2 = new TLRPC.TL_inputStorePaymentPremiumGiftCode();
        tL_inputStorePaymentPremiumGiftCode2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject2 = (TLObject) obj2;
            if (tLObject2 instanceof TLRPC.User) {
                tL_inputStorePaymentPremiumGiftCode2.users.add(u12.s1((TLRPC.User) tLObject2));
            }
        }
        if (chat != null) {
            tL_inputStorePaymentPremiumGiftCode2.flags = 1;
            tL_inputStorePaymentPremiumGiftCode2.boost_peer = u12.l1(-chat.id);
        }
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputStorePaymentPremiumGiftCode2.flags |= 2;
            tL_inputStorePaymentPremiumGiftCode2.message = tL_textWithEntities;
        }
        ?? obj3 = new Object();
        obj3.b = "inapp";
        obj3.a = tL_premiumGiftCodeOption.store_product;
        mj0.h().o(Arrays.asList(obj3.a()), new ei(tL_inputStorePaymentPremiumGiftCode2, tL_premiumGiftCodeOption, connectionsManager2, cqcVar2, cqcVar, eVar, (byte) 2));
    }

    public static int n(long j) {
        if (j < System.currentTimeMillis() + 120000) {
            j = System.currentTimeMillis() + 120000;
        }
        return (int) (j / 1000);
    }

    public static void o(int i, ArrayList arrayList) {
        HashMap hashMap = a;
        if (hashMap == null) {
            hashMap = new HashMap();
            a = hashMap;
        }
        hashMap.put(Integer.valueOf(i), new Pair(Long.valueOf(System.currentTimeMillis()), arrayList));
    }
}
