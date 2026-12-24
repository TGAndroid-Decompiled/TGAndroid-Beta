package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class eyb implements Runnable {
    public final byte a;
    public final Object b;

    public eyb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        eh4 eh4Var = (eh4) this.b;
        synchronized (((AtomicMarkableReference) eh4Var.h)) {
            z = false;
            if (((AtomicMarkableReference) eh4Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) eh4Var.h).getReference();
                ((AtomicMarkableReference) eh4Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((ln7) eh4Var.b).i((String) eh4Var.a, str);
        }
    }

    private final void b() {
        sl4 sl4Var = (sl4) this.b;
        Map map = null;
        ((AtomicReference) sl4Var.c).set(null);
        synchronized (sl4Var) {
            if (((AtomicMarkableReference) sl4Var.b).isMarked()) {
                map = ((v46) ((AtomicMarkableReference) sl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) sl4Var.b;
                atomicMarkableReference.set((v46) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            eh4 eh4Var = (eh4) sl4Var.d;
            ((ln7) eh4Var.b).h((String) eh4Var.a, map, sl4Var.a);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eyb.run():void");
    }
}
