package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cpa extends be9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final oqa r;

    public cpa(oqa oqaVar, Context context) {
        this.r = oqaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new yt9(this, (byte) 3));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        oqa oqaVar = this.r;
        long j = oqaVar.m1;
        if (ai3.B(j)) {
            return oqaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !ijc.z(X1)) {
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
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof c29) {
                c29 c29Var = (c29) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                c29Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                c29Var.M = z;
            }
        } else if (i2 == 25 && (view instanceof zn6)) {
            ((zn6) view).b(2131232184, 5, fg6.a0(null, null, 2131751703, ijc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        c29 c29Var;
        oqa oqaVar = this.r;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    wn4 wn4Var = new wn4(context, nvbVar);
                    wn4Var.setIsSingleCell(true);
                    wn4Var.x = false;
                    wn4Var.setViewType(1);
                    c29Var = wn4Var;
                } else {
                    zn6 zn6Var = new zn6(context, nvbVar);
                    zn6Var.a(svb.v6, svb.u6);
                    zn6Var.setTextLeft(ul.C);
                    c29Var = zn6Var;
                }
            } else {
                qi H = oqa.H(6, oqaVar.m1, nvbVar, context);
                H.setLayoutParams(new qe9(-1, -1));
                return new ef9(H);
            }
        } else {
            c29 c29Var2 = new c29(context, nvbVar);
            c29Var2.F0 = true;
            c29Var = c29Var2;
        }
        return ez6.h(c29Var, c29Var, -1, -2);
    }
}
