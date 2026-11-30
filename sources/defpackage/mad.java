package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class mad implements Runnable {
    public final pad a;
    public final byte b;
    public final pad c;
    public final Object d;

    public mad(pad padVar, Object obj, byte b) {
        this.b = b;
        this.c = padVar;
        this.a = padVar;
        this.d = obj;
    }

    public final void a() {
        qoa qoaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        pad padVar = this.c;
        switch (b) {
            case 0:
                a25 a25Var = padVar.d;
                qad qadVar = padVar.a.e;
                Context context = padVar.c;
                ylc ylcVar = new ylc(a25Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (v15 v15Var : hashMap.keySet()) {
                    if (v15Var.v() && !((kad) hashMap.get(v15Var)).c) {
                        arrayList.add(v15Var);
                    } else {
                        arrayList2.add(v15Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = ylcVar.f(context, (v15) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = ylcVar.f(context, (v15) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    qadVar.sendMessage(qadVar.obtainMessage(1, new lad(this, padVar, new gt2(i2, null, null))));
                    return;
                }
                if (padVar.y && (qoaVar = padVar.w) != null) {
                    qoaVar.a(new gg0(qoaVar));
                }
                for (v15 v15Var2 : hashMap.keySet()) {
                    fg0 fg0Var = (fg0) hashMap.get(v15Var2);
                    if (v15Var2.v() && ylcVar.f(context, v15Var2) != 0) {
                        qadVar.sendMessage(qadVar.obtainMessage(1, new iad(this, padVar, fg0Var)));
                    } else {
                        v15Var2.a(fg0Var);
                    }
                }
                return;
            default:
                xad xadVar = padVar.a;
                sad sadVar = xadVar.o;
                ie4 ie4Var = padVar.I;
                if (ie4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) ie4Var.b);
                    Map map = (Map) ie4Var.d;
                    for (zn znVar : map.keySet()) {
                        if (!xadVar.i.containsKey(znVar.b)) {
                            map.get(znVar).getClass();
                            fhc.d();
                            return;
                        }
                    }
                    set = hashSet;
                }
                sadVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((v15) arrayList3.get(i)).j(padVar.F, xadVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        pad padVar = this.a;
        ReentrantLock reentrantLock = padVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                qad qadVar = padVar.a.e;
                qadVar.sendMessage(qadVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
