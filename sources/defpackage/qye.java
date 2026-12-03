package defpackage;

import java.io.IOException;
public abstract class qye implements Cloneable {
    public final uye a;
    public uye b;
    public boolean c = false;

    public qye(uye uyeVar) {
        this.a = uyeVar;
        this.b = (uye) uyeVar.d(4);
    }

    public static void b(uye uyeVar, uye uyeVar2) {
        m7f m7fVar = m7f.c;
        m7fVar.getClass();
        m7fVar.a(uyeVar.getClass()).e(uyeVar, uyeVar2);
    }

    public final void a(uye uyeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, uyeVar);
    }

    public final void c(byte[] bArr, int i, yve yveVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            m7f m7fVar = m7f.c;
            uye uyeVar = this.b;
            m7fVar.getClass();
            e8f a = m7fVar.a(uyeVar.getClass());
            uye uyeVar2 = this.b;
            ?? obj = new Object();
            yveVar.getClass();
            a.c(uyeVar2, bArr, 0, i, obj);
        } catch (m0f e) {
            throw e;
        } catch (IOException e2) {
            qkc.f("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw m0f.a();
        }
    }

    public final Object clone() {
        qye qyeVar = (qye) this.a.d(5);
        qyeVar.a(e());
        return qyeVar;
    }

    public final void d() {
        uye uyeVar = (uye) this.b.d(4);
        b(uyeVar, this.b);
        this.b = uyeVar;
    }

    public final uye e() {
        boolean z = this.c;
        uye uyeVar = this.b;
        if (z) {
            return uyeVar;
        }
        m7f m7fVar = m7f.c;
        m7fVar.getClass();
        m7fVar.a(uyeVar.getClass()).b(uyeVar);
        this.c = true;
        return this.b;
    }

    public final uye f() {
        uye e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                m7f m7fVar = m7f.c;
                m7fVar.getClass();
                z = m7fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
