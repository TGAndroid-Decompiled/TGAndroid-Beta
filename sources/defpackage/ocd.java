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
        nqa nqaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        rcd rcdVar = this.c;
        switch (b) {
            case 0:
                s35 s35Var = rcdVar.d;
                scd scdVar = rcdVar.a.e;
                Context context = rcdVar.c;
                pib pibVar = new pib(s35Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (m35 m35Var : hashMap.keySet()) {
                    if (m35Var.v() && !((mcd) hashMap.get(m35Var)).c) {
                        arrayList.add(m35Var);
                    } else {
                        arrayList2.add(m35Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = pibVar.v(context, (m35) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = pibVar.v(context, (m35) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    scdVar.sendMessage(scdVar.obtainMessage(1, new ncd(this, rcdVar, new ru2(i2, null, null))));
                    return;
                }
                if (rcdVar.y && (nqaVar = rcdVar.w) != null) {
                    nqaVar.a(new eh0(nqaVar));
                }
                for (m35 m35Var2 : hashMap.keySet()) {
                    dh0 dh0Var = (dh0) hashMap.get(m35Var2);
                    if (m35Var2.v() && pibVar.v(context, m35Var2) != 0) {
                        scdVar.sendMessage(scdVar.obtainMessage(1, new kcd(this, rcdVar, dh0Var)));
                    } else {
                        m35Var2.a(dh0Var);
                    }
                }
                return;
            default:
                zcd zcdVar = rcdVar.a;
                ucd ucdVar = zcdVar.o;
                yf4 yf4Var = rcdVar.I;
                if (yf4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) yf4Var.b);
                    Map map = (Map) yf4Var.d;
                    for (mo moVar : map.keySet()) {
                        if (!zcdVar.i.containsKey(moVar.b)) {
                            map.get(moVar).getClass();
                            qkc.c();
                            return;
                        }
                    }
                    set = hashSet;
                }
                ucdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((m35) arrayList3.get(i)).j(rcdVar.F, zcdVar.o.G);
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
