package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eh2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public eh2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, dh2 dh2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!ul5.t5 && dh2Var.f.size() % 2 == 1) {
                dh2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eh2.class == obj.getClass()) {
            eh2 eh2Var = (eh2) obj;
            if (this.b == eh2Var.b && qh7.F1(this.a.peer) == qh7.F1(eh2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
