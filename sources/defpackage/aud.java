package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class aud implements Runnable {
    public final dud a;
    public final byte b;
    public final dud c;
    public final Object d;

    public aud(dud dudVar, Object obj, byte b) {
        this.b = b;
        this.c = dudVar;
        this.a = dudVar;
        this.d = obj;
    }

    public final void a() {
        t3b t3bVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        dud dudVar = this.c;
        switch (b) {
            case 0:
                dc5 dc5Var = dudVar.d;
                eud eudVar = dudVar.a.e;
                Context context = dudVar.c;
                s8b s8bVar = new s8b(dc5Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (yb5 yb5Var : hashMap.keySet()) {
                    if (yb5Var.v() && !((ytd) hashMap.get(yb5Var)).c) {
                        arrayList.add(yb5Var);
                    } else {
                        arrayList2.add(yb5Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = s8bVar.G(context, (yb5) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = s8bVar.G(context, (yb5) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    eudVar.sendMessage(eudVar.obtainMessage(1, new ztd(this, dudVar, new vx2(i2, null, null))));
                    return;
                }
                if (dudVar.y && (t3bVar = dudVar.w) != null) {
                    t3bVar.a(new cj0(t3bVar));
                }
                for (yb5 yb5Var2 : hashMap.keySet()) {
                    bj0 bj0Var = (bj0) hashMap.get(yb5Var2);
                    if (yb5Var2.v() && s8bVar.G(context, yb5Var2) != 0) {
                        eudVar.sendMessage(eudVar.obtainMessage(1, new wtd(this, dudVar, bj0Var)));
                    } else {
                        yb5Var2.a(bj0Var);
                    }
                }
                return;
            default:
                lud ludVar = dudVar.a;
                gud gudVar = ludVar.o;
                am4 am4Var = dudVar.L;
                if (am4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) am4Var.b);
                    Map map = (Map) am4Var.d;
                    for (bq bqVar : map.keySet()) {
                        if (!ludVar.i.containsKey(bqVar.b)) {
                            map.get(bqVar).getClass();
                            w5c.o();
                            return;
                        }
                    }
                    set = hashSet;
                }
                gudVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((yb5) arrayList3.get(i)).j(dudVar.I, ludVar.o.J);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        dud dudVar = this.a;
        ReentrantLock reentrantLock = dudVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                eud eudVar = dudVar.a.e;
                eudVar.sendMessage(eudVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
