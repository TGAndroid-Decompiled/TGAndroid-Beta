package defpackage;

import org.telegram.tgnet.TLRPC;
public final class re2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public re2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, qe2 qe2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!td5.q5 && qe2Var.f.size() % 2 == 1) {
                qe2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && re2.class == obj.getClass()) {
            re2 re2Var = (re2) obj;
            if (this.b == re2Var.b && k97.C1(this.a.peer) == k97.C1(re2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
