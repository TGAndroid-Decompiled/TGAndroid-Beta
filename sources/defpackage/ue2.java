package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ue2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public ue2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, te2 te2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!xe5.q5 && te2Var.f.size() % 2 == 1) {
                te2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ue2.class == obj.getClass()) {
            ue2 ue2Var = (ue2) obj;
            if (this.b == ue2Var.b && ca7.C1(this.a.peer) == ca7.C1(ue2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
