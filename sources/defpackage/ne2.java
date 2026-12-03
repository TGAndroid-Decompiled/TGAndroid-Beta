package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ne2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public ne2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, me2 me2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!fd5.q5 && me2Var.f.size() % 2 == 1) {
                me2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ne2.class == obj.getClass()) {
            ne2 ne2Var = (ne2) obj;
            if (this.b == ne2Var.b && u87.C1(this.a.peer) == u87.C1(ne2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
