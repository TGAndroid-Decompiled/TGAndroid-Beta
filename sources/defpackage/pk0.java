package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class pk0 {
    public static volatile pk0[] f = new pk0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public nk0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public pk0(int i) {
        pk0 pk0Var;
        Exception exc;
        ok0 ok0Var;
        this.a = i;
        SharedPreferences sharedPreferences = ye7.t1(i).Y3;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        ok0 ok0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = ok0.b;
                    } catch (Exception e) {
                        exc = e;
                        pk0Var = this;
                        fd4.g(exc, true);
                        pk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        ok0Var2 = new ok0();
                    } catch (Exception e2) {
                        pk0Var = this;
                        exc = e2;
                        fd4.g(exc, true);
                        pk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                ok0Var = (ok0) TLObject.TLdeserialize(ok0.class, ok0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                pk0Var = this;
            }
            if (ok0Var != null && !ok0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < ok0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) ok0Var.a.get(i3)).contact_id));
                }
                pk0Var = this;
                try {
                    nh7.a0(i).a.c(new er6(pk0Var, i, arrayList, ok0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    fd4.g(exc, true);
                    pk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                pk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        pk0Var = this;
        pk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static pk0 a(int i) {
        pk0 pk0Var;
        pk0 pk0Var2 = f[i];
        if (pk0Var2 == null) {
            synchronized (g[i]) {
                pk0Var = f[i];
                if (pk0Var == null) {
                    pk0[] pk0VarArr = f;
                    pk0 pk0Var3 = new pk0(i);
                    pk0VarArr[i] = pk0Var3;
                    pk0Var = pk0Var3;
                }
            }
            return pk0Var;
        }
        return pk0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || nec.c(userFull)) {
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

    public final nk0 b() {
        nk0 nk0Var = this.c;
        if (nk0Var == null || this.d.contains(nk0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        nk0 nk0Var = this.c;
        if (nk0Var != null && nk0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull Z1 = ye7.t1(this.a).Z1(j);
        if (Z1 != null && e(Z1.birthday) && !nec.c(Z1)) {
            return true;
        }
        return false;
    }
}
