package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gh2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public gh2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, fh2 fh2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!yl5.t5 && fh2Var.f.size() % 2 == 1) {
                fh2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gh2.class == obj.getClass()) {
            gh2 gh2Var = (gh2) obj;
            if (this.b == gh2Var.b && fi7.F1(this.a.peer) == fi7.F1(gh2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
