package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rpa extends xe9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final era r;

    public rpa(era eraVar, Context context) {
        this.r = eraVar;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new lu9(this, (byte) 3));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        era eraVar = this.r;
        long j = eraVar.m1;
        if (fi3.B(j)) {
            return eraVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !rjc.z(X1)) {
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
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof b39) {
                b39 b39Var = (b39) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                b39Var.x((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                b39Var.M = z;
            }
        } else if (i2 == 25 && (view instanceof fp6)) {
            ((fp6) view).b(2131232186, 5, jh6.a0(null, null, 2131751704, rjc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        b39 b39Var;
        era eraVar = this.r;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    ao4 ao4Var = new ao4(context, ewbVar);
                    ao4Var.setIsSingleCell(true);
                    ao4Var.x = false;
                    ao4Var.setViewType(1);
                    b39Var = ao4Var;
                } else {
                    fp6 fp6Var = new fp6(context, ewbVar);
                    fp6Var.a(jwb.v6, jwb.u6);
                    fp6Var.setTextLeft(am.C);
                    b39Var = fp6Var;
                }
            } else {
                vi H = era.H(6, eraVar.m1, ewbVar, context);
                H.setLayoutParams(new lf9(-1, -1));
                return new zf9(H);
            }
        } else {
            b39 b39Var2 = new b39(context, ewbVar);
            b39Var2.F0 = true;
            b39Var = b39Var2;
        }
        return xz6.h(b39Var, b39Var, -1, -2);
    }
}
