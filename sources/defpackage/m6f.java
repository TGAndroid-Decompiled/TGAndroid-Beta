package defpackage;

import java.io.IOException;
public abstract class m6f implements Cloneable {
    public final q6f a;
    public q6f b;
    public boolean c = false;

    public m6f(q6f q6fVar) {
        this.a = q6fVar;
        this.b = (q6f) q6fVar.d(4);
    }

    public static void b(q6f q6fVar, q6f q6fVar2) {
        iff iffVar = iff.c;
        iffVar.getClass();
        iffVar.a(q6fVar.getClass()).d(q6fVar, q6fVar2);
    }

    public final void a(q6f q6fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, q6fVar);
    }

    public final void c(byte[] bArr, int i, t3f t3fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            iff iffVar = iff.c;
            q6f q6fVar = this.b;
            iffVar.getClass();
            agf a = iffVar.a(q6fVar.getClass());
            q6f q6fVar2 = this.b;
            ?? obj = new Object();
            t3fVar.getClass();
            a.c(q6fVar2, bArr, 0, i, obj);
        } catch (i8f e) {
            throw e;
        } catch (IOException e2) {
            xhc.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw i8f.a();
        }
    }

    public final Object clone() {
        m6f m6fVar = (m6f) this.a.d(5);
        m6fVar.a(e());
        return m6fVar;
    }

    public final void d() {
        q6f q6fVar = (q6f) this.b.d(4);
        b(q6fVar, this.b);
        this.b = q6fVar;
    }

    public final q6f e() {
        boolean z = this.c;
        q6f q6fVar = this.b;
        if (z) {
            return q6fVar;
        }
        iff iffVar = iff.c;
        iffVar.getClass();
        iffVar.a(q6fVar.getClass()).b(q6fVar);
        this.c = true;
        return this.b;
    }

    public final q6f f() {
        q6f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                iff iffVar = iff.c;
                iffVar.getClass();
                z = iffVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
