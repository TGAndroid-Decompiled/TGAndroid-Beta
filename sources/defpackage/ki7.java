package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
public final class ki7 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ki7(wi7 wi7Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i2, CountDownLatch countDownLatch) {
        this.e = wi7Var;
        this.b = i;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = arrayList3;
        this.c = z;
        this.d = i2;
        this.r = countDownLatch;
    }

    @Override
    public final void run() {
        float[] fArr;
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        int i = this.d;
        boolean z = this.c;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                wi7 wi7Var = (wi7) obj5;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        SQLiteDatabase sQLiteDatabase = wi7Var.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT did FROM shortcut_widget WHERE id = " + i2 + " ORDER BY ord ASC", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                if (longValue != -1) {
                                    arrayList.add(Long.valueOf(longValue));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (nth.D(longValue)) {
                                            arrayList4.add(Long.valueOf(longValue));
                                        } else {
                                            arrayList5.add(Long.valueOf(-longValue));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor = queryFinalized;
                                wi7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                countDownLatch.countDown();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                countDownLatch.countDown();
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        if (!z && arrayList.isEmpty()) {
                            if (i == 0) {
                                SQLiteCursor queryFinalized2 = wi7Var.b.queryFinalized("SELECT did FROM dialogs WHERE folder_id = 0 ORDER BY pinned DESC, date DESC LIMIT 0,10", new Object[0]);
                                while (queryFinalized2.next()) {
                                    long longValue2 = queryFinalized2.longValue(0);
                                    if (!nth.C(longValue2)) {
                                        arrayList.add(Long.valueOf(longValue2));
                                        if (arrayList2 != null && arrayList3 != null) {
                                            if (nth.D(longValue2)) {
                                                arrayList4.add(Long.valueOf(longValue2));
                                            } else {
                                                arrayList5.add(Long.valueOf(-longValue2));
                                            }
                                        }
                                    }
                                }
                                queryFinalized2.dispose();
                            } else {
                                SQLiteCursor queryFinalized3 = wi7Var.getMessagesStorage().b.queryFinalized("SELECT did FROM chat_hints WHERE type = 0 ORDER BY rating DESC LIMIT 4", new Object[0]);
                                while (queryFinalized3.next()) {
                                    long longValue3 = queryFinalized3.longValue(0);
                                    arrayList.add(Long.valueOf(longValue3));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (nth.D(longValue3)) {
                                            arrayList4.add(Long.valueOf(longValue3));
                                        } else {
                                            arrayList5.add(Long.valueOf(-longValue3));
                                        }
                                    }
                                }
                                queryFinalized3.dispose();
                            }
                        }
                        if (arrayList2 != null && arrayList3 != null) {
                            if (!arrayList5.isEmpty()) {
                                wi7Var.T(TextUtils.join(",", arrayList5), arrayList3);
                            }
                            if (!arrayList4.isEmpty()) {
                                wi7Var.o0(arrayList4, arrayList2, false);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                    countDownLatch.countDown();
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            default:
                qab qabVar = (qab) obj5;
                oh2 oh2Var = (oh2) obj4;
                boolean[] zArr = (boolean[]) obj3;
                iab iabVar = (iab) obj2;
                String[] strArr = (String[]) obj;
                if (!qabVar.i) {
                    int i3 = qabVar.m;
                    int i4 = this.b;
                    if (i3 == i4 && qabVar.n) {
                        qabVar.m = -1;
                    }
                    if (z) {
                        qabVar.g(qab.c(qabVar.y.mo25get()), i);
                        return;
                    } else if (oh2Var != null && !zArr[0] && i == 0) {
                        new Thread(new a69(qabVar, iabVar.c, new yq(i4, iabVar, oh2Var), new mga(qabVar, i4, iabVar, oh2Var, (byte) 10), (byte) 14), "StoryCaptions").start();
                        return;
                    } else if (oh2Var == null && strArr[0] == null) {
                        if (i < 2 && iabVar != null && (fArr = iabVar.a) != null) {
                            long j = iabVar.c;
                            if (fArr.length / 16 >= (j - iabVar.b) - 2000) {
                                if (i == 0) {
                                    new Thread(new a69(qabVar, j, (Object) null, new y9b(qabVar, i4, i, (byte) 0), (byte) 14), "StoryCaptions").start();
                                    return;
                                } else {
                                    qabVar.g(i4 + 1, i + 1);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    } else {
                        qabVar.m(i4, iabVar, oh2Var, strArr[0]);
                        return;
                    }
                }
                return;
        }
    }

    public ki7(qab qabVar, int i, boolean z, int i2, oh2 oh2Var, boolean[] zArr, iab iabVar, String[] strArr) {
        this.e = qabVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.f = oh2Var;
        this.h = zArr;
        this.n = iabVar;
        this.r = strArr;
    }
}
