package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mq0 extends bg0 {
    public static volatile mq0[] b = new mq0[4];
    public final LongSparseLongArray a;

    public mq0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static mq0 b(int i) {
        mq0 mq0Var;
        mq0 mq0Var2 = b[i];
        if (mq0Var2 == null) {
            synchronized (hq0.class) {
                mq0Var = b[i];
                if (mq0Var == null) {
                    mq0[] mq0VarArr = b;
                    mq0 mq0Var3 = new mq0(i);
                    mq0VarArr[i] = mq0Var3;
                    mq0Var = mq0Var3;
                }
            }
            return mq0Var;
        }
        return mq0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(nr7.T5, new lq0(j, joinChatBotResult));
        HashSet hashSet = ix0.b1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ix0 ix0Var = (ix0) it.next();
                x4d x4dVar = ix0Var.x0;
                if (x4dVar != null && x4dVar.g == 5) {
                    long j3 = x4dVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = x4dVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            ix0Var.m(false);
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
            if (!r4f.b(this.currentAccount, j2) && !getMessagesController().T3.contains(Long.valueOf(j2))) {
                ij.n(Q, X1, new kq0(this, j, j2, j3), new jc((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e Q2 = LaunchActivity.Q();
        x4d b2 = x4d.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        ix0 ix0Var = new ix0(LaunchActivity.H1, null);
        ix0Var.B(false);
        ix0Var.C0 = true;
        ix0Var.m0 = LaunchActivity.H1;
        ix0Var.x(Q2, b2);
        ix0Var.show();
    }
}
