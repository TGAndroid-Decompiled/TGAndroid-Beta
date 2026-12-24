package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
public final class ts7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ts7(et7 et7Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i2, CountDownLatch countDownLatch) {
        this.e = et7Var;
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
                et7 et7Var = (et7) obj5;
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
                        SQLiteDatabase sQLiteDatabase = et7Var.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT did FROM shortcut_widget WHERE id = " + i2 + " ORDER BY ord ASC", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                if (longValue != -1) {
                                    arrayList.add(Long.valueOf(longValue));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (km3.D(longValue)) {
                                            arrayList4.add(Long.valueOf(longValue));
                                        } else {
                                            arrayList5.add(Long.valueOf(-longValue));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor = queryFinalized;
                                et7Var.p(e, true);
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
                                SQLiteCursor queryFinalized2 = et7Var.b.queryFinalized("SELECT did FROM dialogs WHERE folder_id = 0 ORDER BY pinned DESC, date DESC LIMIT 0,10", new Object[0]);
                                while (queryFinalized2.next()) {
                                    long longValue2 = queryFinalized2.longValue(0);
                                    if (!km3.C(longValue2)) {
                                        arrayList.add(Long.valueOf(longValue2));
                                        if (arrayList2 != null && arrayList3 != null) {
                                            if (km3.D(longValue2)) {
                                                arrayList4.add(Long.valueOf(longValue2));
                                            } else {
                                                arrayList5.add(Long.valueOf(-longValue2));
                                            }
                                        }
                                    }
                                }
                                queryFinalized2.dispose();
                            } else {
                                SQLiteCursor queryFinalized3 = et7Var.getMessagesStorage().b.queryFinalized("SELECT did FROM chat_hints WHERE type = 0 ORDER BY rating DESC LIMIT 4", new Object[0]);
                                while (queryFinalized3.next()) {
                                    long longValue3 = queryFinalized3.longValue(0);
                                    arrayList.add(Long.valueOf(longValue3));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (km3.D(longValue3)) {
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
                                et7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                            }
                            if (!arrayList4.isEmpty()) {
                                et7Var.m0(arrayList4, arrayList2, false);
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
                qrb qrbVar = (qrb) obj5;
                b73 b73Var = (b73) obj4;
                boolean[] zArr = (boolean[]) obj3;
                jrb jrbVar = (jrb) obj2;
                String[] strArr = (String[]) obj;
                if (!qrbVar.i) {
                    int i3 = qrbVar.m;
                    int i4 = this.b;
                    if (i3 == i4 && qrbVar.n) {
                        qrbVar.m = -1;
                    }
                    if (z) {
                        qrbVar.f(qrb.b(qrbVar.y.get()), i);
                        return;
                    } else if (b73Var != null && !zArr[0] && i == 0) {
                        new Thread(new ti9(qrbVar, jrbVar.c, new lr(i4, jrbVar, b73Var), new qxa(qrbVar, i4, jrbVar, b73Var, (byte) 9), (byte) 14), "StoryCaptions").start();
                        return;
                    } else if (b73Var == null && strArr[0] == null) {
                        if (i < 2 && jrbVar != null && (fArr = jrbVar.a) != null) {
                            long j = jrbVar.c;
                            if (fArr.length / 16 >= (j - jrbVar.b) - 2000) {
                                if (i == 0) {
                                    new Thread(new ti9(qrbVar, j, (Object) null, new arb(qrbVar, i4, i, (byte) 0), (byte) 14), "StoryCaptions").start();
                                    return;
                                } else {
                                    qrbVar.f(i4 + 1, i + 1);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    } else {
                        qrbVar.k(i4, jrbVar, b73Var, strArr[0]);
                        return;
                    }
                }
                return;
        }
    }

    public ts7(qrb qrbVar, int i, boolean z, int i2, b73 b73Var, boolean[] zArr, jrb jrbVar, String[] strArr) {
        this.e = qrbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.f = b73Var;
        this.h = zArr;
        this.n = jrbVar;
        this.r = strArr;
    }
}
