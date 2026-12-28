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

    public static void a(long j, List list, d8f d8fVar, d8f d8fVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        gj7 w1 = gj7.w1(b6f.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.slots = new ArrayList<>();
        tLMethod.peer = w1.n1(-j);
        tLMethod.flags |= 1;
        tLMethod.slots.addAll(list);
        connectionsManager.sendRequest(tLMethod, new dp0(d8fVar2, w1, d8fVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) gj7.w1(b6f.w0).r4.M0.f();
    }

    public static ArrayList c(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ckc ckcVar = (ckc) it.next();
            String str = ckcVar.store_product;
            if (ckcVar.users == i) {
                arrayList.add(ckcVar);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ckc ckcVar2 = (ckc) it2.next();
                if (ckcVar2.users == 1) {
                    arrayList.add(ckcVar2);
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
                ckc ckcVar = (ckc) obj;
                if (ckcVar.store_product != null) {
                    arrayList2.add(ckcVar);
                }
            }
            return arrayList2;
        }
        return arrayList;
    }

    public static void e(xa7 xa7Var, d8f d8fVar, d8f d8fVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        gj7 w1 = gj7.w1(b6f.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = xa7Var.j1();
        tLMethod.peer = w1.n1(xa7.G1(xa7Var.k.peer_id));
        connectionsManager.sendRequest(tLMethod, new ep0(d8fVar2, d8fVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        gj7 w1 = gj7.w1(b6f.w0);
        ArrayList arrayList2 = w1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            yxb yxbVar = (yxb) arrayList2.get(i);
            if (fj3.y(yxbVar.id) && pe2.R(w1.O0(Long.valueOf(-yxbVar.id)))) {
                long j2 = yxbVar.id;
                if ((-j2) != j) {
                    arrayList.add(w1.n1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return gj7.w1(b6f.w0).r4.P0.f();
    }

    public static int h() {
        return (int) gj7.w1(b6f.w0).r4.N0.f();
    }

    public static long i() {
        return gj7.w1(b6f.w0).r4.Q0.f();
    }

    public static boolean j() {
        if (y21.b()) {
            return false;
        }
        return ck0.h().j();
    }

    public static boolean k() {
        if (gj7.w1(b6f.w0).r4.M0.f() > 0) {
            return true;
        }
        return false;
    }

    public static int l(int i, tub tubVar, d8f d8fVar) {
        Pair pair;
        if (tubVar == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                d8fVar.a(list);
                return -1;
            }
        }
        gj7 w1 = gj7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ?? tLMethod = new TLMethod();
        if (tubVar != null) {
            tLMethod.boost_peer = w1.n1(-tubVar.id);
        }
        return connectionsManager.sendRequest(tLMethod, new uh7(tubVar, i, d8fVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, ckc ckcVar, tub tubVar, TLRPC.TL_textWithEntities tL_textWithEntities, e eVar, d8f d8fVar, d8f d8fVar2) {
        int i = b6f.w0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = b6f.w0;
        if (!j) {
            gj7 w1 = gj7.w1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            p8c p8cVar = new p8c();
            p8cVar.users = new ArrayList<>();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof qzc) {
                    p8cVar.users.add(w1.u1((qzc) tLObject2));
                }
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                p8cVar.flags |= 2;
                p8cVar.message = tL_textWithEntities;
            }
            if (tubVar != null) {
                p8cVar.flags |= 1;
                p8cVar.boost_peer = w1.n1(-tubVar.id);
            }
            p8cVar.currency = ckcVar.currency;
            p8cVar.amount = ckcVar.amount;
            tLObject.purpose = p8cVar;
            tLObject.option = ckcVar;
            JSONObject u = ny0.u(eVar.getResourceProvider(), false);
            if (u != null) {
                ?? tLObject3 = new TLObject();
                tLMethod.theme_params = tLObject3;
                tLObject3.data = u.toString();
            }
            tLMethod.invoice = tLObject;
            connectionsManager.sendRequest(tLMethod, new hp0(d8fVar2, w1, (Object) tLObject, eVar, d8fVar, (byte) 1));
            return;
        }
        gj7 w12 = gj7.w1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(b6f.w0);
        p8c p8cVar2 = new p8c();
        p8cVar2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject4 = (TLObject) obj2;
            if (tLObject4 instanceof qzc) {
                p8cVar2.users.add(w12.u1((qzc) tLObject4));
            }
        }
        if (tubVar != null) {
            p8cVar2.flags = 1;
            p8cVar2.boost_peer = w12.n1(-tubVar.id);
        }
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            p8cVar2.flags |= 2;
            p8cVar2.message = tL_textWithEntities;
        }
        ?? obj3 = new Object();
        obj3.b = "inapp";
        obj3.a = ckcVar.store_product;
        ck0.h().o(Arrays.asList(obj3.a()), new ui(p8cVar2, ckcVar, connectionsManager2, d8fVar2, d8fVar, eVar, (byte) 3));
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
