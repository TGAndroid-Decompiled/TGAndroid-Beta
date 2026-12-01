package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class qbd implements Runnable {
    public final tbd a;
    public final byte b;
    public final tbd c;
    public final Object d;

    public qbd(tbd tbdVar, Object obj, byte b) {
        this.b = b;
        this.c = tbdVar;
        this.a = tbdVar;
        this.d = obj;
    }

    public final void a() {
        ypa ypaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        tbd tbdVar = this.c;
        switch (b) {
            case 0:
                y25 y25Var = tbdVar.d;
                ubd ubdVar = tbdVar.a.e;
                Context context = tbdVar.c;
                qob qobVar = new qob(y25Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (s25 s25Var : hashMap.keySet()) {
                    if (s25Var.v() && !((obd) hashMap.get(s25Var)).c) {
                        arrayList.add(s25Var);
                    } else {
                        arrayList2.add(s25Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = qobVar.k(context, (s25) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = qobVar.k(context, (s25) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    ubdVar.sendMessage(ubdVar.obtainMessage(1, new pbd(this, tbdVar, new zt2(i2, null, null))));
                    return;
                }
                if (tbdVar.y && (ypaVar = tbdVar.w) != null) {
                    ypaVar.a(new rg0(ypaVar));
                }
                for (s25 s25Var2 : hashMap.keySet()) {
                    qg0 qg0Var = (qg0) hashMap.get(s25Var2);
                    if (s25Var2.v() && qobVar.k(context, s25Var2) != 0) {
                        ubdVar.sendMessage(ubdVar.obtainMessage(1, new mbd(this, tbdVar, qg0Var)));
                    } else {
                        s25Var2.a(qg0Var);
                    }
                }
                return;
            default:
                bcd bcdVar = tbdVar.a;
                wbd wbdVar = bcdVar.o;
                df4 df4Var = tbdVar.I;
                if (df4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) df4Var.b);
                    Map map = (Map) df4Var.d;
                    for (yn ynVar : map.keySet()) {
                        if (!bcdVar.i.containsKey(ynVar.b)) {
                            map.get(ynVar).getClass();
                            nic.d();
                            return;
                        }
                    }
                    set = hashSet;
                }
                wbdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((s25) arrayList3.get(i)).j(tbdVar.F, bcdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        tbd tbdVar = this.a;
        ReentrantLock reentrantLock = tbdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                ubd ubdVar = tbdVar.a.e;
                ubdVar.sendMessage(ubdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
