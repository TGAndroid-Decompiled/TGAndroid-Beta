package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class mbd implements Runnable {
    public final pbd a;
    public final byte b;
    public final pbd c;
    public final Object d;

    public mbd(pbd pbdVar, Object obj, byte b) {
        this.b = b;
        this.c = pbdVar;
        this.a = pbdVar;
        this.d = obj;
    }

    public final void a() {
        upa upaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        pbd pbdVar = this.c;
        switch (b) {
            case 0:
                y25 y25Var = pbdVar.d;
                qbd qbdVar = pbdVar.a.e;
                Context context = pbdVar.c;
                mob mobVar = new mob(y25Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (s25 s25Var : hashMap.keySet()) {
                    if (s25Var.v() && !((kbd) hashMap.get(s25Var)).c) {
                        arrayList.add(s25Var);
                    } else {
                        arrayList2.add(s25Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = mobVar.k(context, (s25) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = mobVar.k(context, (s25) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    qbdVar.sendMessage(qbdVar.obtainMessage(1, new lbd(this, pbdVar, new zt2(i2, null, null))));
                    return;
                }
                if (pbdVar.y && (upaVar = pbdVar.w) != null) {
                    upaVar.a(new rg0(upaVar));
                }
                for (s25 s25Var2 : hashMap.keySet()) {
                    qg0 qg0Var = (qg0) hashMap.get(s25Var2);
                    if (s25Var2.v() && mobVar.k(context, s25Var2) != 0) {
                        qbdVar.sendMessage(qbdVar.obtainMessage(1, new ibd(this, pbdVar, qg0Var)));
                    } else {
                        s25Var2.a(qg0Var);
                    }
                }
                return;
            default:
                xbd xbdVar = pbdVar.a;
                sbd sbdVar = xbdVar.o;
                df4 df4Var = pbdVar.I;
                if (df4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) df4Var.b);
                    Map map = (Map) df4Var.d;
                    for (yn ynVar : map.keySet()) {
                        if (!xbdVar.i.containsKey(ynVar.b)) {
                            map.get(ynVar).getClass();
                            hic.d();
                            return;
                        }
                    }
                    set = hashSet;
                }
                sbdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((s25) arrayList3.get(i)).j(pbdVar.F, xbdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        pbd pbdVar = this.a;
        ReentrantLock reentrantLock = pbdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                qbd qbdVar = pbdVar.a.e;
                qbdVar.sendMessage(qbdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
