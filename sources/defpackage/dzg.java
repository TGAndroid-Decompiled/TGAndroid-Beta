package defpackage;

import java.io.IOException;
public abstract class dzg implements Cloneable {
    public final hzg a;
    public hzg b;
    public boolean c = false;

    public dzg(hzg hzgVar) {
        this.a = hzgVar;
        this.b = (hzg) hzgVar.d(4);
    }

    public static void b(hzg hzgVar, hzg hzgVar2) {
        z7h z7hVar = z7h.c;
        z7hVar.getClass();
        z7hVar.a(hzgVar.getClass()).d(hzgVar, hzgVar2);
    }

    public final void a(hzg hzgVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, hzgVar);
    }

    public final void c(byte[] bArr, int i, lwg lwgVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            z7h z7hVar = z7h.c;
            hzg hzgVar = this.b;
            z7hVar.getClass();
            q8h a = z7hVar.a(hzgVar.getClass());
            hzg hzgVar2 = this.b;
            ?? obj = new Object();
            lwgVar.getClass();
            a.c(hzgVar2, bArr, 0, i, obj);
        } catch (z0h e) {
            throw e;
        } catch (IOException e2) {
            zwd.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw z0h.a();
        }
    }

    public final Object clone() {
        dzg dzgVar = (dzg) this.a.d(5);
        dzgVar.a(e());
        return dzgVar;
    }

    public final void d() {
        hzg hzgVar = (hzg) this.b.d(4);
        b(hzgVar, this.b);
        this.b = hzgVar;
    }

    public final hzg e() {
        boolean z = this.c;
        hzg hzgVar = this.b;
        if (z) {
            return hzgVar;
        }
        z7h z7hVar = z7h.c;
        z7hVar.getClass();
        z7hVar.a(hzgVar.getClass()).b(hzgVar);
        this.c = true;
        return this.b;
    }

    public final hzg f() {
        hzg e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                z7h z7hVar = z7h.c;
                z7hVar.getClass();
                z = z7hVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
