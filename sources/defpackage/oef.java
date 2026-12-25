package defpackage;

import java.io.IOException;
public abstract class oef implements Cloneable {
    public final sef a;
    public sef b;
    public boolean c = false;

    public oef(sef sefVar) {
        this.a = sefVar;
        this.b = (sef) sefVar.d(4);
    }

    public static void b(sef sefVar, sef sefVar2) {
        jnf jnfVar = jnf.c;
        jnfVar.getClass();
        jnfVar.a(sefVar.getClass()).e(sefVar, sefVar2);
    }

    public final void a(sef sefVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, sefVar);
    }

    public final void c(byte[] bArr, int i, wbf wbfVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            jnf jnfVar = jnf.c;
            sef sefVar = this.b;
            jnfVar.getClass();
            bof a = jnfVar.a(sefVar.getClass());
            sef sefVar2 = this.b;
            ?? obj = new Object();
            wbfVar.getClass();
            a.c(sefVar2, bArr, 0, i, obj);
        } catch (kgf e) {
            throw e;
        } catch (IOException e2) {
            qac.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw kgf.a();
        }
    }

    public final Object clone() {
        oef oefVar = (oef) this.a.d(5);
        oefVar.a(e());
        return oefVar;
    }

    public final void d() {
        sef sefVar = (sef) this.b.d(4);
        b(sefVar, this.b);
        this.b = sefVar;
    }

    public final sef e() {
        boolean z = this.c;
        sef sefVar = this.b;
        if (z) {
            return sefVar;
        }
        jnf jnfVar = jnf.c;
        jnfVar.getClass();
        jnfVar.a(sefVar.getClass()).b(sefVar);
        this.c = true;
        return this.b;
    }

    public final sef f() {
        sef e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                jnf jnfVar = jnf.c;
                jnfVar.getClass();
                z = jnfVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
