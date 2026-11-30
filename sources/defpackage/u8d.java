package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class u8d implements Runnable {
    public final x8d a;
    public final byte b;
    public final x8d c;
    public final Object d;

    public u8d(x8d x8dVar, Object obj, byte b) {
        this.b = b;
        this.c = x8dVar;
        this.a = x8dVar;
        this.d = obj;
    }

    public final void a() {
        jna jnaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        x8d x8dVar = this.c;
        switch (b) {
            case 0:
                g15 g15Var = x8dVar.d;
                y8d y8dVar = x8dVar.a.e;
                Context context = x8dVar.c;
                qkc qkcVar = new qkc(g15Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (a15 a15Var : hashMap.keySet()) {
                    if (a15Var.v() && !((s8d) hashMap.get(a15Var)).c) {
                        arrayList.add(a15Var);
                    } else {
                        arrayList2.add(a15Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = qkcVar.e(context, (a15) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = qkcVar.e(context, (a15) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    y8dVar.sendMessage(y8dVar.obtainMessage(1, new t8d(this, x8dVar, new ft2(i2, null, null))));
                    return;
                }
                if (x8dVar.y && (jnaVar = x8dVar.w) != null) {
                    jnaVar.a(new gg0(jnaVar));
                }
                for (a15 a15Var2 : hashMap.keySet()) {
                    fg0 fg0Var = (fg0) hashMap.get(a15Var2);
                    if (a15Var2.v() && qkcVar.e(context, a15Var2) != 0) {
                        y8dVar.sendMessage(y8dVar.obtainMessage(1, new q8d(this, x8dVar, fg0Var)));
                    } else {
                        a15Var2.a(fg0Var);
                    }
                }
                return;
            default:
                f9d f9dVar = x8dVar.a;
                a9d a9dVar = f9dVar.o;
                f0c f0cVar = x8dVar.I;
                if (f0cVar == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) f0cVar.a);
                    Map map = (Map) f0cVar.c;
                    for (yn ynVar : map.keySet()) {
                        if (!f9dVar.i.containsKey(ynVar.b)) {
                            map.get(ynVar).getClass();
                            wtb.o();
                            return;
                        }
                    }
                    set = hashSet;
                }
                a9dVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((a15) arrayList3.get(i)).j(x8dVar.F, f9dVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        x8d x8dVar = this.a;
        ReentrantLock reentrantLock = x8dVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                y8d y8dVar = x8dVar.a.e;
                y8dVar.sendMessage(y8dVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
