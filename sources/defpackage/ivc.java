package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;
public final class ivc {
    public static final ivc[] f = new ivc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final hvc e = new hvc(this);

    public ivc(int i) {
        this.a = i;
    }

    public final void a(un9 un9Var) {
        long j;
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < un9Var.getChildCount(); i++) {
            View childAt = un9Var.getChildAt(i);
            if (childAt instanceof am3) {
                j = ((am3) childAt).getDialogId();
            } else if (childAt instanceof vuc) {
                j = ((vuc) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            LongSparseLongArray longSparseLongArray = this.b;
            int i3 = this.a;
            if (i2 > 0) {
                TLRPC.User b2 = cq7.w1(i3).b2(Long.valueOf(j));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (userStatus = b2.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j));
                if (fh2.T(O0) && !fh2.p0(O0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.addAll(arrayList);
            hvc hvcVar = this.e;
            cn.r(hvcVar);
            cn.h3(hvcVar, 300L);
        }
    }
}
