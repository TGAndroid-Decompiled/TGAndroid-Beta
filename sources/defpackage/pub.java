package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class pub implements Runnable {
    public final byte a;
    public final Object b;

    public pub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        os2 os2Var = (os2) this.b;
        synchronized (((AtomicMarkableReference) os2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) os2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) os2Var.h).getReference();
                ((AtomicMarkableReference) os2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((hk7) os2Var.a).i((String) os2Var.c, str);
        }
    }

    private final void b() {
        bl4 bl4Var = (bl4) this.b;
        Map map = null;
        ((AtomicReference) bl4Var.c).set(null);
        synchronized (bl4Var) {
            if (((AtomicMarkableReference) bl4Var.b).isMarked()) {
                map = ((b26) ((AtomicMarkableReference) bl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bl4Var.b;
                atomicMarkableReference.set((b26) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            os2 os2Var = (os2) bl4Var.d;
            ((hk7) os2Var.a).h((String) os2Var.c, map, bl4Var.a);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pub.run():void");
    }
}
