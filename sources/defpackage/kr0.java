package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class kr0 extends zg0 {
    public static volatile kr0[] b = new kr0[4];
    public final LongSparseLongArray a;

    public kr0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static kr0 b(int i) {
        kr0 kr0Var;
        kr0 kr0Var2 = b[i];
        if (kr0Var2 == null) {
            synchronized (fr0.class) {
                kr0Var = b[i];
                if (kr0Var == null) {
                    kr0[] kr0VarArr = b;
                    kr0 kr0Var3 = new kr0(i);
                    kr0VarArr[i] = kr0Var3;
                    kr0Var = kr0Var3;
                }
            }
            return kr0Var;
        }
        return kr0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(sv7.V5, new jr0(j, joinChatBotResult));
        HashSet hashSet = fy0.b1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                fy0 fy0Var = (fy0) it.next();
                kad kadVar = fy0Var.x0;
                if (kadVar != null && kadVar.g == 5) {
                    long j3 = kadVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = kadVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            fy0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e Q;
        if (LaunchActivity.I1 == null || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (!z) {
            if (!gaf.b(this.currentAccount, j2) && !getMessagesController().V3.contains(Long.valueOf(j2))) {
                dk.n(Q, X1, new ir0(this, j, j2, j3), new vc((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e Q2 = LaunchActivity.Q();
        kad b2 = kad.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        fy0 fy0Var = new fy0(LaunchActivity.I1, null);
        fy0Var.B(false);
        fy0Var.C0 = true;
        fy0Var.m0 = LaunchActivity.I1;
        fy0Var.x(Q2, b2);
        fy0Var.show();
    }
}
