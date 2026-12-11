package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
public final class kg9 implements Iterator {
    public int a;
    public Object b;
    public final lg9 c;

    public kg9(lg9 lg9Var) {
        this.c = lg9Var;
        this.a = lg9Var.b.size();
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
                lg9 lg9Var = this.c;
                if (lg9Var.a) {
                    ArrayList arrayList2 = lg9Var.b;
                    ArrayList arrayList3 = lg9Var.d;
                    ArrayList arrayList4 = lg9Var.c;
                    if (lg9Var.e) {
                        lg9Var.e = false;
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
        pb5.n();
        return null;
    }
}
