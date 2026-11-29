package defpackage;

import java.io.IOException;
public abstract class jve implements Cloneable {
    public final nve a;
    public nve b;
    public boolean c = false;

    public jve(nve nveVar) {
        this.a = nveVar;
        this.b = (nve) nveVar.d(4);
    }

    public static void b(nve nveVar, nve nveVar2) {
        f4f f4fVar = f4f.c;
        f4fVar.getClass();
        f4fVar.a(nveVar.getClass()).e(nveVar, nveVar2);
    }

    public final void a(nve nveVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, nveVar);
    }

    public final void c(byte[] bArr, int i, rse rseVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            f4f f4fVar = f4f.c;
            nve nveVar = this.b;
            f4fVar.getClass();
            x4f a = f4fVar.a(nveVar.getClass());
            nve nveVar2 = this.b;
            ?? obj = new Object();
            rseVar.getClass();
            a.c(nveVar2, bArr, 0, i, obj);
        } catch (fxe e) {
            throw e;
        } catch (IOException e2) {
            okb.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw fxe.a();
        }
    }

    public final Object clone() {
        jve jveVar = (jve) this.a.d(5);
        jveVar.a(e());
        return jveVar;
    }

    public final void d() {
        nve nveVar = (nve) this.b.d(4);
        b(nveVar, this.b);
        this.b = nveVar;
    }

    public final nve e() {
        boolean z = this.c;
        nve nveVar = this.b;
        if (z) {
            return nveVar;
        }
        f4f f4fVar = f4f.c;
        f4fVar.getClass();
        f4fVar.a(nveVar.getClass()).b(nveVar);
        this.c = true;
        return this.b;
    }

    public final nve f() {
        nve e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                f4f f4fVar = f4f.c;
                f4fVar.getClass();
                z = f4fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
