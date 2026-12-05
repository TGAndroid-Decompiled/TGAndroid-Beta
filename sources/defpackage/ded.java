package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class ded implements Runnable {
    public final ged a;
    public final byte b;
    public final ged c;
    public final Object d;

    public ded(ged gedVar, Object obj, byte b) {
        this.b = b;
        this.c = gedVar;
        this.a = gedVar;
        this.d = obj;
    }

    public final void a() {
        ura uraVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        ged gedVar = this.c;
        switch (b) {
            case 0:
                c45 c45Var = gedVar.d;
                hed hedVar = gedVar.a.e;
                Context context = gedVar.c;
                dkb dkbVar = new dkb(c45Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (w35 w35Var : hashMap.keySet()) {
                    if (w35Var.v() && !((bed) hashMap.get(w35Var)).c) {
                        arrayList.add(w35Var);
                    } else {
                        arrayList2.add(w35Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = dkbVar.z(context, (w35) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = dkbVar.z(context, (w35) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    hedVar.sendMessage(hedVar.obtainMessage(1, new ced(this, gedVar, new su2(i2, null, null))));
                    return;
                }
                if (gedVar.y && (uraVar = gedVar.w) != null) {
                    uraVar.a(new fh0(uraVar));
                }
                for (w35 w35Var2 : hashMap.keySet()) {
                    eh0 eh0Var = (eh0) hashMap.get(w35Var2);
                    if (w35Var2.v() && dkbVar.z(context, w35Var2) != 0) {
                        hedVar.sendMessage(hedVar.obtainMessage(1, new zdd(this, gedVar, eh0Var)));
                    } else {
                        w35Var2.a(eh0Var);
                    }
                }
                return;
            default:
                oed oedVar = gedVar.a;
                jed jedVar = oedVar.o;
                jg4 jg4Var = gedVar.I;
                if (jg4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) jg4Var.b);
                    Map map = (Map) jg4Var.d;
                    for (no noVar : map.keySet()) {
                        if (!oedVar.i.containsKey(noVar.b)) {
                            map.get(noVar).getClass();
                            ucc.d();
                            return;
                        }
                    }
                    set = hashSet;
                }
                jedVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((w35) arrayList3.get(i)).j(gedVar.F, oedVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        ged gedVar = this.a;
        ReentrantLock reentrantLock = gedVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                hed hedVar = gedVar.a.e;
                hedVar.sendMessage(hedVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
