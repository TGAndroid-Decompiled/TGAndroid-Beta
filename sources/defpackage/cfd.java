package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class cfd implements Runnable {
    public final ffd a;
    public final byte b;
    public final ffd c;
    public final Object d;

    public cfd(ffd ffdVar, Object obj, byte b) {
        this.b = b;
        this.c = ffdVar;
        this.a = ffdVar;
        this.d = obj;
    }

    public final void a() {
        dta dtaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        ffd ffdVar = this.c;
        switch (b) {
            case 0:
                m55 m55Var = ffdVar.d;
                gfd gfdVar = ffdVar.a.e;
                Context context = ffdVar.c;
                vec vecVar = new vec(m55Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (h55 h55Var : hashMap.keySet()) {
                    if (h55Var.v() && !((afd) hashMap.get(h55Var)).c) {
                        arrayList.add(h55Var);
                    } else {
                        arrayList2.add(h55Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = vecVar.w(context, (h55) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = vecVar.w(context, (h55) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    gfdVar.sendMessage(gfdVar.obtainMessage(1, new bfd(this, ffdVar, new bv2(i2, null, null))));
                    return;
                }
                if (ffdVar.y && (dtaVar = ffdVar.w) != null) {
                    dtaVar.a(new ph0(dtaVar));
                }
                for (h55 h55Var2 : hashMap.keySet()) {
                    oh0 oh0Var = (oh0) hashMap.get(h55Var2);
                    if (h55Var2.v() && vecVar.w(context, h55Var2) != 0) {
                        gfdVar.sendMessage(gfdVar.obtainMessage(1, new yed(this, ffdVar, oh0Var)));
                    } else {
                        h55Var2.a(oh0Var);
                    }
                }
                return;
            default:
                nfd nfdVar = ffdVar.a;
                ifd ifdVar = nfdVar.o;
                rg4 rg4Var = ffdVar.I;
                if (rg4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) rg4Var.b);
                    Map map = (Map) rg4Var.d;
                    for (zo zoVar : map.keySet()) {
                        if (!nfdVar.i.containsKey(zoVar.b)) {
                            map.get(zoVar).getClass();
                            ffc.d();
                            return;
                        }
                    }
                    set = hashSet;
                }
                ifdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((h55) arrayList3.get(i)).j(ffdVar.F, nfdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        ffd ffdVar = this.a;
        ReentrantLock reentrantLock = ffdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                gfd gfdVar = ffdVar.a.e;
                gfdVar.sendMessage(gfdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
