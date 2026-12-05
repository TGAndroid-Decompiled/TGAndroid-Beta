package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qd5 extends hre {
    public final ArrayList a;
    public final ArrayList b;
    public final td5 c;

    public qd5(td5 td5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = td5Var;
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
        td5 td5Var = this.c;
        if (i < size && i2 < td5Var.e.size()) {
            return ((me2) arrayList.get(i)).equals(td5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = td5Var.e;
        ArrayList arrayList3 = td5Var.e;
        ArrayList arrayList4 = td5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (e97.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == e97.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            groupCallParticipant = ((me2) arrayList.get(i)).a;
        } else {
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            groupCallParticipant2 = ((me2) arrayList3.get(i2)).a;
        } else {
            groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList4.get(size3);
        }
        if (e97.C1(groupCallParticipant.peer) == e97.C1(groupCallParticipant2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        td5 td5Var = this.c;
        return td5Var.f.size() + td5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
