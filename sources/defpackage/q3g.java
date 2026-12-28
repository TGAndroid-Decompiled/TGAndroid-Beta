package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class q3g implements Runnable {
    public final t3g a;
    public final byte b;
    public final t3g c;
    public final Object d;

    public q3g(t3g t3gVar, Object obj, byte b) {
        this.b = b;
        this.c = t3gVar;
        this.a = t3gVar;
        this.d = obj;
    }

    public final void a() {
        nsa nsaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        t3g t3gVar = this.c;
        switch (b) {
            case 0:
                v75 v75Var = t3gVar.d;
                u3g u3gVar = t3gVar.a.e;
                Context context = t3gVar.c;
                cj9 cj9Var = new cj9(v75Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (p75 p75Var : hashMap.keySet()) {
                    if (p75Var.v() && !((o3g) hashMap.get(p75Var)).c) {
                        arrayList.add(p75Var);
                    } else {
                        arrayList2.add(p75Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = cj9Var.O0(context, (p75) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = cj9Var.O0(context, (p75) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    u3gVar.sendMessage(u3gVar.obtainMessage(1, new p3g(this, t3gVar, new vu2(i2, null, null))));
                    return;
                }
                if (t3gVar.y && (nsaVar = t3gVar.w) != null) {
                    nsaVar.a(new gi0(nsaVar));
                }
                for (p75 p75Var2 : hashMap.keySet()) {
                    fi0 fi0Var = (fi0) hashMap.get(p75Var2);
                    if (p75Var2.v() && cj9Var.O0(context, p75Var2) != 0) {
                        u3gVar.sendMessage(u3gVar.obtainMessage(1, new m3g(this, t3gVar, fi0Var)));
                    } else {
                        p75Var2.a(fi0Var);
                    }
                }
                return;
            default:
                b4g b4gVar = t3gVar.a;
                w3g w3gVar = b4gVar.o;
                ai4 ai4Var = t3gVar.L;
                if (ai4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) ai4Var.b);
                    Map map = (Map) ai4Var.d;
                    for (mp mpVar : map.keySet()) {
                        if (!b4gVar.i.containsKey(mpVar.b)) {
                            map.get(mpVar).getClass();
                            wte.g();
                            return;
                        }
                    }
                    set = hashSet;
                }
                w3gVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((p75) arrayList3.get(i)).j(t3gVar.I, b4gVar.o.J);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        t3g t3gVar = this.a;
        ReentrantLock reentrantLock = t3gVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                u3g u3gVar = t3gVar.a.e;
                u3gVar.sendMessage(u3gVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
