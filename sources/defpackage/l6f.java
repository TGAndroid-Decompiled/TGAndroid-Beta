package defpackage;

import java.io.IOException;
public abstract class l6f implements Cloneable {
    public final p6f a;
    public p6f b;
    public boolean c = false;

    public l6f(p6f p6fVar) {
        this.a = p6fVar;
        this.b = (p6f) p6fVar.d(4);
    }

    public static void b(p6f p6fVar, p6f p6fVar2) {
        hff hffVar = hff.c;
        hffVar.getClass();
        hffVar.a(p6fVar.getClass()).d(p6fVar, p6fVar2);
    }

    public final void a(p6f p6fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, p6fVar);
    }

    public final void c(byte[] bArr, int i, t3f t3fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            hff hffVar = hff.c;
            p6f p6fVar = this.b;
            hffVar.getClass();
            zff a = hffVar.a(p6fVar.getClass());
            p6f p6fVar2 = this.b;
            ?? obj = new Object();
            t3fVar.getClass();
            a.c(p6fVar2, bArr, 0, i, obj);
        } catch (h8f e) {
            throw e;
        } catch (IOException e2) {
            gic.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw h8f.a();
        }
    }

    public final Object clone() {
        l6f l6fVar = (l6f) this.a.d(5);
        l6fVar.a(e());
        return l6fVar;
    }

    public final void d() {
        p6f p6fVar = (p6f) this.b.d(4);
        b(p6fVar, this.b);
        this.b = p6fVar;
    }

    public final p6f e() {
        boolean z = this.c;
        p6f p6fVar = this.b;
        if (z) {
            return p6fVar;
        }
        hff hffVar = hff.c;
        hffVar.getClass();
        hffVar.a(p6fVar.getClass()).b(p6fVar);
        this.c = true;
        return this.b;
    }

    public final p6f f() {
        p6f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                hff hffVar = hff.c;
                hffVar.getClass();
                z = hffVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
