package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gna extends kc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final toa r;

    public gna(toa toaVar, Context context) {
        this.r = toaVar;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.y1;
        if (!this.e) {
            TLRPC.TL_messages_getCommonChats tL_messages_getCommonChats = new TLRPC.TL_messages_getCommonChats();
            TLRPC.InputUser o1 = eVar.getMessagesController().o1(F());
            tL_messages_getCommonChats.user_id = o1;
            if (o1 instanceof TLRPC.TL_inputUserEmpty) {
                return;
            }
            tL_messages_getCommonChats.limit = 100;
            tL_messages_getCommonChats.max_id = j;
            this.e = true;
            f();
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new hv9(this, (byte) 2));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        toa toaVar = this.r;
        long j = toaVar.m1;
        if (uh3.B(j)) {
            return toaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !lhc.z(X1)) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 1;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty()) {
            if (G()) {
                size++;
            }
            if (!this.h) {
                return size + 1;
            }
            return size;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 15;
        }
        if (G()) {
            if (i == 0) {
                return 25;
            }
            i--;
        }
        if (i < arrayList.size()) {
            return 14;
        }
        return 16;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof k09) {
                k09 k09Var = (k09) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                k09Var.y((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                k09Var.N = z;
            }
        } else if (i2 == 25 && (view instanceof hn6)) {
            ((hn6) view).b(2131232184, 5, of6.a0(null, null, 2131751702, lhc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        k09 k09Var;
        toa toaVar = this.r;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    kn4 kn4Var = new kn4(context, rtbVar);
                    kn4Var.setIsSingleCell(true);
                    kn4Var.x = false;
                    kn4Var.setViewType(1);
                    k09Var = kn4Var;
                } else {
                    hn6 hn6Var = new hn6(context);
                    hn6Var.a(wtb.v6, wtb.u6);
                    hn6Var.setTextLeft(ol.C);
                    k09Var = hn6Var;
                }
            } else {
                ji G = toa.G(6, toaVar.m1, rtbVar, context);
                G.setLayoutParams(new ad9(-1, -1));
                return new od9(G);
            }
        } else {
            k09Var = new k09(context, rtbVar);
        }
        return my6.h(k09Var, k09Var, -1, -2);
    }
}
