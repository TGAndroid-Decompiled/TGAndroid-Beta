package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class e68 implements jg6 {
    public final long a;
    public final w93 b;
    public final byte c;
    public final mab d;
    public final d68 e;
    public volatile Object f;

    public e68(uga ugaVar) {
        this.d = new mab((q93) ugaVar.c);
        this.b = (w93) ugaVar.d;
        this.c = (byte) 4;
        this.e = (d68) ugaVar.e;
        this.a = eg6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        u93 u93Var = new u93(this.d, this.b);
        try {
            u93Var.a.open(u93Var.b);
            u93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.w(uri, u93Var);
            try {
                u93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = wkc.a;
            try {
                u93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public e68(q93 q93Var, w93 w93Var, int i, d68 d68Var) {
        this.d = new mab(q93Var);
        this.b = w93Var;
        this.c = i;
        this.e = d68Var;
        this.a = eg6.h.getAndIncrement();
    }
}
