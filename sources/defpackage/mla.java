package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mla extends qa9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final yma r;

    public mla(yma ymaVar, Context context) {
        this.r = ymaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
            this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new pt9(this, (byte) 2));
            eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
        }
    }

    public final long F() {
        yma ymaVar = this.r;
        long j = ymaVar.m1;
        if (ig3.B(j)) {
            return ymaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id;
        }
        return j;
    }

    public final boolean G() {
        TLRPC.User X1;
        if (!this.d.isEmpty() && (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) != null && !X1.bot && !X1.self && !jfc.z(X1)) {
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
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = false;
        if (i2 == 14) {
            if (view instanceof qy8) {
                qy8 qy8Var = (qy8) view;
                if (G()) {
                    i--;
                }
                ArrayList arrayList = this.d;
                qy8Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
                if (i != arrayList.size() - 1 || !this.h) {
                    z = true;
                }
                qy8Var.N = z;
            }
        } else if (i2 == 25 && (view instanceof rl6)) {
            ((rl6) view).b(2131232184, 5, xd6.a0(null, null, 2131751702, jfc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        qy8 qy8Var;
        yma ymaVar = this.r;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        if (i != 14) {
            if (i != 15) {
                if (i != 25) {
                    ul4 ul4Var = new ul4(context, trbVar);
                    ul4Var.setIsSingleCell(true);
                    ul4Var.x = false;
                    ul4Var.setViewType(1);
                    qy8Var = ul4Var;
                } else {
                    rl6 rl6Var = new rl6(context);
                    rl6Var.a(xrb.v6, xrb.u6);
                    rl6Var.setTextLeft(hl.C);
                    qy8Var = rl6Var;
                }
            } else {
                ci G = yma.G(6, ymaVar.m1, trbVar, context);
                G.setLayoutParams(new gb9(-1, -1));
                return new ub9(G);
            }
        } else {
            qy8Var = new qy8(context, trbVar);
        }
        return uv6.h(qy8Var, qy8Var, -1, -2);
    }
}
