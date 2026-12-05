package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class q48 implements ze6 {
    public final long a;
    public final m93 b;
    public final byte c;
    public final h9b d;
    public final p48 e;
    public volatile Object f;

    public q48(s6d s6dVar) {
        this.d = new h9b((g93) s6dVar.b);
        this.b = (m93) s6dVar.c;
        this.c = (byte) 4;
        this.e = (p48) s6dVar.d;
        this.a = ue6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        k93 k93Var = new k93(this.d, this.b);
        try {
            k93Var.a.open(k93Var.b);
            k93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.y(uri, k93Var);
            try {
                k93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = wjc.a;
            try {
                k93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void e() {
    }

    public q48(g93 g93Var, m93 m93Var, int i, p48 p48Var) {
        this.d = new h9b(g93Var);
        this.b = m93Var;
        this.c = i;
        this.e = p48Var;
        this.a = ue6.h.getAndIncrement();
    }
}
