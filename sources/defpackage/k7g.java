package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class k7g implements Runnable {
    public final n7g a;
    public final byte b;
    public final n7g c;
    public final Object d;

    public k7g(n7g n7gVar, Object obj, byte b) {
        this.b = b;
        this.c = n7gVar;
        this.a = n7gVar;
        this.d = obj;
    }

    public final void a() {
        gua guaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        n7g n7gVar = this.c;
        switch (b) {
            case 0:
                w75 w75Var = n7gVar.d;
                o7g o7gVar = n7gVar.a.e;
                Context context = n7gVar.c;
                uk9 uk9Var = new uk9(w75Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (q75 q75Var : hashMap.keySet()) {
                    if (q75Var.v() && !((i7g) hashMap.get(q75Var)).c) {
                        arrayList.add(q75Var);
                    } else {
                        arrayList2.add(q75Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = uk9Var.O0(context, (q75) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = uk9Var.O0(context, (q75) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    o7gVar.sendMessage(o7gVar.obtainMessage(1, new j7g(this, n7gVar, new wu2(i2, null, null))));
                    return;
                }
                if (n7gVar.y && (guaVar = n7gVar.w) != null) {
                    guaVar.a(new gi0(guaVar));
                }
                for (q75 q75Var2 : hashMap.keySet()) {
                    fi0 fi0Var = (fi0) hashMap.get(q75Var2);
                    if (q75Var2.v() && uk9Var.O0(context, q75Var2) != 0) {
                        o7gVar.sendMessage(o7gVar.obtainMessage(1, new g7g(this, n7gVar, fi0Var)));
                    } else {
                        q75Var2.a(fi0Var);
                    }
                }
                return;
            default:
                v7g v7gVar = n7gVar.a;
                q7g q7gVar = v7gVar.o;
                bi4 bi4Var = n7gVar.L;
                if (bi4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) bi4Var.b);
                    Map map = (Map) bi4Var.d;
                    for (mp mpVar : map.keySet()) {
                        if (!v7gVar.i.containsKey(mpVar.b)) {
                            map.get(mpVar).getClass();
                            cze.e();
                            return;
                        }
                    }
                    set = hashSet;
                }
                q7gVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((q75) arrayList3.get(i)).j(n7gVar.I, v7gVar.o.J);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        n7g n7gVar = this.a;
        ReentrantLock reentrantLock = n7gVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                o7g o7gVar = n7gVar.a.e;
                o7gVar.sendMessage(o7gVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
