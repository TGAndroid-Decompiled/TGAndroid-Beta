package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class hm0 {
    public static volatile hm0[] f = new hm0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public fm0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public hm0(int i) {
        hm0 hm0Var;
        Exception exc;
        gm0 gm0Var;
        this.a = i;
        SharedPreferences sharedPreferences = kq7.w1(i).d4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        gm0 gm0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = gm0.b;
                    } catch (Exception e) {
                        exc = e;
                        hm0Var = this;
                        mk4.g(exc, true);
                        hm0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        gm0Var2 = new gm0();
                    } catch (Exception e2) {
                        hm0Var = this;
                        exc = e2;
                        mk4.g(exc, true);
                        hm0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                gm0Var = (gm0) TLObject.TLdeserialize((Class<gm0>) gm0.class, gm0Var2, (InputSerializedData) serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                hm0Var = this;
            }
            if (gm0Var != null && !gm0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < gm0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((k2c) gm0Var.a.get(i3)).contact_id));
                }
                hm0Var = this;
                try {
                    at7.b0(i).a.b(new n27(hm0Var, i, arrayList, gm0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    mk4.g(exc, true);
                    hm0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                hm0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        hm0Var = this;
        hm0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static hm0 a(int i) {
        hm0 hm0Var;
        hm0 hm0Var2 = f[i];
        if (hm0Var2 == null) {
            synchronized (g[i]) {
                hm0Var = f[i];
                if (hm0Var == null) {
                    hm0[] hm0VarArr = f;
                    hm0 hm0Var3 = new hm0(i);
                    hm0VarArr[i] = hm0Var3;
                    hm0Var = hm0Var3;
                }
            }
            return hm0Var;
        }
        return hm0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || zfe.c(userFull)) {
            return false;
        }
        return true;
    }

    public static boolean e(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(5);
        int i2 = calendar.get(2) + 1;
        if (tL_birthday.day != i || tL_birthday.month != i2) {
            return false;
        }
        return true;
    }

    public final fm0 b() {
        fm0 fm0Var = this.c;
        if (fm0Var == null || this.d.contains(fm0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        fm0 fm0Var = this.c;
        if (fm0Var != null && fm0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull c2 = kq7.w1(this.a).c2(j);
        if (c2 != null && e(c2.birthday) && !zfe.c(c2)) {
            return true;
        }
        return false;
    }
}
