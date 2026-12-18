package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class nrd implements Runnable {
    public final qrd a;
    public final byte b;
    public final qrd c;
    public final Object d;

    public nrd(qrd qrdVar, Object obj, byte b) {
        this.b = b;
        this.c = qrdVar;
        this.a = qrdVar;
        this.d = obj;
    }

    public final void a() {
        f2b f2bVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        qrd qrdVar = this.c;
        switch (b) {
            case 0:
                va5 va5Var = qrdVar.d;
                rrd rrdVar = qrdVar.a.e;
                Context context = qrdVar.c;
                iga igaVar = new iga(va5Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (oa5 oa5Var : hashMap.keySet()) {
                    if (oa5Var.v() && !((lrd) hashMap.get(oa5Var)).c) {
                        arrayList.add(oa5Var);
                    } else {
                        arrayList2.add(oa5Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = igaVar.N(context, (oa5) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = igaVar.N(context, (oa5) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    rrdVar.sendMessage(rrdVar.obtainMessage(1, new mrd(this, qrdVar, new sw2(i2, null, null))));
                    return;
                }
                if (qrdVar.y && (f2bVar = qrdVar.w) != null) {
                    f2bVar.a(new ci0(f2bVar));
                }
                for (oa5 oa5Var2 : hashMap.keySet()) {
                    bi0 bi0Var = (bi0) hashMap.get(oa5Var2);
                    if (oa5Var2.v() && igaVar.N(context, oa5Var2) != 0) {
                        rrdVar.sendMessage(rrdVar.obtainMessage(1, new jrd(this, qrdVar, bi0Var)));
                    } else {
                        oa5Var2.a(bi0Var);
                    }
                }
                return;
            default:
                yrd yrdVar = qrdVar.a;
                trd trdVar = yrdVar.o;
                wk4 wk4Var = qrdVar.L;
                if (wk4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) wk4Var.b);
                    Map map = (Map) wk4Var.d;
                    for (bp bpVar : map.keySet()) {
                        if (!yrdVar.i.containsKey(bpVar.b)) {
                            map.get(bpVar).getClass();
                            nhc.g();
                            return;
                        }
                    }
                    set = hashSet;
                }
                trdVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((oa5) arrayList3.get(i)).j(qrdVar.I, yrdVar.o.J);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        qrd qrdVar = this.a;
        ReentrantLock reentrantLock = qrdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                rrd rrdVar = qrdVar.a.e;
                rrdVar.sendMessage(rrdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
