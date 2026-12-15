package defpackage;

import java.io.IOException;
public abstract class p2f implements Cloneable {
    public final t2f a;
    public t2f b;
    public boolean c = false;

    public p2f(t2f t2fVar) {
        this.a = t2fVar;
        this.b = (t2f) t2fVar.d(4);
    }

    public static void b(t2f t2fVar, t2f t2fVar2) {
        lbf lbfVar = lbf.c;
        lbfVar.getClass();
        lbfVar.a(t2fVar.getClass()).d(t2fVar, t2fVar2);
    }

    public final void a(t2f t2fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, t2fVar);
    }

    public final void c(byte[] bArr, int i, xze xzeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            lbf lbfVar = lbf.c;
            t2f t2fVar = this.b;
            lbfVar.getClass();
            dcf a = lbfVar.a(t2fVar.getClass());
            t2f t2fVar2 = this.b;
            ?? obj = new Object();
            xzeVar.getClass();
            a.c(t2fVar2, bArr, 0, i, obj);
        } catch (l4f e) {
            throw e;
        } catch (IOException e2) {
            gfc.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw l4f.a();
        }
    }

    public final Object clone() {
        p2f p2fVar = (p2f) this.a.d(5);
        p2fVar.a(e());
        return p2fVar;
    }

    public final void d() {
        t2f t2fVar = (t2f) this.b.d(4);
        b(t2fVar, this.b);
        this.b = t2fVar;
    }

    public final t2f e() {
        boolean z = this.c;
        t2f t2fVar = this.b;
        if (z) {
            return t2fVar;
        }
        lbf lbfVar = lbf.c;
        lbfVar.getClass();
        lbfVar.a(t2fVar.getClass()).b(t2fVar);
        this.c = true;
        return this.b;
    }

    public final t2f f() {
        t2f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                lbf lbfVar = lbf.c;
                lbfVar.getClass();
                z = lbfVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
