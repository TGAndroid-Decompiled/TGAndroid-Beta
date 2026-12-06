package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class er0 extends ug0 {
    public static volatile er0[] b = new er0[4];
    public final LongSparseLongArray a;

    public er0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static er0 b(int i) {
        er0 er0Var;
        er0 er0Var2 = b[i];
        if (er0Var2 == null) {
            synchronized (zq0.class) {
                er0Var = b[i];
                if (er0Var == null) {
                    er0[] er0VarArr = b;
                    er0 er0Var3 = new er0(i);
                    er0VarArr[i] = er0Var3;
                    er0Var = er0Var3;
                }
            }
            return er0Var;
        }
        return er0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(yt7.V5, new dr0(j, joinChatBotResult));
        HashSet hashSet = ay0.b1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ay0 ay0Var = (ay0) it.next();
                t7d t7dVar = ay0Var.x0;
                if (t7dVar != null && t7dVar.g == 5) {
                    long j3 = t7dVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = t7dVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            ay0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e Q;
        if (LaunchActivity.H1 == null || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (!z) {
            if (!n7f.b(this.currentAccount, j2) && !getMessagesController().V3.contains(Long.valueOf(j2))) {
                xj.n(Q, X1, new cr0(this, j, j2, j3), new uc((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e Q2 = LaunchActivity.Q();
        t7d b2 = t7d.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        ay0 ay0Var = new ay0(LaunchActivity.H1, null);
        ay0Var.B(false);
        ay0Var.C0 = true;
        ay0Var.m0 = LaunchActivity.H1;
        ay0Var.x(Q2, b2);
        ay0Var.show();
    }
}
