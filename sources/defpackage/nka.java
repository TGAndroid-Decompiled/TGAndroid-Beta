package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nka extends t99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final zla r;

    public nka(zla zlaVar, Context context) {
        this.r = zlaVar;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 14 && i != 25) {
            return false;
        }
        return true;
    }

    public final void E(long j) {
        e eVar = this.r.y1;
        if (!this.e) {
            TLRPC.TL_messages_getCommonChats tL_messages_getCommonChats = new TLRPC.TL_messages_getCommonChats();
            TLRPC.InputUser p1 = eVar.getMessagesController().p1(F());
            tL_messages_getCommonChats.user_id = p1;
            if (p1 instanceof TLRPC.TL_inputUserEmpty) {
                return;
            }
            tL_messages_getCommonChats.limit = 100;
            tL_messages_getCommonChats.max_id = j;
            this.e = true;
            f();
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new qs9(this, (byte) 2));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        zla zlaVar = this.r;
        long j = zlaVar.m1;
        if (fh3.B(j)) {
            return zlaVar.y1.getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User Y1;
        if (!this.d.isEmpty() && (Y1 = this.r.y1.getMessagesController().Y1(Long.valueOf(F()))) != null && !Y1.bot && !Y1.self && !nec.z(Y1)) {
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
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof rx8) {
                rx8 rx8Var = (rx8) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                rx8Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                rx8Var.N = z;
            }
        } else if (i2 == 25 && (view instanceof il6)) {
            ((il6) view).b(2131232182, 5, nd6.a0(null, null, 2131751678, nec.k(this.r.y1.getMessagesController().Y1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        rx8 rx8Var;
        zla zlaVar = this.r;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    xl4 xl4Var = new xl4(context, wqbVar);
                    xl4Var.setIsSingleCell(true);
                    xl4Var.x = false;
                    xl4Var.setViewType(1);
                    rx8Var = xl4Var;
                } else {
                    il6 il6Var = new il6(context);
                    il6Var.a(brb.v6, brb.u6);
                    il6Var.setTextLeft(hm.C);
                    rx8Var = il6Var;
                }
            } else {
                cj G = zla.G(6, zlaVar.m1, wqbVar, context);
                G.setLayoutParams(new ja9(-1, -1));
                return new xa9(G);
            }
        } else {
            rx8Var = new rx8(context, wqbVar);
        }
        return ow6.h(rx8Var, rx8Var, -1, -2);
    }
}
