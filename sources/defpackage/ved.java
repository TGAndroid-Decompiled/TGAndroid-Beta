package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class ved implements Runnable {
    public final yed a;
    public final byte b;
    public final yed c;
    public final Object d;

    public ved(yed yedVar, Object obj, byte b) {
        this.b = b;
        this.c = yedVar;
        this.a = yedVar;
        this.d = obj;
    }

    public final void a() {
        wsa wsaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        yed yedVar = this.c;
        switch (b) {
            case 0:
                m55 m55Var = yedVar.d;
                zed zedVar = yedVar.a.e;
                Context context = yedVar.c;
                qec qecVar = new qec(m55Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (h55 h55Var : hashMap.keySet()) {
                    if (h55Var.v() && !((ted) hashMap.get(h55Var)).c) {
                        arrayList.add(h55Var);
                    } else {
                        arrayList2.add(h55Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = qecVar.y(context, (h55) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = qecVar.y(context, (h55) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    zedVar.sendMessage(zedVar.obtainMessage(1, new ued(this, yedVar, new av2(i2, null, null))));
                    return;
                }
                if (yedVar.y && (wsaVar = yedVar.w) != null) {
                    wsaVar.a(new qh0(wsaVar));
                }
                for (h55 h55Var2 : hashMap.keySet()) {
                    ph0 ph0Var = (ph0) hashMap.get(h55Var2);
                    if (h55Var2.v() && qecVar.y(context, h55Var2) != 0) {
                        zedVar.sendMessage(zedVar.obtainMessage(1, new red(this, yedVar, ph0Var)));
                    } else {
                        h55Var2.a(ph0Var);
                    }
                }
                return;
            default:
                gfd gfdVar = yedVar.a;
                bfd bfdVar = gfdVar.o;
                qg4 qg4Var = yedVar.I;
                if (qg4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) qg4Var.b);
                    Map map = (Map) qg4Var.d;
                    for (zo zoVar : map.keySet()) {
                        if (!gfdVar.i.containsKey(zoVar.b)) {
                            map.get(zoVar).getClass();
                            odc.d();
                            return;
                        }
                    }
                    set = hashSet;
                }
                bfdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((h55) arrayList3.get(i)).j(yedVar.F, gfdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        yed yedVar = this.a;
        ReentrantLock reentrantLock = yedVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                zed zedVar = yedVar.a.e;
                zedVar.sendMessage(zedVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
