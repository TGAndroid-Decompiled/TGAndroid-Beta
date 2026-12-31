package defpackage;

import java.util.ArrayList;
public final class s6f implements Runnable {
    public final byte a;
    public final b7f b;

    public s6f(b7f b7fVar, byte b) {
        this.a = b;
        this.b = b7fVar;
    }

    @Override
    public final void run() {
        l86 l86Var;
        byte b = this.a;
        b7f b7fVar = this.b;
        switch (b) {
            case 0:
                b7fVar.S = null;
                b7fVar.j();
                return;
            default:
                long j = b7fVar.b;
                if (!b7fVar.d && b7fVar.y > 0.0f && (l86Var = (l86) b7fVar.r.getLayoutManager()) != null && l86Var.M0() >= ((ArrayList) b7fVar.s.d).size() - 3) {
                    if (b7fVar.i()) {
                        b7fVar.j();
                        return;
                    }
                    r5f r5fVar = gg7.w1(b7fVar.a).m4;
                    long j2 = -j;
                    if (!r5fVar.f(j2)) {
                        r5fVar.p(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
