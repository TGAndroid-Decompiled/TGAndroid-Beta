package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;
public final class ngc {
    public static final ngc[] f = new ngc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final mgc e = new mgc(this);

    public ngc(int i) {
        this.a = i;
    }

    public final void a(ub9 ub9Var) {
        long j;
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < ub9Var.getChildCount(); i++) {
            View childAt = ub9Var.getChildAt(i);
            if (childAt instanceof tg3) {
                j = ((tg3) childAt).getDialogId();
            } else if (childAt instanceof agc) {
                j = ((agc) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            LongSparseLongArray longSparseLongArray = this.b;
            int i3 = this.a;
            if (i2 > 0) {
                TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(j));
                if (X1 != null && !X1.bot && !X1.self && !X1.contact && (userStatus = X1.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j));
                if (ae2.T(M0) && !ae2.p0(M0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.addAll(arrayList);
            mgc mgcVar = this.e;
            gl.r(mgcVar);
            gl.e3(mgcVar, 300L);
        }
    }
}
