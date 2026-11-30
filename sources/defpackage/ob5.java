package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ob5 extends lne {
    public final ArrayList a;
    public final ArrayList b;
    public final rb5 c;

    public ob5(rb5 rb5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = rb5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override
    public final boolean b(int i, int i2) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        rb5 rb5Var = this.c;
        if (i < size && i2 < rb5Var.e.size()) {
            return ((fd2) arrayList.get(i)).equals(rb5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = rb5Var.e;
        ArrayList arrayList3 = rb5Var.e;
        ArrayList arrayList4 = rb5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (a77.B1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == a77.B1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            groupCallParticipant = ((fd2) arrayList.get(i)).a;
        } else {
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            groupCallParticipant2 = ((fd2) arrayList3.get(i2)).a;
        } else {
            groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList4.get(size3);
        }
        if (a77.B1(groupCallParticipant.peer) == a77.B1(groupCallParticipant2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        rb5 rb5Var = this.c;
        return rb5Var.f.size() + rb5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
