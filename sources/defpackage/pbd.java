package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class pbd implements Runnable {
    public final sbd a;
    public final byte b;
    public final sbd c;
    public final Object d;

    public pbd(sbd sbdVar, Object obj, byte b) {
        this.b = b;
        this.c = sbdVar;
        this.a = sbdVar;
        this.d = obj;
    }

    public final void a() {
        xpa xpaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        sbd sbdVar = this.c;
        switch (b) {
            case 0:
                z25 z25Var = sbdVar.d;
                tbd tbdVar = sbdVar.a.e;
                Context context = sbdVar.c;
                pob pobVar = new pob(z25Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (t25 t25Var : hashMap.keySet()) {
                    if (t25Var.v() && !((nbd) hashMap.get(t25Var)).c) {
                        arrayList.add(t25Var);
                    } else {
                        arrayList2.add(t25Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = pobVar.k(context, (t25) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = pobVar.k(context, (t25) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    tbdVar.sendMessage(tbdVar.obtainMessage(1, new obd(this, sbdVar, new zt2(i2, null, null))));
                    return;
                }
                if (sbdVar.y && (xpaVar = sbdVar.w) != null) {
                    xpaVar.a(new rg0(xpaVar));
                }
                for (t25 t25Var2 : hashMap.keySet()) {
                    qg0 qg0Var = (qg0) hashMap.get(t25Var2);
                    if (t25Var2.v() && pobVar.k(context, t25Var2) != 0) {
                        tbdVar.sendMessage(tbdVar.obtainMessage(1, new lbd(this, sbdVar, qg0Var)));
                    } else {
                        t25Var2.a(qg0Var);
                    }
                }
                return;
            default:
                acd acdVar = sbdVar.a;
                vbd vbdVar = acdVar.o;
                ef4 ef4Var = sbdVar.I;
                if (ef4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) ef4Var.b);
                    Map map = (Map) ef4Var.d;
                    for (yn ynVar : map.keySet()) {
                        if (!acdVar.i.containsKey(ynVar.b)) {
                            map.get(ynVar).getClass();
                            kic.d();
                            return;
                        }
                    }
                    set = hashSet;
                }
                vbdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((t25) arrayList3.get(i)).j(sbdVar.F, acdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        sbd sbdVar = this.a;
        ReentrantLock reentrantLock = sbdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                tbd tbdVar = sbdVar.a.e;
                tbdVar.sendMessage(tbdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
