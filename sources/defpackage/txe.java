package defpackage;

import java.io.IOException;
public abstract class txe implements Cloneable {
    public final xxe a;
    public xxe b;
    public boolean c = false;

    public txe(xxe xxeVar) {
        this.a = xxeVar;
        this.b = (xxe) xxeVar.d(4);
    }

    public static void b(xxe xxeVar, xxe xxeVar2) {
        o6f o6fVar = o6f.c;
        o6fVar.getClass();
        o6fVar.a(xxeVar.getClass()).d(xxeVar, xxeVar2);
    }

    public final void a(xxe xxeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, xxeVar);
    }

    public final void c(byte[] bArr, int i, bve bveVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            o6f o6fVar = o6f.c;
            xxe xxeVar = this.b;
            o6fVar.getClass();
            g7f a = o6fVar.a(xxeVar.getClass());
            xxe xxeVar2 = this.b;
            ?? obj = new Object();
            bveVar.getClass();
            a.c(xxeVar2, bArr, 0, i, obj);
        } catch (pze e) {
            throw e;
        } catch (IOException e2) {
            nic.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw pze.a();
        }
    }

    public final Object clone() {
        txe txeVar = (txe) this.a.d(5);
        txeVar.a(e());
        return txeVar;
    }

    public final void d() {
        xxe xxeVar = (xxe) this.b.d(4);
        b(xxeVar, this.b);
        this.b = xxeVar;
    }

    public final xxe e() {
        boolean z = this.c;
        xxe xxeVar = this.b;
        if (z) {
            return xxeVar;
        }
        o6f o6fVar = o6f.c;
        o6fVar.getClass();
        o6fVar.a(xxeVar.getClass()).b(xxeVar);
        this.c = true;
        return this.b;
    }

    public final xxe f() {
        xxe e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                o6f o6fVar = o6f.c;
                o6fVar.getClass();
                z = o6fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
