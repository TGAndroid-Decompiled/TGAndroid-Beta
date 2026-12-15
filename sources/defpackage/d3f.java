package defpackage;

import java.io.IOException;
public abstract class d3f implements Cloneable {
    public final h3f a;
    public h3f b;
    public boolean c = false;

    public d3f(h3f h3fVar) {
        this.a = h3fVar;
        this.b = (h3f) h3fVar.d(4);
    }

    public static void b(h3f h3fVar, h3f h3fVar2) {
        zbf zbfVar = zbf.c;
        zbfVar.getClass();
        zbfVar.a(h3fVar.getClass()).d(h3fVar, h3fVar2);
    }

    public final void a(h3f h3fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, h3fVar);
    }

    public final void c(byte[] bArr, int i, l0f l0fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            zbf zbfVar = zbf.c;
            h3f h3fVar = this.b;
            zbfVar.getClass();
            rcf a = zbfVar.a(h3fVar.getClass());
            h3f h3fVar2 = this.b;
            ?? obj = new Object();
            l0fVar.getClass();
            a.c(h3fVar2, bArr, 0, i, obj);
        } catch (z4f e) {
            throw e;
        } catch (IOException e2) {
            rfc.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw z4f.a();
        }
    }

    public final Object clone() {
        d3f d3fVar = (d3f) this.a.d(5);
        d3fVar.a(e());
        return d3fVar;
    }

    public final void d() {
        h3f h3fVar = (h3f) this.b.d(4);
        b(h3fVar, this.b);
        this.b = h3fVar;
    }

    public final h3f e() {
        boolean z = this.c;
        h3f h3fVar = this.b;
        if (z) {
            return h3fVar;
        }
        zbf zbfVar = zbf.c;
        zbfVar.getClass();
        zbfVar.a(h3fVar.getClass()).b(h3fVar);
        this.c = true;
        return this.b;
    }

    public final h3f f() {
        h3f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                zbf zbfVar = zbf.c;
                zbfVar.getClass();
                z = zbfVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
