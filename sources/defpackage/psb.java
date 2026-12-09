package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class psb implements Runnable {
    public final byte a;
    public final Object b;

    public psb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        xs2 xs2Var = (xs2) this.b;
        synchronized (((AtomicMarkableReference) xs2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) xs2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) xs2Var.h).getReference();
                ((AtomicMarkableReference) xs2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((tl7) xs2Var.a).i((String) xs2Var.c, str);
        }
    }

    private final void b() {
        hl4 hl4Var = (hl4) this.b;
        Map map = null;
        ((AtomicReference) hl4Var.c).set(null);
        synchronized (hl4Var) {
            if (((AtomicMarkableReference) hl4Var.b).isMarked()) {
                map = ((l36) ((AtomicMarkableReference) hl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) hl4Var.b;
                atomicMarkableReference.set((l36) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            xs2 xs2Var = (xs2) hl4Var.d;
            ((tl7) xs2Var.a).h((String) xs2Var.c, map, hl4Var.a);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.psb.run():void");
    }
}
