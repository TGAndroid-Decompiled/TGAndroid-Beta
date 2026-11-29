package defpackage;
public final class d3c implements Runnable {
    public final byte a;
    public final o3c b;

    public d3c(o3c o3cVar, byte b) {
        this.a = b;
        this.b = o3cVar;
    }

    @Override
    public final void run() {
        v66 v66Var;
        byte b = this.a;
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                o3cVar.P = null;
                o3cVar.j();
                return;
            default:
                long j = o3cVar.b;
                if (!o3cVar.d && o3cVar.y > 0.0f && (v66Var = (v66) o3cVar.r.getLayoutManager()) != null && v66Var.M0() >= o3cVar.s.c.size() - 3) {
                    if (o3cVar.i()) {
                        o3cVar.j();
                        return;
                    }
                    s1c s1cVar = ye7.t1(o3cVar.a).h4;
                    long j2 = -j;
                    if (!s1cVar.e(j2)) {
                        s1cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
