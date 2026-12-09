package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qsd extends jkd {
    public final xsd c;

    public qsd(xsd xsdVar) {
        super((byte) 1);
        this.c = xsdVar;
    }

    @Override
    public final void T(us usVar, String str, String str2, boolean z) {
        xsd xsdVar = this.c;
        xsdVar.u = usVar;
        xsdVar.v = str;
        enf enfVar = new enf(new Status(0, null, null, null), usVar, str, str2, z);
        synchronized (xsdVar.s) {
            TaskCompletionSource taskCompletionSource = xsdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(enfVar);
            }
            xsdVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        xsd xsdVar = this.c;
        xsd.g(xsdVar, i);
        if (xsdVar.E != null) {
            xsd.k(xsdVar).post(new asd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        xsd.g(this.c, i);
    }

    @Override
    public final void Y(yid yidVar) {
        xsd.k(this.c).post(new iw4(this, yidVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        xsd.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        xsd.k(this.c).post(new asd(this, i, (byte) 1));
    }

    @Override
    public final void c0(kjd kjdVar) {
        xsd.k(this.c).post(new qzd(this, kjdVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        xsd.k(this.c).post(new asd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        xsd.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        xsd.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        xsd.k(this.c).post(new asd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        xsd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        xsd.k(this.c).post(new f02(this, str, str2, false, (byte) 5));
    }
}
