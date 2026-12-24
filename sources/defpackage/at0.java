package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class at0 extends li0 {
    public static volatile at0[] b = new at0[4];
    public final LongSparseLongArray a;

    public at0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static at0 b(int i) {
        at0 at0Var;
        at0 at0Var2 = b[i];
        if (at0Var2 == null) {
            synchronized (vs0.class) {
                at0Var = b[i];
                if (at0Var == null) {
                    at0[] at0VarArr = b;
                    at0 at0Var3 = new at0(i);
                    at0VarArr[i] = at0Var3;
                    at0Var = at0Var3;
                }
            }
            return at0Var;
        }
        return at0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(j38.Z5, new zs0(j, joinChatBotResult));
        HashSet hashSet = sz0.e1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                sz0 sz0Var = (sz0) it.next();
                ind indVar = sz0Var.A0;
                if (indVar != null && indVar.g == 5) {
                    long j3 = indVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = indVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            sz0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e R;
        if (LaunchActivity.O1 == null || (R = LaunchActivity.R()) == null) {
            return;
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j2));
        if (!z) {
            if (!nnf.b(this.currentAccount, j2) && !getMessagesController().Y3.contains(Long.valueOf(j2))) {
                el.n(R, a2, new ys0(this, j, j2, j3), new wd((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e R2 = LaunchActivity.R();
        ind b2 = ind.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        sz0 sz0Var = new sz0(LaunchActivity.O1, null);
        sz0Var.B(false);
        sz0Var.F0 = true;
        sz0Var.p0 = LaunchActivity.O1;
        sz0Var.x(R2, b2);
        sz0Var.show();
    }
}
