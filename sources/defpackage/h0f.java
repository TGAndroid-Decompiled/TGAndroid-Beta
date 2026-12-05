package defpackage;

import java.io.IOException;
public abstract class h0f implements Cloneable {
    public final l0f a;
    public l0f b;
    public boolean c = false;

    public h0f(l0f l0fVar) {
        this.a = l0fVar;
        this.b = (l0f) l0fVar.d(4);
    }

    public static void b(l0f l0fVar, l0f l0fVar2) {
        c9f c9fVar = c9f.c;
        c9fVar.getClass();
        c9fVar.a(l0fVar.getClass()).e(l0fVar, l0fVar2);
    }

    public final void a(l0f l0fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, l0fVar);
    }

    public final void c(byte[] bArr, int i, pxe pxeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            c9f c9fVar = c9f.c;
            l0f l0fVar = this.b;
            c9fVar.getClass();
            u9f a = c9fVar.a(l0fVar.getClass());
            l0f l0fVar2 = this.b;
            ?? obj = new Object();
            pxeVar.getClass();
            a.d(l0fVar2, bArr, 0, i, obj);
        } catch (d2f e) {
            throw e;
        } catch (IOException e2) {
            ucc.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw d2f.a();
        }
    }

    public final Object clone() {
        h0f h0fVar = (h0f) this.a.d(5);
        h0fVar.a(e());
        return h0fVar;
    }

    public final void d() {
        l0f l0fVar = (l0f) this.b.d(4);
        b(l0fVar, this.b);
        this.b = l0fVar;
    }

    public final l0f e() {
        boolean z = this.c;
        l0f l0fVar = this.b;
        if (z) {
            return l0fVar;
        }
        c9f c9fVar = c9f.c;
        c9fVar.getClass();
        c9fVar.a(l0fVar.getClass()).b(l0fVar);
        this.c = true;
        return this.b;
    }

    public final l0f f() {
        l0f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                c9f c9fVar = c9f.c;
                c9fVar.getClass();
                z = c9fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
