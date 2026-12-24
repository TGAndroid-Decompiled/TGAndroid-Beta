package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;
public final class rwc {
    public static final rwc[] f = new rwc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final qwc e = new qwc(this);

    public rwc(int i) {
        this.a = i;
    }

    public final void a(uo9 uo9Var) {
        long j;
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < uo9Var.getChildCount(); i++) {
            View childAt = uo9Var.getChildAt(i);
            if (childAt instanceof cm3) {
                j = ((cm3) childAt).getDialogId();
            } else if (childAt instanceof ewc) {
                j = ((ewc) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            LongSparseLongArray longSparseLongArray = this.b;
            int i3 = this.a;
            if (i2 > 0) {
                TLRPC.User a2 = pq7.v1(i3).a2(Long.valueOf(j));
                if (a2 != null && !a2.bot && !a2.self && !a2.contact && (userStatus = a2.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(-j));
                if (hh2.T(N0) && !hh2.p0(N0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.addAll(arrayList);
            qwc qwcVar = this.e;
            cn.r(qwcVar);
            cn.h3(qwcVar, 300L);
        }
    }
}
