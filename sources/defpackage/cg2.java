package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cg2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public cg2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, bg2 bg2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!rk5.t5 && bg2Var.f.size() % 2 == 1) {
                bg2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cg2.class == obj.getClass()) {
            cg2 cg2Var = (cg2) obj;
            if (this.b == cg2Var.b && ug7.C1(this.a.peer) == ug7.C1(cg2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
