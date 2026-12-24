package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ir0 extends zg0 {
    public static volatile ir0[] b = new ir0[4];
    public final LongSparseLongArray a;

    public ir0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static ir0 b(int i) {
        ir0 ir0Var;
        ir0 ir0Var2 = b[i];
        if (ir0Var2 == null) {
            synchronized (dr0.class) {
                ir0Var = b[i];
                if (ir0Var == null) {
                    ir0[] ir0VarArr = b;
                    ir0 ir0Var3 = new ir0(i);
                    ir0VarArr[i] = ir0Var3;
                    ir0Var = ir0Var3;
                }
            }
            return ir0Var;
        }
        return ir0Var2;
    }

    public final void a(long j, long j2, TLRPC.JoinChatBotResult joinChatBotResult) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(xw7.Y5, new hr0(j, joinChatBotResult));
        HashSet hashSet = by0.b1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                by0 by0Var = (by0) it.next();
                sdd sddVar = by0Var.x0;
                if (sddVar != null && sddVar.g == 5) {
                    long j3 = sddVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = sddVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            by0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e R;
        if (LaunchActivity.L1 == null || (R = LaunchActivity.R()) == null) {
            return;
        }
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j2));
        if (!z) {
            if (!odf.b(this.currentAccount, j2) && !getMessagesController().V3.contains(Long.valueOf(j2))) {
                dk.n(R, Z1, new gr0(this, j, j2, j3), new vc((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e R2 = LaunchActivity.R();
        sdd b2 = sdd.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b2.d = j3;
        by0 by0Var = new by0(LaunchActivity.L1, null);
        by0Var.B(false);
        by0Var.C0 = true;
        by0Var.m0 = LaunchActivity.L1;
        by0Var.x(R2, b2);
        by0Var.show();
    }
}
