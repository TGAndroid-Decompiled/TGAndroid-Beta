package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class kkd implements Runnable {
    public final nkd a;
    public final byte b;
    public final nkd c;
    public final Object d;

    public kkd(nkd nkdVar, Object obj, byte b) {
        this.b = b;
        this.c = nkdVar;
        this.a = nkdVar;
        this.d = obj;
    }

    public final void a() {
        cwa cwaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        nkd nkdVar = this.c;
        switch (b) {
            case 0:
                p65 p65Var = nkdVar.d;
                okd okdVar = nkdVar.a.e;
                Context context = nkdVar.c;
                zob zobVar = new zob(p65Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (k65 k65Var : hashMap.keySet()) {
                    if (k65Var.v() && !((ikd) hashMap.get(k65Var)).c) {
                        arrayList.add(k65Var);
                    } else {
                        arrayList2.add(k65Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = zobVar.A(context, (k65) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = zobVar.A(context, (k65) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    okdVar.sendMessage(okdVar.obtainMessage(1, new jkd(this, nkdVar, new kv2(i2, null, null))));
                    return;
                }
                if (nkdVar.y && (cwaVar = nkdVar.w) != null) {
                    cwaVar.a(new qh0(cwaVar));
                }
                for (k65 k65Var2 : hashMap.keySet()) {
                    ph0 ph0Var = (ph0) hashMap.get(k65Var2);
                    if (k65Var2.v() && zobVar.A(context, k65Var2) != 0) {
                        okdVar.sendMessage(okdVar.obtainMessage(1, new gkd(this, nkdVar, ph0Var)));
                    } else {
                        k65Var2.a(ph0Var);
                    }
                }
                return;
            default:
                vkd vkdVar = nkdVar.a;
                qkd qkdVar = vkdVar.o;
                eh4 eh4Var = nkdVar.I;
                if (eh4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) eh4Var.b);
                    Map map = (Map) eh4Var.d;
                    for (ap apVar : map.keySet()) {
                        if (!vkdVar.i.containsKey(apVar.b)) {
                            map.get(apVar).getClass();
                            xhc.e();
                            return;
                        }
                    }
                    set = hashSet;
                }
                qkdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((k65) arrayList3.get(i)).j(nkdVar.F, vkdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        nkd nkdVar = this.a;
        ReentrantLock reentrantLock = nkdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                okd okdVar = nkdVar.a.e;
                okdVar.sendMessage(okdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
