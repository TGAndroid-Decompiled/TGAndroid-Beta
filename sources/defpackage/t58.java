package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class t58 implements ig6 {
    public final long a;
    public final u93 b;
    public final byte c;
    public final hab d;
    public final s58 e;
    public volatile Object f;

    public t58(mga mgaVar) {
        this.d = new hab((o93) mgaVar.c);
        this.b = (u93) mgaVar.d;
        this.c = (byte) 4;
        this.e = (s58) mgaVar.e;
        this.a = dg6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        s93 s93Var = new s93(this.d, this.b);
        try {
            s93Var.a.open(s93Var.b);
            s93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.w(uri, s93Var);
            try {
                s93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = nkc.a;
            try {
                s93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public t58(o93 o93Var, u93 u93Var, int i, s58 s58Var) {
        this.d = new hab(o93Var);
        this.b = u93Var;
        this.c = i;
        this.e = s58Var;
        this.a = dg6.h.getAndIncrement();
    }
}
