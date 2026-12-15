package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gra extends fg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final tsa r;

    public gra(tsa tsaVar, Context context) {
        this.r = tsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new xv9(this, (byte) 3));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        tsa tsaVar = this.r;
        long j = tsaVar.m1;
        if (si3.B(j)) {
            return tsaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !wlc.z(X1)) {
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
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof k49) {
                k49 k49Var = (k49) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                k49Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                k49Var.M = z;
            }
        } else if (i2 == 25 && (view instanceof eq6)) {
            ((eq6) view).b(2131232186, 5, ki6.a0(null, null, 2131751704, wlc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        k49 k49Var;
        tsa tsaVar = this.r;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    ro4 ro4Var = new ro4(context, cybVar);
                    ro4Var.setIsSingleCell(true);
                    ro4Var.x = false;
                    ro4Var.setViewType(1);
                    k49Var = ro4Var;
                } else {
                    eq6 eq6Var = new eq6(context, cybVar);
                    eq6Var.a(gyb.p6, gyb.o6);
                    eq6Var.setTextLeft(bm.C);
                    k49Var = eq6Var;
                }
            } else {
                wi H = tsa.H(6, tsaVar.m1, cybVar, context);
                H.setLayoutParams(new tg9(-1, -1));
                return new hh9(H);
            }
        } else {
            k49 k49Var2 = new k49(context, cybVar);
            k49Var2.F0 = true;
            k49Var = k49Var2;
        }
        return g37.h(k49Var, k49Var, -1, -2);
    }
}
