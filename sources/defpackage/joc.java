package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;
public final class joc {
    public static final joc[] f = new joc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ioc e = new ioc(this);

    public joc(int i) {
        this.a = i;
    }

    public final void a(bi9 bi9Var) {
        long j;
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < bi9Var.getChildCount(); i++) {
            View childAt = bi9Var.getChildAt(i);
            if (childAt instanceof ii3) {
                j = ((ii3) childAt).getDialogId();
            } else if (childAt instanceof wnc) {
                j = ((wnc) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            LongSparseLongArray longSparseLongArray = this.b;
            int i3 = this.a;
            if (i2 > 0) {
                TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(j));
                if (Z1 != null && !Z1.bot && !Z1.self && !Z1.contact && (userStatus = Z1.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-j));
                if (bf2.T(M0) && !bf2.p0(M0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.addAll(arrayList);
            ioc iocVar = this.e;
            bm.r(iocVar);
            bm.h3(iocVar, 300L);
        }
    }
}
