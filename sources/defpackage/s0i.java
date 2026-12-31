package defpackage;

import java.io.IOException;
public abstract class s0i implements Cloneable {
    public final w0i a;
    public w0i b;
    public boolean c = false;

    public s0i(w0i w0iVar) {
        this.a = w0iVar;
        this.b = (w0i) w0iVar.d(4);
    }

    public static void b(w0i w0iVar, w0i w0iVar2) {
        o9i o9iVar = o9i.c;
        o9iVar.getClass();
        o9iVar.a(w0iVar.getClass()).f(w0iVar, w0iVar2);
    }

    public final void a(w0i w0iVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, w0iVar);
    }

    public final void c(byte[] bArr, int i, ayh ayhVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            o9i o9iVar = o9i.c;
            w0i w0iVar = this.b;
            o9iVar.getClass();
            gai a = o9iVar.a(w0iVar.getClass());
            w0i w0iVar2 = this.b;
            ?? obj = new Object();
            ayhVar.getClass();
            a.c(w0iVar2, bArr, 0, i, obj);
        } catch (IndexOutOfBoundsException unused) {
            throw p2i.a();
        } catch (p2i e) {
            throw e;
        } catch (IOException e2) {
            v8f.h("Reading from byte array should not throw IOException.", e2);
        }
    }

    public final Object clone() {
        s0i s0iVar = (s0i) this.a.d(5);
        s0iVar.a(e());
        return s0iVar;
    }

    public final void d() {
        w0i w0iVar = (w0i) this.b.d(4);
        b(w0iVar, this.b);
        this.b = w0iVar;
    }

    public final w0i e() {
        boolean z = this.c;
        w0i w0iVar = this.b;
        if (z) {
            return w0iVar;
        }
        o9i o9iVar = o9i.c;
        o9iVar.getClass();
        o9iVar.a(w0iVar.getClass()).b(w0iVar);
        this.c = true;
        return this.b;
    }

    public final w0i f() {
        w0i e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                o9i o9iVar = o9i.c;
                o9iVar.getClass();
                z = o9iVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
