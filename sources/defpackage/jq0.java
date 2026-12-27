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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class jq0 {
    public static HashMap a;

    public static void a(long j, List list, qhe qheVar, qhe qheVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
        kq7 w1 = kq7.w1(mfe.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.slots = new ArrayList<>();
        tLMethod.peer = w1.n1(-j);
        tLMethod.flags |= 1;
        tLMethod.slots.addAll(list);
        connectionsManager.sendRequest(tLMethod, new aq0(qheVar2, w1, qheVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) kq7.w1(mfe.w0).r4.N0.f();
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

    public static void e(vh7 vh7Var, qhe qheVar, qhe qheVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
        kq7 w1 = kq7.w1(mfe.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = vh7Var.i1();
        tLMethod.peer = w1.n1(vh7.F1(vh7Var.k.peer_id));
        connectionsManager.sendRequest(tLMethod, new cq0(qheVar2, qheVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        kq7 w1 = kq7.w1(mfe.w0);
        ArrayList arrayList2 = w1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i);
            if (dm3.y(dialog.id) && yg2.R(w1.O0(Long.valueOf(-dialog.id)))) {
                long j2 = dialog.id;
                if ((-j2) != j) {
                    arrayList.add(w1.n1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return kq7.w1(mfe.w0).r4.Q0.f();
    }

    public static int h() {
        return (int) kq7.w1(mfe.w0).r4.O0.f();
    }

    public static long i() {
        return kq7.w1(mfe.w0).r4.R0.f();
    }

    public static boolean j() {
        if (a41.b()) {
            return false;
        }
        return vk0.h().j();
    }

    public static boolean k() {
        if (kq7.w1(mfe.w0).r4.N0.f() > 0) {
            return true;
        }
        return false;
    }

    public static int l(int i, TLRPC.Chat chat, qhe qheVar) {
        Pair pair;
        if (chat == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                qheVar.a(list);
                return -1;
            }
        }
        kq7 w1 = kq7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ?? tLMethod = new TLMethod();
        if (chat != null) {
            tLMethod.boost_peer = w1.n1(-chat.id);
        }
        return connectionsManager.sendRequest(tLMethod, new wo7(chat, i, qheVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption, TLRPC.Chat chat, TLRPC.TL_textWithEntities tL_textWithEntities, e eVar, qhe qheVar, qhe qheVar2) {
        int i = mfe.w0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = mfe.w0;
        if (!j) {
            kq7 w1 = kq7.w1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
            ?? tLMethod = new TLMethod();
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
                    tL_inputStorePaymentPremiumGiftCode.users.add(w1.u1((TLRPC.User) tLObject));
                }
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputStorePaymentPremiumGiftCode.flags |= 2;
                tL_inputStorePaymentPremiumGiftCode.message = tL_textWithEntities;
            }
            if (chat != null) {
                tL_inputStorePaymentPremiumGiftCode.flags |= 1;
                tL_inputStorePaymentPremiumGiftCode.boost_peer = w1.n1(-chat.id);
            }
            tL_inputStorePaymentPremiumGiftCode.currency = tL_premiumGiftCodeOption.currency;
            tL_inputStorePaymentPremiumGiftCode.amount = tL_premiumGiftCodeOption.amount;
            tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiftCode;
            tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption;
            JSONObject u = nz0.u(eVar.getResourceProvider(), false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            tLMethod.invoice = tL_inputInvoicePremiumGiftCode;
            connectionsManager.sendRequest(tLMethod, new dq0(qheVar2, w1, tL_inputInvoicePremiumGiftCode, eVar, qheVar, (byte) 1));
            return;
        }
        kq7 w12 = kq7.w1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(mfe.w0);
        TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode2 = new TLRPC.TL_inputStorePaymentPremiumGiftCode();
        tL_inputStorePaymentPremiumGiftCode2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject3 = (TLObject) obj2;
            if (tLObject3 instanceof TLRPC.User) {
                tL_inputStorePaymentPremiumGiftCode2.users.add(w12.u1((TLRPC.User) tLObject3));
            }
        }
        if (chat != null) {
            tL_inputStorePaymentPremiumGiftCode2.flags = 1;
            tL_inputStorePaymentPremiumGiftCode2.boost_peer = w12.n1(-chat.id);
        }
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputStorePaymentPremiumGiftCode2.flags |= 2;
            tL_inputStorePaymentPremiumGiftCode2.message = tL_textWithEntities;
        }
        r53 r53Var = new r53();
        r53Var.c = "inapp";
        r53Var.b = tL_premiumGiftCodeOption.store_product;
        vk0.h().o(Arrays.asList(r53Var.a()), new ej(tL_inputStorePaymentPremiumGiftCode2, tL_premiumGiftCodeOption, connectionsManager2, qheVar2, qheVar, eVar, (byte) 2));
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
