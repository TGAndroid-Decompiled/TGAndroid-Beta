package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.TLRPC;
public final class p89 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public p89(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        czb czbVar = (czb) this.c;
        String str = (String) this.d;
        ArrayList arrayList = new ArrayList(1);
        ?? obj = new Object();
        obj.a = str;
        obj.b = null;
        arrayList.add(obj);
        q57.e0(czbVar.a).R(arrayList, 15, false, false, new ixa((Object) czbVar, this.b, str, (Object) arrayList, (byte) 11));
    }

    private final void b() {
        qnd qndVar = (qnd) this.c;
        at7 at7Var = (at7) this.d;
        ArrayList arrayList = new ArrayList();
        fv6 fv6Var = new fv6();
        fv6 fv6Var2 = new fv6();
        try {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            SQLiteDatabase sQLiteDatabase = at7Var.b;
            Locale locale = Locale.US;
            int i = 0;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
            while (queryFinalized.next()) {
                long longValue = queryFinalized.longValue(0);
                if (!dm3.B(longValue)) {
                    arrayList.add(Long.valueOf(longValue));
                    if (dm3.D(longValue)) {
                        arrayList2.add(Long.valueOf(longValue));
                    } else {
                        arrayList3.add(Long.valueOf(-longValue));
                    }
                }
            }
            queryFinalized.dispose();
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                at7Var.n0(arrayList2, arrayList4, false);
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    TLRPC.User user = (TLRPC.User) obj;
                    fv6Var.k(user.id, user);
                }
            }
            if (!arrayList3.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                at7Var.S(TextUtils.join(",", arrayList3), arrayList5);
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    fv6Var2.k(chat.id, chat);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        an.h3(new lmb(qndVar, this.b, arrayList, fv6Var, fv6Var2));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p89.run():void");
    }

    public p89(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public p89(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
