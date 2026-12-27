package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class t81 {
    public final int a;
    public boolean b = false;
    public final int[] c = {-1, -1, -1, -1};

    public t81(int i) {
        this.a = i;
    }

    public static long a(int i) {
        if (i == 0) {
            return 604800L;
        }
        if (i == 1) {
            return 2592000L;
        }
        if (i == 3) {
            return 86400L;
        }
        if (i == 6) {
            return 172800L;
        }
        if (i == 5) {
            boolean z = a41.a;
            return Long.MAX_VALUE;
        }
        return Long.MAX_VALUE;
    }

    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 6;
        }
        return pxa.E;
    }

    public static String f(int i) {
        if (i == 5) {
            return qo6.G(1, "Minutes", new Object[0]);
        }
        if (i == 3) {
            return qo6.G(1, "Days", new Object[0]);
        }
        if (i == 6) {
            return qo6.G(2, "Days", new Object[0]);
        }
        if (i == 0) {
            return qo6.G(1, "Weeks", new Object[0]);
        }
        if (i == 1) {
            return qo6.G(1, "Months", new Object[0]);
        }
        return qo6.M0(2131753805, null);
    }

    public final int c(int i) {
        boolean z = this.b;
        int[] iArr = this.c;
        if (!z) {
            this.b = true;
            for (int i2 = 0; i2 < 4; i2++) {
                iArr[i2] = pxa.q().getInt(ayb.i(i2, "keep_media_type_"), b(i2));
            }
        }
        int i3 = iArr[i];
        if (i3 == -1) {
            return pxa.E;
        }
        return i3;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        SharedPreferences j = mfe.h(this.a).j();
        String string = j.getString("keep_media_exceptions_" + i, "");
        if (TextUtils.isEmpty(string)) {
            return arrayList;
        }
        ByteBuffer wrap = ByteBuffer.wrap(Utilities.v(string));
        int i2 = wrap.getInt();
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = wrap.getLong();
            r81 r81Var = new r81(j2, wrap.getInt());
            if (!hashSet.contains(Long.valueOf(j2))) {
                hashSet.add(Long.valueOf(j2));
                arrayList.add(r81Var);
            }
        }
        wrap.clear();
        return arrayList;
    }

    public final LongSparseArray e() {
        LongSparseArray longSparseArray = new LongSparseArray();
        for (int i = 0; i < 3; i++) {
            ArrayList d = d(i);
            for (int i2 = 0; i2 < d.size(); i2++) {
                longSparseArray.put(((r81) d.get(i2)).a, (r81) d.get(i2));
            }
        }
        return longSparseArray;
    }

    public final void g(ArrayList arrayList) {
        int i;
        int i2 = this.a;
        uk4 uk4Var = hk4.I(i2).d;
        uk4Var.getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LongSparseArray longSparseArray = new LongSparseArray();
        uk4Var.i(new xq1(uk4Var, arrayList, longSparseArray, countDownLatch, (byte) 16));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            mk4.g(e, true);
        }
        LongSparseArray e2 = e();
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            long keyAt = longSparseArray.keyAt(i3);
            ArrayList arrayList2 = (ArrayList) longSparseArray.valueAt(i3);
            if (keyAt >= 0) {
                i = 0;
            } else {
                long j = -keyAt;
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(j));
                if (O0 == null) {
                    O0 = at7.b0(i2).R(j);
                }
                if (O0 == null) {
                    i = -1;
                } else if (yg2.T(O0)) {
                    i = 2;
                } else {
                    i = 1;
                }
            }
            r81 r81Var = (r81) e2.get(keyAt);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                s81 s81Var = (s81) arrayList2.get(i4);
                if (i >= 0) {
                    s81Var.c = i;
                }
                if (r81Var != null) {
                    s81Var.b = r81Var.b;
                }
            }
        }
    }

    public final void h(int i, ArrayList arrayList) {
        String i2 = ayb.i(i, "keep_media_exceptions_");
        boolean isEmpty = arrayList.isEmpty();
        int i3 = this.a;
        if (isEmpty) {
            mfe.h(i3).j().edit().remove(i2).apply();
            return;
        }
        int size = arrayList.size();
        ByteBuffer allocate = ByteBuffer.allocate((size * 12) + 4);
        allocate.putInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            allocate.putLong(((r81) arrayList.get(i4)).a);
            allocate.putInt(((r81) arrayList.get(i4)).b);
        }
        mfe.h(i3).j().edit().putString(i2, Utilities.f(allocate.array())).apply();
        allocate.clear();
    }
}
