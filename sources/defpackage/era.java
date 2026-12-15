package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class era extends dg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final rsa r;

    public era(rsa rsaVar, Context context) {
        this.r = rsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new vv9(this, (byte) 3));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        rsa rsaVar = this.r;
        long j = rsaVar.m1;
        if (si3.B(j)) {
            return rsaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !tlc.z(X1)) {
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
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof h49) {
                h49 h49Var = (h49) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                h49Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                h49Var.M = z;
            }
        } else if (i2 == 25 && (view instanceof cq6)) {
            ((cq6) view).b(2131232186, 5, ii6.a0(null, null, 2131751704, tlc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        h49 h49Var;
        rsa rsaVar = this.r;
        ayb aybVar = rsaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    ro4 ro4Var = new ro4(context, aybVar);
                    ro4Var.setIsSingleCell(true);
                    ro4Var.x = false;
                    ro4Var.setViewType(1);
                    h49Var = ro4Var;
                } else {
                    cq6 cq6Var = new cq6(context, aybVar);
                    cq6Var.a(eyb.p6, eyb.o6);
                    cq6Var.setTextLeft(bm.C);
                    h49Var = cq6Var;
                }
            } else {
                wi H = rsa.H(6, rsaVar.m1, aybVar, context);
                H.setLayoutParams(new rg9(-1, -1));
                return new fh9(H);
            }
        } else {
            h49 h49Var2 = new h49(context, aybVar);
            h49Var2.F0 = true;
            h49Var = h49Var2;
        }
        return e37.h(h49Var, h49Var, -1, -2);
    }
}
