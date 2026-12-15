package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dra extends cg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final qsa r;

    public dra(qsa qsaVar, Context context) {
        this.r = qsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new uv9(this, (byte) 3));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        qsa qsaVar = this.r;
        long j = qsaVar.m1;
        if (si3.B(j)) {
            return qsaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !rlc.z(X1)) {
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
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof g49) {
                g49 g49Var = (g49) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                g49Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                g49Var.M = z;
            }
        } else if (i2 == 25 && (view instanceof bq6)) {
            ((bq6) view).b(2131232186, 5, hi6.a0(null, null, 2131751704, rlc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        g49 g49Var;
        qsa qsaVar = this.r;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    qo4 qo4Var = new qo4(context, yxbVar);
                    qo4Var.setIsSingleCell(true);
                    qo4Var.x = false;
                    qo4Var.setViewType(1);
                    g49Var = qo4Var;
                } else {
                    bq6 bq6Var = new bq6(context, yxbVar);
                    bq6Var.a(cyb.p6, cyb.o6);
                    bq6Var.setTextLeft(bm.C);
                    g49Var = bq6Var;
                }
            } else {
                wi H = qsa.H(6, qsaVar.m1, yxbVar, context);
                H.setLayoutParams(new qg9(-1, -1));
                return new eh9(H);
            }
        } else {
            g49 g49Var2 = new g49(context, yxbVar);
            g49Var2.F0 = true;
            g49Var = g49Var2;
        }
        return d37.h(g49Var, g49Var, -1, -2);
    }
}
