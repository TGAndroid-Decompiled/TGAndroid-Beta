package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;
public final class juc {
    public static final juc[] f = new juc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final iuc e = new iuc(this);

    public juc(int i) {
        this.a = i;
    }

    public final void a(bn9 bn9Var) {
        long j;
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < bn9Var.getChildCount(); i++) {
            View childAt = bn9Var.getChildAt(i);
            if (childAt instanceof yk3) {
                j = ((yk3) childAt).getDialogId();
            } else if (childAt instanceof wtc) {
                j = ((wtc) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            LongSparseLongArray longSparseLongArray = this.b;
            int i3 = this.a;
            if (i2 > 0) {
                TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(j));
                if (X1 != null && !X1.bot && !X1.self && !X1.contact && (userStatus = X1.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j));
                if (dg2.T(M0) && !dg2.p0(M0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.addAll(arrayList);
            iuc iucVar = this.e;
            cm.r(iucVar);
            cm.g3(iucVar, 300L);
        }
    }
}
