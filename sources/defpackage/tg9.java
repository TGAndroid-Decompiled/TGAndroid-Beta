package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
public final class tg9 implements Iterator {
    public int a;
    public Object b;
    public final ug9 c;

    public tg9(ug9 ug9Var) {
        this.c = ug9Var;
        this.a = ug9Var.b.size();
    }

    @Override
    public final boolean hasNext() {
        Object obj;
        int i;
        synchronized (this.c.b) {
            this.b = null;
            while (true) {
                obj = this.b;
                if (obj != null || (i = this.a) <= 0) {
                    break;
                }
                ArrayList arrayList = this.c.b;
                int i2 = i - 1;
                this.a = i2;
                Reference reference = (Reference) arrayList.get(i2);
                Object obj2 = reference.get();
                if (obj2 != null && !this.c.c.contains(reference)) {
                    this.b = obj2;
                    obj = obj2;
                    break;
                }
            }
            if (obj == null) {
                ug9 ug9Var = this.c;
                if (ug9Var.a) {
                    ArrayList arrayList2 = ug9Var.b;
                    ArrayList arrayList3 = ug9Var.d;
                    ArrayList arrayList4 = ug9Var.c;
                    if (ug9Var.e) {
                        ug9Var.e = false;
                        if (!arrayList4.isEmpty()) {
                            arrayList2.removeAll(arrayList4);
                            arrayList4.clear();
                        }
                        if (!arrayList3.isEmpty()) {
                            arrayList2.addAll(arrayList3);
                            arrayList3.clear();
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        if (this.b == null) {
            Semaphore semaphore = this.c.f;
            if (semaphore != null) {
                semaphore.release();
            }
            return false;
        }
        return true;
    }

    @Override
    public final Object next() {
        Object obj = this.b;
        if (obj != null) {
            return obj;
        }
        pb5.o();
        return null;
    }
}
