package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
public final class rq7 implements Runnable {
    public final byte a;
    public final at7 b;
    public final int c;

    public rq7(at7 at7Var, int i, byte b) {
        this.a = b;
        this.b = at7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        SQLiteCursor queryFinalized;
        byte b = this.a;
        int i = this.c;
        at7 at7Var = this.b;
        switch (b) {
            case 0:
                at7Var.m(i);
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase = at7Var.b;
                    sQLiteDatabase.executeFast("DELETE FROM shortcut_widget WHERE id = " + i).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    at7Var.p(e, true);
                    return;
                }
            case 2:
                at7 at7Var2 = this.b;
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        fv6 fv6Var = new fv6();
                        SQLiteDatabase sQLiteDatabase2 = at7Var2.b;
                        if (i >= 0) {
                            queryFinalized = sQLiteDatabase2.queryFinalized(String.format(Locale.US, "SELECT did, last_mid, unread_count, date FROM dialogs WHERE unread_count > 0 AND folder_id = %1$d", Integer.valueOf(i)), new Object[0]);
                        } else {
                            queryFinalized = sQLiteDatabase2.queryFinalized("SELECT did, last_mid, unread_count, date FROM dialogs WHERE unread_count > 0", new Object[0]);
                        }
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                if (!dm3.C(longValue)) {
                                    ?? obj = new Object();
                                    obj.a = queryFinalized.intValue(1);
                                    obj.c = queryFinalized.intValue(2);
                                    obj.b = queryFinalized.intValue(3);
                                    fv6Var.k(longValue, obj);
                                    if (!dm3.B(longValue)) {
                                        if (dm3.y(longValue)) {
                                            long j = -longValue;
                                            if (!arrayList2.contains(Long.valueOf(j))) {
                                                arrayList2.add(Long.valueOf(j));
                                            }
                                        } else if (!arrayList.contains(Long.valueOf(longValue))) {
                                            arrayList.add(Long.valueOf(longValue));
                                        }
                                    } else {
                                        int i2 = (int) (longValue & 4294967295L);
                                        if (!arrayList3.contains(Integer.valueOf(i2))) {
                                            arrayList3.add(Integer.valueOf(i2));
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                at7Var2.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        if (!arrayList3.isEmpty()) {
                            at7Var2.W(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        }
                        if (!arrayList.isEmpty()) {
                            at7Var2.n0(arrayList, arrayList4, false);
                        }
                        if (!arrayList2.isEmpty()) {
                            at7Var2.S(TextUtils.join(",", arrayList2), arrayList5);
                        }
                        an.h3(new j75(at7Var2, arrayList4, arrayList5, arrayList6, fv6Var, (byte) 29));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            case 3:
                kq7 messagesController = at7Var.getMessagesController();
                mfe userConfig = messagesController.getUserConfig();
                int i3 = this.c;
                if (userConfig.g(i3)[0] == 2147483647L) {
                    if (i3 == 1) {
                        messagesController.m0 = false;
                        messagesController.B();
                        return;
                    }
                    messagesController.A4(i3);
                    return;
                }
                messagesController.i3(i3, 0, 10, false, new il7(messagesController, i3, (byte) 3));
                return;
            case 4:
                at7Var.getDownloadController().t(i);
                return;
            default:
                try {
                    SQLiteDatabase sQLiteDatabase3 = at7Var.b;
                    sQLiteDatabase3.executeFast("DELETE FROM business_replies WHERE topic_id = " + i).stepThis().dispose();
                    sQLiteDatabase3.executeFast("DELETE FROM quick_replies_messages WHERE topic_id = " + i).stepThis().dispose();
                    return;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
        }
    }
}
