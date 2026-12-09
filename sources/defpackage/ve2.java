package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ve2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public ve2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, ue2 ue2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!xe5.q5 && ue2Var.f.size() % 2 == 1) {
                ue2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ve2.class == obj.getClass()) {
            ve2 ve2Var = (ve2) obj;
            if (this.b == ve2Var.b && pa7.C1(this.a.peer) == pa7.C1(ve2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
