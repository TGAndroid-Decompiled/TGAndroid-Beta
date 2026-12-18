package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class as0 extends kh0 {
    public static volatile as0[] b = new as0[4];
    public final LongSparseLongArray a;

    public as0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static as0 b(int i) {
        as0 as0Var;
        as0 as0Var2 = b[i];
        if (as0Var2 == null) {
            synchronized (vr0.class) {
                as0Var = b[i];
                if (as0Var == null) {
                    as0[] as0VarArr = b;
                    as0 as0Var3 = new as0(i);
                    as0VarArr[i] = as0Var3;
                    as0Var = as0Var3;
                }
            }
            return as0Var;
        }
        return as0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(v18.V5, new zr0(j, joinChatBotResult));
        HashSet hashSet = ty0.e1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ty0 ty0Var = (ty0) it.next();
                tkd tkdVar = ty0Var.A0;
                if (tkdVar != null && tkdVar.g == 5) {
                    long j3 = tkdVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = tkdVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            ty0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e Q;
        if (LaunchActivity.L1 == null || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (!z) {
            if (!alf.b(this.currentAccount, j2) && !getMessagesController().Y3.contains(Long.valueOf(j2))) {
                ek.n(Q, X1, new yr0(this, j, j2, j3), new vc((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e Q2 = LaunchActivity.Q();
        tkd b2 = tkd.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        ty0 ty0Var = new ty0(LaunchActivity.L1, null);
        ty0Var.B(false);
        ty0Var.F0 = true;
        ty0Var.p0 = LaunchActivity.L1;
        ty0Var.x(Q2, b2);
        ty0Var.show();
    }
}
