package defpackage;

import java.io.IOException;
public abstract class eth implements Cloneable {
    public final ith a;
    public ith b;
    public boolean c = false;

    public eth(ith ithVar) {
        this.a = ithVar;
        this.b = (ith) ithVar.d(4);
    }

    public static void b(ith ithVar, ith ithVar2) {
        z1i z1iVar = z1i.c;
        z1iVar.getClass();
        z1iVar.a(ithVar.getClass()).f(ithVar, ithVar2);
    }

    public final void a(ith ithVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, ithVar);
    }

    public final void c(byte[] bArr, int i, mqh mqhVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            z1i z1iVar = z1i.c;
            ith ithVar = this.b;
            z1iVar.getClass();
            s2i a = z1iVar.a(ithVar.getClass());
            ith ithVar2 = this.b;
            ?? obj = new Object();
            mqhVar.getClass();
            a.c(ithVar2, bArr, 0, i, obj);
        } catch (bvh e) {
            throw e;
        } catch (IOException e2) {
            cze.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw bvh.a();
        }
    }

    public final Object clone() {
        eth ethVar = (eth) this.a.d(5);
        ethVar.a(e());
        return ethVar;
    }

    public final void d() {
        ith ithVar = (ith) this.b.d(4);
        b(ithVar, this.b);
        this.b = ithVar;
    }

    public final ith e() {
        boolean z = this.c;
        ith ithVar = this.b;
        if (z) {
            return ithVar;
        }
        z1i z1iVar = z1i.c;
        z1iVar.getClass();
        z1iVar.a(ithVar.getClass()).b(ithVar);
        this.c = true;
        return this.b;
    }

    public final ith f() {
        ith e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                z1i z1iVar = z1i.c;
                z1iVar.getClass();
                z = z1iVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
