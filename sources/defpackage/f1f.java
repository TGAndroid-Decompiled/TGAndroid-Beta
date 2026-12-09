package defpackage;

import java.io.IOException;
public abstract class f1f implements Cloneable {
    public final j1f a;
    public j1f b;
    public boolean c = false;

    public f1f(j1f j1fVar) {
        this.a = j1fVar;
        this.b = (j1f) j1fVar.d(4);
    }

    public static void b(j1f j1fVar, j1f j1fVar2) {
        baf bafVar = baf.c;
        bafVar.getClass();
        bafVar.a(j1fVar.getClass()).e(j1fVar, j1fVar2);
    }

    public final void a(j1f j1fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, j1fVar);
    }

    public final void c(byte[] bArr, int i, nye nyeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            baf bafVar = baf.c;
            j1f j1fVar = this.b;
            bafVar.getClass();
            taf a = bafVar.a(j1fVar.getClass());
            j1f j1fVar2 = this.b;
            ?? obj = new Object();
            nyeVar.getClass();
            a.d(j1fVar2, bArr, 0, i, obj);
        } catch (b3f e) {
            throw e;
        } catch (IOException e2) {
            ffc.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw b3f.a();
        }
    }

    public final Object clone() {
        f1f f1fVar = (f1f) this.a.d(5);
        f1fVar.a(e());
        return f1fVar;
    }

    public final void d() {
        j1f j1fVar = (j1f) this.b.d(4);
        b(j1fVar, this.b);
        this.b = j1fVar;
    }

    public final j1f e() {
        boolean z = this.c;
        j1f j1fVar = this.b;
        if (z) {
            return j1fVar;
        }
        baf bafVar = baf.c;
        bafVar.getClass();
        bafVar.a(j1fVar.getClass()).b(j1fVar);
        this.c = true;
        return this.b;
    }

    public final j1f f() {
        j1f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                baf bafVar = baf.c;
                bafVar.getClass();
                z = bafVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
