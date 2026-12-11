package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class hub implements Runnable {
    public final byte a;
    public final Object b;

    public hub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        ws2 ws2Var = (ws2) this.b;
        synchronized (((AtomicMarkableReference) ws2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) ws2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) ws2Var.h).getReference();
                ((AtomicMarkableReference) ws2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((gl7) ws2Var.a).i((String) ws2Var.c, str);
        }
    }

    private final void b() {
        hl4 hl4Var = (hl4) this.b;
        Map map = null;
        ((AtomicReference) hl4Var.c).set(null);
        synchronized (hl4Var) {
            if (((AtomicMarkableReference) hl4Var.b).isMarked()) {
                map = ((j36) ((AtomicMarkableReference) hl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) hl4Var.b;
                atomicMarkableReference.set((j36) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ws2 ws2Var = (ws2) hl4Var.d;
            ((gl7) ws2Var.a).h((String) ws2Var.c, map, hl4Var.a);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hub.run():void");
    }
}
