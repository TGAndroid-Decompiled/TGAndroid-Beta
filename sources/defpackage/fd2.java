package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fd2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public fd2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, ed2 ed2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!lb5.u5 && ed2Var.f.size() % 2 == 1) {
                ed2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fd2.class == obj.getClass()) {
            fd2 fd2Var = (fd2) obj;
            if (this.b == fd2Var.b && a77.B1(this.a.peer) == a77.B1(fd2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
