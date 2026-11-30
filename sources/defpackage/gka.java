package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gka extends k99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final sla r;

    public gka(sla slaVar, Context context) {
        this.r = slaVar;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new is9(this, (byte) 2));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        sla slaVar = this.r;
        long j = slaVar.m1;
        if (fg3.B(j)) {
            return slaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !cec.z(X1)) {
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
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof hx8) {
                hx8 hx8Var = (hx8) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                hx8Var.C((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                hx8Var.N = z;
            }
        } else if (i2 == 25 && (view instanceof nk6)) {
            ((nk6) view).b(2131232184, 5, sc6.a0(null, null, 2131751702, cec.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        hx8 hx8Var;
        sla slaVar = this.r;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    pl4 pl4Var = new pl4(context, kqbVar);
                    pl4Var.setIsSingleCell(true);
                    pl4Var.x = false;
                    pl4Var.setViewType(1);
                    hx8Var = pl4Var;
                } else {
                    nk6 nk6Var = new nk6(context);
                    nk6Var.a(pqb.v6, pqb.u6);
                    nk6Var.setTextLeft(gl.C);
                    hx8Var = nk6Var;
                }
            } else {
                bi G = sla.G(6, slaVar.m1, kqbVar, context);
                G.setLayoutParams(new z99(-1, -1));
                return new na9(G);
            }
        } else {
            hx8Var = new hx8(context, kqbVar);
        }
        return uv6.h(hx8Var, hx8Var, -1, -2);
    }
}
