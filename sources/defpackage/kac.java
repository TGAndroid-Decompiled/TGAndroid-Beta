package defpackage;
public final class kac implements Runnable {
    public final byte a;
    public final uac b;

    public kac(uac uacVar, byte b) {
        this.a = b;
        this.b = uacVar;
    }

    @Override
    public final void run() {
        ob6 ob6Var;
        byte b = this.a;
        uac uacVar = this.b;
        switch (b) {
            case 0:
                uacVar.P = null;
                uacVar.j();
                return;
            default:
                long j = uacVar.b;
                if (!uacVar.d && uacVar.y > 0.0f && (ob6Var = (ob6) uacVar.r.getLayoutManager()) != null && ob6Var.M0() >= uacVar.s.c.size() - 3) {
                    if (uacVar.i()) {
                        uacVar.j();
                        return;
                    }
                    b9c b9cVar = mj7.s1(uacVar.a).j4;
                    long j2 = -j;
                    if (!b9cVar.e(j2)) {
                        b9cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
