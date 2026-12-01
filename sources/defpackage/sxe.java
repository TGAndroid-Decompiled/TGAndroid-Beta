package defpackage;

import java.io.IOException;
public abstract class sxe implements Cloneable {
    public final wxe a;
    public wxe b;
    public boolean c = false;

    public sxe(wxe wxeVar) {
        this.a = wxeVar;
        this.b = (wxe) wxeVar.d(4);
    }

    public static void b(wxe wxeVar, wxe wxeVar2) {
        n6f n6fVar = n6f.c;
        n6fVar.getClass();
        n6fVar.a(wxeVar.getClass()).d(wxeVar, wxeVar2);
    }

    public final void a(wxe wxeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, wxeVar);
    }

    public final void c(byte[] bArr, int i, ave aveVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            n6f n6fVar = n6f.c;
            wxe wxeVar = this.b;
            n6fVar.getClass();
            f7f a = n6fVar.a(wxeVar.getClass());
            wxe wxeVar2 = this.b;
            ?? obj = new Object();
            aveVar.getClass();
            a.c(wxeVar2, bArr, 0, i, obj);
        } catch (oze e) {
            throw e;
        } catch (IOException e2) {
            kic.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw oze.a();
        }
    }

    public final Object clone() {
        sxe sxeVar = (sxe) this.a.d(5);
        sxeVar.a(e());
        return sxeVar;
    }

    public final void d() {
        wxe wxeVar = (wxe) this.b.d(4);
        b(wxeVar, this.b);
        this.b = wxeVar;
    }

    public final wxe e() {
        boolean z = this.c;
        wxe wxeVar = this.b;
        if (z) {
            return wxeVar;
        }
        n6f n6fVar = n6f.c;
        n6fVar.getClass();
        n6fVar.a(wxeVar.getClass()).b(wxeVar);
        this.c = true;
        return this.b;
    }

    public final wxe f() {
        wxe e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                n6f n6fVar = n6f.c;
                n6fVar.getClass();
                z = n6fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
