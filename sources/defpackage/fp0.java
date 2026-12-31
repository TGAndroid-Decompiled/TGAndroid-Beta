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
public abstract class fp0 {
    public static HashMap a;

    public static void a(long j, List list, yjf yjfVar, yjf yjfVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
        gg7 w1 = gg7.w1(zhf.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.slots = new ArrayList<>();
        tLMethod.peer = w1.n1(-j);
        tLMethod.flags |= 1;
        tLMethod.slots.addAll(list);
        connectionsManager.sendRequest(tLMethod, new wo0(yjfVar2, w1, yjfVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) gg7.w1(zhf.w0).r4.O0.f();
    }

    public static ArrayList c(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qpc qpcVar = (qpc) it.next();
            String str = qpcVar.store_product;
            if (qpcVar.users == i) {
                arrayList.add(qpcVar);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                qpc qpcVar2 = (qpc) it2.next();
                if (qpcVar2.users == 1) {
                    arrayList.add(qpcVar2);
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
                qpc qpcVar = (qpc) obj;
                if (qpcVar.store_product != null) {
                    arrayList2.add(qpcVar);
                }
            }
            return arrayList2;
        }
        return arrayList;
    }

    public static void e(z77 z77Var, yjf yjfVar, yjf yjfVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
        gg7 w1 = gg7.w1(zhf.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = z77Var.j1();
        tLMethod.peer = w1.n1(z77.G1(z77Var.k.peer_id));
        connectionsManager.sendRequest(tLMethod, new xo0(yjfVar2, yjfVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        gg7 w1 = gg7.w1(zhf.w0);
        ArrayList arrayList2 = w1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            qub qubVar = (qub) arrayList2.get(i);
            if (nth.y(qubVar.id) && gd2.R(w1.O0(Long.valueOf(-qubVar.id)))) {
                long j2 = qubVar.id;
                if ((-j2) != j) {
                    arrayList.add(w1.n1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return gg7.w1(zhf.w0).r4.R0.f();
    }

    public static int h() {
        return (int) gg7.w1(zhf.w0).r4.P0.f();
    }

    public static long i() {
        return gg7.w1(zhf.w0).r4.S0.f();
    }

    public static boolean j() {
        if (n21.b()) {
            return false;
        }
        return wj0.h().j();
    }

    public static boolean k() {
        if (gg7.w1(zhf.w0).r4.O0.f() > 0) {
            return true;
        }
        return false;
    }

    public static int l(int i, iqb iqbVar, yjf yjfVar) {
        Pair pair;
        if (iqbVar == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                yjfVar.a(list);
                return -1;
            }
        }
        gg7 w1 = gg7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ?? tLMethod = new TLMethod();
        if (iqbVar != null) {
            tLMethod.boost_peer = w1.n1(-iqbVar.id);
        }
        return connectionsManager.sendRequest(tLMethod, new ue7(iqbVar, i, yjfVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, qpc qpcVar, iqb iqbVar, TLRPC.TL_textWithEntities tL_textWithEntities, e eVar, yjf yjfVar, yjf yjfVar2) {
        int i = zhf.w0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = zhf.w0;
        if (!j) {
            gg7 w1 = gg7.w1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            k7c k7cVar = new k7c();
            k7cVar.users = new ArrayList<>();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof s8d) {
                    k7cVar.users.add(w1.u1((s8d) tLObject2));
                }
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                k7cVar.flags |= 2;
                k7cVar.message = tL_textWithEntities;
            }
            if (iqbVar != null) {
                k7cVar.flags |= 1;
                k7cVar.boost_peer = w1.n1(-iqbVar.id);
            }
            k7cVar.currency = qpcVar.currency;
            k7cVar.amount = qpcVar.amount;
            tLObject.purpose = k7cVar;
            tLObject.option = qpcVar;
            JSONObject u = cy0.u(eVar.getResourceProvider(), false);
            if (u != null) {
                ?? tLObject3 = new TLObject();
                tLMethod.theme_params = tLObject3;
                tLObject3.data = u.toString();
            }
            tLMethod.invoice = tLObject;
            connectionsManager.sendRequest(tLMethod, new zo0(yjfVar2, w1, (Object) tLObject, eVar, yjfVar, (byte) 1));
            return;
        }
        gg7 w12 = gg7.w1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(zhf.w0);
        k7c k7cVar2 = new k7c();
        k7cVar2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject4 = (TLObject) obj2;
            if (tLObject4 instanceof s8d) {
                k7cVar2.users.add(w12.u1((s8d) tLObject4));
            }
        }
        if (iqbVar != null) {
            k7cVar2.flags = 1;
            k7cVar2.boost_peer = w12.n1(-iqbVar.id);
        }
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            k7cVar2.flags |= 2;
            k7cVar2.message = tL_textWithEntities;
        }
        ?? obj3 = new Object();
        obj3.b = "inapp";
        obj3.a = qpcVar.store_product;
        wj0.h().o(Arrays.asList(obj3.a()), new wi(k7cVar2, qpcVar, connectionsManager2, yjfVar2, yjfVar, eVar, (byte) 3));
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
