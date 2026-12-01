package defpackage;

import java.io.IOException;
public abstract class pxe implements Cloneable {
    public final txe a;
    public txe b;
    public boolean c = false;

    public pxe(txe txeVar) {
        this.a = txeVar;
        this.b = (txe) txeVar.d(4);
    }

    public static void b(txe txeVar, txe txeVar2) {
        k6f k6fVar = k6f.c;
        k6fVar.getClass();
        k6fVar.a(txeVar.getClass()).d(txeVar, txeVar2);
    }

    public final void a(txe txeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, txeVar);
    }

    public final void c(byte[] bArr, int i, xue xueVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            k6f k6fVar = k6f.c;
            txe txeVar = this.b;
            k6fVar.getClass();
            c7f a = k6fVar.a(txeVar.getClass());
            txe txeVar2 = this.b;
            ?? obj = new Object();
            xueVar.getClass();
            a.c(txeVar2, bArr, 0, i, obj);
        } catch (IndexOutOfBoundsException unused) {
            throw lze.a();
        } catch (lze e) {
            throw e;
        } catch (IOException e2) {
            hic.g("Reading from byte array should not throw IOException.", e2);
        }
    }

    public final Object clone() {
        pxe pxeVar = (pxe) this.a.d(5);
        pxeVar.a(e());
        return pxeVar;
    }

    public final void d() {
        txe txeVar = (txe) this.b.d(4);
        b(txeVar, this.b);
        this.b = txeVar;
    }

    public final txe e() {
        boolean z = this.c;
        txe txeVar = this.b;
        if (z) {
            return txeVar;
        }
        k6f k6fVar = k6f.c;
        k6fVar.getClass();
        k6fVar.a(txeVar.getClass()).b(txeVar);
        this.c = true;
        return this.b;
    }

    public final txe f() {
        txe e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                k6f k6fVar = k6f.c;
                k6fVar.getClass();
                z = k6fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
