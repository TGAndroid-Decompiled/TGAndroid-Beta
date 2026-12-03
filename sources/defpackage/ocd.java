package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class ocd implements Runnable {
    public final rcd a;
    public final byte b;
    public final rcd c;
    public final Object d;

    public ocd(rcd rcdVar, Object obj, byte b) {
        this.b = b;
        this.c = rcdVar;
        this.a = rcdVar;
        this.d = obj;
    }

    public final void a() {
        oqa oqaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        rcd rcdVar = this.c;
        switch (b) {
            case 0:
                u35 u35Var = rcdVar.d;
                scd scdVar = rcdVar.a.e;
                Context context = rcdVar.c;
                qib qibVar = new qib(u35Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (o35 o35Var : hashMap.keySet()) {
                    if (o35Var.v() && !((mcd) hashMap.get(o35Var)).c) {
                        arrayList.add(o35Var);
                    } else {
                        arrayList2.add(o35Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = qibVar.v(context, (o35) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = qibVar.v(context, (o35) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    scdVar.sendMessage(scdVar.obtainMessage(1, new ncd(this, rcdVar, new su2(i2, null, null))));
                    return;
                }
                if (rcdVar.y && (oqaVar = rcdVar.w) != null) {
                    oqaVar.a(new fh0(oqaVar));
                }
                for (o35 o35Var2 : hashMap.keySet()) {
                    eh0 eh0Var = (eh0) hashMap.get(o35Var2);
                    if (o35Var2.v() && qibVar.v(context, o35Var2) != 0) {
                        scdVar.sendMessage(scdVar.obtainMessage(1, new kcd(this, rcdVar, eh0Var)));
                    } else {
                        o35Var2.a(eh0Var);
                    }
                }
                return;
            default:
                zcd zcdVar = rcdVar.a;
                ucd ucdVar = zcdVar.o;
                ag4 ag4Var = rcdVar.I;
                if (ag4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) ag4Var.b);
                    Map map = (Map) ag4Var.d;
                    for (no noVar : map.keySet()) {
                        if (!zcdVar.i.containsKey(noVar.b)) {
                            map.get(noVar).getClass();
                            rkc.c();
                            return;
                        }
                    }
                    set = hashSet;
                }
                ucdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((o35) arrayList3.get(i)).j(rcdVar.F, zcdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        rcd rcdVar = this.a;
        ReentrantLock reentrantLock = rcdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                scd scdVar = rcdVar.a.e;
                scdVar.sendMessage(scdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
