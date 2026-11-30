package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ed2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public ed2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, dd2 dd2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!ha5.u5 && dd2Var.f.size() % 2 == 1) {
                dd2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ed2.class == obj.getClass()) {
            ed2 ed2Var = (ed2) obj;
            if (this.b == ed2Var.b && y57.B1(this.a.peer) == y57.B1(ed2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
