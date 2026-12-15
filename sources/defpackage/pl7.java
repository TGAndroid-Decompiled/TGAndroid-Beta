package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
public final class pl7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public pl7(am7 am7Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i2, CountDownLatch countDownLatch) {
        this.e = am7Var;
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
                am7 am7Var = (am7) obj5;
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
                        SQLiteDatabase sQLiteDatabase = am7Var.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT did FROM shortcut_widget WHERE id = " + i2 + " ORDER BY ord ASC", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                if (longValue != -1) {
                                    arrayList.add(Long.valueOf(longValue));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (si3.D(longValue)) {
                                            arrayList4.add(Long.valueOf(longValue));
                                        } else {
                                            arrayList5.add(Long.valueOf(-longValue));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor = queryFinalized;
                                am7Var.p(e, true);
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
                                SQLiteCursor queryFinalized2 = am7Var.b.queryFinalized("SELECT did FROM dialogs WHERE folder_id = 0 ORDER BY pinned DESC, date DESC LIMIT 0,10", new Object[0]);
                                while (queryFinalized2.next()) {
                                    long longValue2 = queryFinalized2.longValue(0);
                                    if (!si3.C(longValue2)) {
                                        arrayList.add(Long.valueOf(longValue2));
                                        if (arrayList2 != null && arrayList3 != null) {
                                            if (si3.D(longValue2)) {
                                                arrayList4.add(Long.valueOf(longValue2));
                                            } else {
                                                arrayList5.add(Long.valueOf(-longValue2));
                                            }
                                        }
                                    }
                                }
                                queryFinalized2.dispose();
                            } else {
                                SQLiteCursor queryFinalized3 = am7Var.getMessagesStorage().b.queryFinalized("SELECT did FROM chat_hints WHERE type = 0 ORDER BY rating DESC LIMIT 4", new Object[0]);
                                while (queryFinalized3.next()) {
                                    long longValue3 = queryFinalized3.longValue(0);
                                    arrayList.add(Long.valueOf(longValue3));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (si3.D(longValue3)) {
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
                                am7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                            }
                            if (!arrayList4.isEmpty()) {
                                am7Var.m0(arrayList4, arrayList2, false);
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
                vhb vhbVar = (vhb) obj5;
                lp3 lp3Var = (lp3) obj4;
                boolean[] zArr = (boolean[]) obj3;
                nhb nhbVar = (nhb) obj2;
                String[] strArr = (String[]) obj;
                if (!vhbVar.h) {
                    int i3 = vhbVar.l;
                    int i4 = this.b;
                    if (i3 == i4 && vhbVar.m) {
                        vhbVar.l = -1;
                    }
                    if (z) {
                        vhbVar.g(vhb.b(vhbVar.x.get()), i);
                        return;
                    } else if (lp3Var != null && !zArr[0] && i == 0) {
                        new Thread(new ca9(vhbVar, nhbVar.c, new kq(i4, nhbVar, lp3Var), new qla(vhbVar, i4, nhbVar, lp3Var, (byte) 10), (byte) 14), "StoryCaptions").start();
                        return;
                    } else if (lp3Var == null && strArr[0] == null) {
                        if (i < 2 && nhbVar != null && (fArr = nhbVar.a) != null) {
                            long j = nhbVar.c;
                            if (fArr.length / 16 >= (j - nhbVar.b) - 2000) {
                                if (i == 0) {
                                    new Thread(new ca9(vhbVar, j, (Object) null, new au(vhbVar, i4, i, (byte) 14), (byte) 14), "StoryCaptions").start();
                                    return;
                                } else {
                                    vhbVar.g(i4 + 1, i + 1);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    } else {
                        vhbVar.j(i4, nhbVar, lp3Var, strArr[0]);
                        return;
                    }
                }
                return;
        }
    }

    public pl7(vhb vhbVar, int i, boolean z, int i2, lp3 lp3Var, boolean[] zArr, nhb nhbVar, String[] strArr) {
        this.e = vhbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.f = lp3Var;
        this.h = zArr;
        this.n = nhbVar;
        this.r = strArr;
    }
}
