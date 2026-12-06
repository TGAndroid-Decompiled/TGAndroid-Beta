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
public final class tk0 {
    public static volatile tk0[] f = new tk0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public rk0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public tk0(int i) {
        tk0 tk0Var;
        Exception exc;
        sk0 sk0Var;
        this.a = i;
        SharedPreferences sharedPreferences = qh7.s1(i).a4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        sk0 sk0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = sk0.b;
                    } catch (Exception e) {
                        exc = e;
                        tk0Var = this;
                        if4.g(exc, true);
                        tk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        sk0Var2 = new sk0();
                    } catch (Exception e2) {
                        tk0Var = this;
                        exc = e2;
                        if4.g(exc, true);
                        tk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                sk0Var = (sk0) TLObject.TLdeserialize(sk0.class, sk0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                tk0Var = this;
            }
            if (sk0Var != null && !sk0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sk0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) sk0Var.a.get(i3)).contact_id));
                }
                tk0Var = this;
                try {
                    gk7.a0(i).a.b(new vt6(tk0Var, i, arrayList, sk0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    if4.g(exc, true);
                    tk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                tk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        tk0Var = this;
        tk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static tk0 a(int i) {
        tk0 tk0Var;
        tk0 tk0Var2 = f[i];
        if (tk0Var2 == null) {
            synchronized (g[i]) {
                tk0Var = f[i];
                if (tk0Var == null) {
                    tk0[] tk0VarArr = f;
                    tk0 tk0Var3 = new tk0(i);
                    tk0VarArr[i] = tk0Var3;
                    tk0Var = tk0Var3;
                }
            }
            return tk0Var;
        }
        return tk0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || ijc.c(userFull)) {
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

    public final rk0 b() {
        rk0 rk0Var = this.c;
        if (rk0Var == null || this.d.contains(rk0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        rk0 rk0Var = this.c;
        if (rk0Var != null && rk0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull Y1 = qh7.s1(this.a).Y1(j);
        if (Y1 != null && e(Y1.birthday) && !ijc.c(Y1)) {
            return true;
        }
        return false;
    }
}
