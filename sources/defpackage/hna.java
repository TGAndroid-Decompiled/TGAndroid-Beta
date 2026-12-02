package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hna extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final uoa r;

    public hna(uoa uoaVar, Context context) {
        this.r = uoaVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new iv9(this, (byte) 2));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        uoa uoaVar = this.r;
        long j = uoaVar.m1;
        if (uh3.B(j)) {
            return uoaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !mhc.z(X1)) {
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
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof l09) {
                l09 l09Var = (l09) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                l09Var.y((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                l09Var.N = z;
            }
        } else if (i2 == 25 && (view instanceof in6)) {
            ((in6) view).b(2131232184, 5, pf6.a0(null, null, 2131751702, mhc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        l09 l09Var;
        uoa uoaVar = this.r;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    ln4 ln4Var = new ln4(context, stbVar);
                    ln4Var.setIsSingleCell(true);
                    ln4Var.x = false;
                    ln4Var.setViewType(1);
                    l09Var = ln4Var;
                } else {
                    in6 in6Var = new in6(context);
                    in6Var.a(xtb.v6, xtb.u6);
                    in6Var.setTextLeft(ol.C);
                    l09Var = in6Var;
                }
            } else {
                ji G = uoa.G(6, uoaVar.m1, stbVar, context);
                G.setLayoutParams(new bd9(-1, -1));
                return new pd9(G);
            }
        } else {
            l09Var = new l09(context, stbVar);
        }
        return ny6.h(l09Var, l09Var, -1, -2);
    }
}
