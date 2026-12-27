package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sl5 extends uqg {
    public final ArrayList a;
    public final ArrayList b;
    public final vl5 c;

    public sl5(vl5 vl5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = vl5Var;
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
        vl5 vl5Var = this.c;
        if (i < size && i2 < vl5Var.e.size()) {
            return ((xg2) arrayList.get(i)).equals(vl5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = vl5Var.e;
        ArrayList arrayList3 = vl5Var.e;
        ArrayList arrayList4 = vl5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (vh7.F1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == vh7.F1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            groupCallParticipant = ((xg2) arrayList.get(i)).a;
        } else {
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            groupCallParticipant2 = ((xg2) arrayList3.get(i2)).a;
        } else {
            groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList4.get(size3);
        }
        if (vh7.F1(groupCallParticipant.peer) == vh7.F1(groupCallParticipant2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        vl5 vl5Var = this.c;
        return vl5Var.f.size() + vl5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
