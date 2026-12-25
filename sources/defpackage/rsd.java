package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class rsd implements Runnable {
    public final usd a;
    public final byte b;
    public final usd c;
    public final Object d;

    public rsd(usd usdVar, Object obj, byte b) {
        this.b = b;
        this.c = usdVar;
        this.a = usdVar;
        this.d = obj;
    }

    public final void a() {
        t2b t2bVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        usd usdVar = this.c;
        switch (b) {
            case 0:
                ac5 ac5Var = usdVar.d;
                vsd vsdVar = usdVar.a.e;
                Context context = usdVar.c;
                t7b t7bVar = new t7b(ac5Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (vb5 vb5Var : hashMap.keySet()) {
                    if (vb5Var.v() && !((psd) hashMap.get(vb5Var)).c) {
                        arrayList.add(vb5Var);
                    } else {
                        arrayList2.add(vb5Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = t7bVar.G(context, (vb5) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = t7bVar.G(context, (vb5) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    vsdVar.sendMessage(vsdVar.obtainMessage(1, new qsd(this, usdVar, new tx2(i2, null, null))));
                    return;
                }
                if (usdVar.y && (t2bVar = usdVar.w) != null) {
                    t2bVar.a(new cj0(t2bVar));
                }
                for (vb5 vb5Var2 : hashMap.keySet()) {
                    bj0 bj0Var = (bj0) hashMap.get(vb5Var2);
                    if (vb5Var2.v() && t7bVar.G(context, vb5Var2) != 0) {
                        vsdVar.sendMessage(vsdVar.obtainMessage(1, new nsd(this, usdVar, bj0Var)));
                    } else {
                        vb5Var2.a(bj0Var);
                    }
                }
                return;
            default:
                ctd ctdVar = usdVar.a;
                xsd xsdVar = ctdVar.o;
                yl4 yl4Var = usdVar.L;
                if (yl4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) yl4Var.b);
                    Map map = (Map) yl4Var.d;
                    for (bq bqVar : map.keySet()) {
                        if (!ctdVar.i.containsKey(bqVar.b)) {
                            map.get(bqVar).getClass();
                            qac.n();
                            return;
                        }
                    }
                    set = hashSet;
                }
                xsdVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((vb5) arrayList3.get(i)).j(usdVar.I, ctdVar.o.J);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        usd usdVar = this.a;
        ReentrantLock reentrantLock = usdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                vsd vsdVar = usdVar.a.e;
                vsdVar.sendMessage(vsdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
