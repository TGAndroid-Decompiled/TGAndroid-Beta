package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class pcd implements Runnable {
    public final scd a;
    public final byte b;
    public final scd c;
    public final Object d;

    public pcd(scd scdVar, Object obj, byte b) {
        this.b = b;
        this.c = scdVar;
        this.a = scdVar;
        this.d = obj;
    }

    public final void a() {
        oqa oqaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        scd scdVar = this.c;
        switch (b) {
            case 0:
                t35 t35Var = scdVar.d;
                tcd tcdVar = scdVar.a.e;
                Context context = scdVar.c;
                qib qibVar = new qib(t35Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (n35 n35Var : hashMap.keySet()) {
                    if (n35Var.v() && !((ncd) hashMap.get(n35Var)).c) {
                        arrayList.add(n35Var);
                    } else {
                        arrayList2.add(n35Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = qibVar.v(context, (n35) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = qibVar.v(context, (n35) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    tcdVar.sendMessage(tcdVar.obtainMessage(1, new ocd(this, scdVar, new ru2(i2, null, null))));
                    return;
                }
                if (scdVar.y && (oqaVar = scdVar.w) != null) {
                    oqaVar.a(new eh0(oqaVar));
                }
                for (n35 n35Var2 : hashMap.keySet()) {
                    dh0 dh0Var = (dh0) hashMap.get(n35Var2);
                    if (n35Var2.v() && qibVar.v(context, n35Var2) != 0) {
                        tcdVar.sendMessage(tcdVar.obtainMessage(1, new lcd(this, scdVar, dh0Var)));
                    } else {
                        n35Var2.a(dh0Var);
                    }
                }
                return;
            default:
                add addVar = scdVar.a;
                vcd vcdVar = addVar.o;
                zf4 zf4Var = scdVar.I;
                if (zf4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) zf4Var.b);
                    Map map = (Map) zf4Var.d;
                    for (mo moVar : map.keySet()) {
                        if (!addVar.i.containsKey(moVar.b)) {
                            map.get(moVar).getClass();
                            rkc.c();
                            return;
                        }
                    }
                    set = hashSet;
                }
                vcdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((n35) arrayList3.get(i)).j(scdVar.F, addVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        scd scdVar = this.a;
        ReentrantLock reentrantLock = scdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                tcd tcdVar = scdVar.a.e;
                tcdVar.sendMessage(tcdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
