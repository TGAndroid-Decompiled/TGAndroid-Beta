package defpackage;

import java.io.IOException;
public abstract class rye implements Cloneable {
    public final vye a;
    public vye b;
    public boolean c = false;

    public rye(vye vyeVar) {
        this.a = vyeVar;
        this.b = (vye) vyeVar.d(4);
    }

    public static void b(vye vyeVar, vye vyeVar2) {
        n7f n7fVar = n7f.c;
        n7fVar.getClass();
        n7fVar.a(vyeVar.getClass()).e(vyeVar, vyeVar2);
    }

    public final void a(vye vyeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, vyeVar);
    }

    public final void c(byte[] bArr, int i, zve zveVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            n7f n7fVar = n7f.c;
            vye vyeVar = this.b;
            n7fVar.getClass();
            f8f a = n7fVar.a(vyeVar.getClass());
            vye vyeVar2 = this.b;
            ?? obj = new Object();
            zveVar.getClass();
            a.c(vyeVar2, bArr, 0, i, obj);
        } catch (n0f e) {
            throw e;
        } catch (IOException e2) {
            rkc.f("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw n0f.a();
        }
    }

    public final Object clone() {
        rye ryeVar = (rye) this.a.d(5);
        ryeVar.a(e());
        return ryeVar;
    }

    public final void d() {
        vye vyeVar = (vye) this.b.d(4);
        b(vyeVar, this.b);
        this.b = vyeVar;
    }

    public final vye e() {
        boolean z = this.c;
        vye vyeVar = this.b;
        if (z) {
            return vyeVar;
        }
        n7f n7fVar = n7f.c;
        n7fVar.getClass();
        n7fVar.a(vyeVar.getClass()).b(vyeVar);
        this.c = true;
        return this.b;
    }

    public final vye f() {
        vye e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                n7f n7fVar = n7f.c;
                n7fVar.getClass();
                z = n7fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
