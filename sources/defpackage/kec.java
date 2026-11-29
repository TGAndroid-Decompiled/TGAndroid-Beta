package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;
public final class kec {
    public static final kec[] f = new kec[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final jec e = new jec(this);

    public kec(int i) {
        this.a = i;
    }

    public final void a(u99 u99Var) {
        long j;
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < u99Var.getChildCount(); i++) {
            View childAt = u99Var.getChildAt(i);
            if (childAt instanceof xg3) {
                j = ((xg3) childAt).getDialogId();
            } else if (childAt instanceof xdc) {
                j = ((xdc) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            LongSparseLongArray longSparseLongArray = this.b;
            int i3 = this.a;
            if (i2 > 0) {
                TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(j));
                if (Y1 != null && !Y1.bot && !Y1.self && !Y1.contact && (userStatus = Y1.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j));
                if (de2.T(N0) && !de2.p0(N0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.addAll(arrayList);
            jec jecVar = this.e;
            hm.r(jecVar);
            hm.d3(jecVar, 300L);
        }
    }
}
