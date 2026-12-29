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
public abstract class mp0 {
    public static HashMap a;

    public static void a(long j, List list, ubf ubfVar, ubf ubfVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
        mk7 w1 = mk7.w1(t9f.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.slots = new ArrayList<>();
        tLMethod.peer = w1.n1(-j);
        tLMethod.flags |= 1;
        tLMethod.slots.addAll(list);
        connectionsManager.sendRequest(tLMethod, new dp0(ubfVar2, w1, ubfVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) mk7.w1(t9f.w0).r4.O0.f();
    }

    public static ArrayList c(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            umc umcVar = (umc) it.next();
            String str = umcVar.store_product;
            if (umcVar.users == i) {
                arrayList.add(umcVar);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                umc umcVar2 = (umc) it2.next();
                if (umcVar2.users == 1) {
                    arrayList.add(umcVar2);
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
                umc umcVar = (umc) obj;
                if (umcVar.store_product != null) {
                    arrayList2.add(umcVar);
                }
            }
            return arrayList2;
        }
        return arrayList;
    }

    public static void e(dc7 dc7Var, ubf ubfVar, ubf ubfVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
        mk7 w1 = mk7.w1(t9f.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = dc7Var.j1();
        tLMethod.peer = w1.n1(dc7.G1(dc7Var.k.peer_id));
        connectionsManager.sendRequest(tLMethod, new ep0(ubfVar2, ubfVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        mk7 w1 = mk7.w1(t9f.w0);
        ArrayList arrayList2 = w1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            g0c g0cVar = (g0c) arrayList2.get(i);
            if (gj3.y(g0cVar.id) && qe2.R(w1.O0(Long.valueOf(-g0cVar.id)))) {
                long j2 = g0cVar.id;
                if ((-j2) != j) {
                    arrayList.add(w1.n1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return mk7.w1(t9f.w0).r4.R0.f();
    }

    public static int h() {
        return (int) mk7.w1(t9f.w0).r4.P0.f();
    }

    public static long i() {
        return mk7.w1(t9f.w0).r4.S0.f();
    }

    public static boolean j() {
        if (z21.b()) {
            return false;
        }
        return ck0.h().j();
    }

    public static boolean k() {
        if (mk7.w1(t9f.w0).r4.O0.f() > 0) {
            return true;
        }
        return false;
    }

    public static int l(int i, bxb bxbVar, ubf ubfVar) {
        Pair pair;
        if (bxbVar == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                ubfVar.a(list);
                return -1;
            }
        }
        mk7 w1 = mk7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ?? tLMethod = new TLMethod();
        if (bxbVar != null) {
            tLMethod.boost_peer = w1.n1(-bxbVar.id);
        }
        return connectionsManager.sendRequest(tLMethod, new zi7(bxbVar, i, ubfVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, umc umcVar, bxb bxbVar, TLRPC.TL_textWithEntities tL_textWithEntities, e eVar, ubf ubfVar, ubf ubfVar2) {
        int i = t9f.w0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = t9f.w0;
        if (!j) {
            mk7 w1 = mk7.w1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            gbc gbcVar = new gbc();
            gbcVar.users = new ArrayList<>();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof k2d) {
                    gbcVar.users.add(w1.u1((k2d) tLObject2));
                }
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                gbcVar.flags |= 2;
                gbcVar.message = tL_textWithEntities;
            }
            if (bxbVar != null) {
                gbcVar.flags |= 1;
                gbcVar.boost_peer = w1.n1(-bxbVar.id);
            }
            gbcVar.currency = umcVar.currency;
            gbcVar.amount = umcVar.amount;
            tLObject.purpose = gbcVar;
            tLObject.option = umcVar;
            JSONObject u = ny0.u(eVar.getResourceProvider(), false);
            if (u != null) {
                ?? tLObject3 = new TLObject();
                tLMethod.theme_params = tLObject3;
                tLObject3.data = u.toString();
            }
            tLMethod.invoice = tLObject;
            connectionsManager.sendRequest(tLMethod, new hp0(ubfVar2, w1, (Object) tLObject, eVar, ubfVar, (byte) 1));
            return;
        }
        mk7 w12 = mk7.w1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(t9f.w0);
        gbc gbcVar2 = new gbc();
        gbcVar2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject4 = (TLObject) obj2;
            if (tLObject4 instanceof k2d) {
                gbcVar2.users.add(w12.u1((k2d) tLObject4));
            }
        }
        if (bxbVar != null) {
            gbcVar2.flags = 1;
            gbcVar2.boost_peer = w12.n1(-bxbVar.id);
        }
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            gbcVar2.flags |= 2;
            gbcVar2.message = tL_textWithEntities;
        }
        ?? obj3 = new Object();
        obj3.b = "inapp";
        obj3.a = umcVar.store_product;
        ck0.h().o(Arrays.asList(obj3.a()), new ui(gbcVar2, umcVar, connectionsManager2, ubfVar2, ubfVar, eVar, (byte) 3));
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
