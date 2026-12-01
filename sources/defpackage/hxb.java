package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class hxb implements Runnable {
    public final byte a;
    public final Object b;

    public hxb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        as2 as2Var = (as2) this.b;
        synchronized (((AtomicMarkableReference) as2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) as2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) as2Var.h).getReference();
                ((AtomicMarkableReference) as2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((cj7) as2Var.a).i((String) as2Var.c, str);
        }
    }

    private final void b() {
        wj4 wj4Var = (wj4) this.b;
        Map map = null;
        ((AtomicReference) wj4Var.c).set(null);
        synchronized (wj4Var) {
            if (((AtomicMarkableReference) wj4Var.b).isMarked()) {
                map = ((w06) ((AtomicMarkableReference) wj4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) wj4Var.b;
                atomicMarkableReference.set((w06) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            as2 as2Var = (as2) wj4Var.d;
            ((cj7) as2Var.a).h((String) as2Var.c, map, wj4Var.a);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hxb.run():void");
    }
}
