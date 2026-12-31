package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class afg implements Runnable {
    public final dfg a;
    public final byte b;
    public final dfg c;
    public final Object d;

    public afg(dfg dfgVar, Object obj, byte b) {
        this.b = b;
        this.c = dfgVar;
        this.a = dfgVar;
        this.d = obj;
    }

    public final void a() {
        pna pnaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        dfg dfgVar = this.c;
        switch (b) {
            case 0:
                b55 b55Var = dfgVar.d;
                efg efgVar = dfgVar.a.e;
                Context context = dfgVar.c;
                k49 k49Var = new k49(b55Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (w45 w45Var : hashMap.keySet()) {
                    if (w45Var.v() && !((yeg) hashMap.get(w45Var)).c) {
                        arrayList.add(w45Var);
                    } else {
                        arrayList2.add(w45Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = k49Var.C0(context, (w45) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = k49Var.C0(context, (w45) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    efgVar.sendMessage(efgVar.obtainMessage(1, new zeg(this, dfgVar, new gt2(i2, null, null))));
                    return;
                }
                if (dfgVar.y && (pnaVar = dfgVar.w) != null) {
                    pnaVar.a(new ai0(pnaVar));
                }
                for (w45 w45Var2 : hashMap.keySet()) {
                    zh0 zh0Var = (zh0) hashMap.get(w45Var2);
                    if (w45Var2.v() && k49Var.C0(context, w45Var2) != 0) {
                        efgVar.sendMessage(efgVar.obtainMessage(1, new weg(this, dfgVar, zh0Var)));
                    } else {
                        w45Var2.a(zh0Var);
                    }
                }
                return;
            default:
                lfg lfgVar = dfgVar.a;
                gfg gfgVar = lfgVar.o;
                xf4 xf4Var = dfgVar.L;
                if (xf4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) xf4Var.b);
                    Map map = (Map) xf4Var.d;
                    for (op opVar : map.keySet()) {
                        if (!lfgVar.i.containsKey(opVar.b)) {
                            map.get(opVar).getClass();
                            v8f.e();
                            return;
                        }
                    }
                    set = hashSet;
                }
                gfgVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((w45) arrayList3.get(i)).j(dfgVar.I, lfgVar.o.J);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        dfg dfgVar = this.a;
        ReentrantLock reentrantLock = dfgVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                efg efgVar = dfgVar.a.e;
                efgVar.sendMessage(efgVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
