package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pr0 extends jh0 {
    public static volatile pr0[] b = new pr0[4];
    public final LongSparseLongArray a;

    public pr0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static pr0 b(int i) {
        pr0 pr0Var;
        pr0 pr0Var2 = b[i];
        if (pr0Var2 == null) {
            synchronized (kr0.class) {
                pr0Var = b[i];
                if (pr0Var == null) {
                    pr0[] pr0VarArr = b;
                    pr0 pr0Var3 = new pr0(i);
                    pr0VarArr[i] = pr0Var3;
                    pr0Var = pr0Var3;
                }
            }
            return pr0Var;
        }
        return pr0Var2;
    }

    public final void a(long j, long j2, b9c b9cVar) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(ws7.Z5, new or0(j, b9cVar));
        HashSet hashSet = cy0.e1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                cy0 cy0Var = (cy0) it.next();
                m8g m8gVar = cy0Var.A0;
                if (m8gVar != null && m8gVar.g == 5) {
                    long j3 = m8gVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = m8gVar.q;
                        if ((tLObject instanceof odd) && ((odd) tLObject).query_id == j2) {
                            cy0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e R;
        if (LaunchActivity.N1 == null || (R = LaunchActivity.R()) == null) {
            return;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(j2));
        if (!z) {
            if (!i9i.b(this.currentAccount, j2) && !getMessagesController().Y3.contains(Long.valueOf(j2))) {
                sk.m(R, b2, new nr0(this, j, j2, j3), new ud((byte) 10));
                return;
            } else {
                c(j, j2, j3, true);
                return;
            }
        }
        this.a.put(j3, j2);
        e R2 = LaunchActivity.R();
        m8g b3 = m8g.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b3.d = j3;
        cy0 cy0Var = new cy0(LaunchActivity.N1, null);
        cy0Var.B(false);
        cy0Var.F0 = true;
        cy0Var.p0 = LaunchActivity.N1;
        cy0Var.x(R2, b3);
        cy0Var.show();
    }
}
