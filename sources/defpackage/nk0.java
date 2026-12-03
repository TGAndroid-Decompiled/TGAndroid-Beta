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
public final class nk0 {
    public static volatile nk0[] f = new nk0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public lk0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public nk0(int i) {
        nk0 nk0Var;
        Exception exc;
        mk0 mk0Var;
        this.a = i;
        SharedPreferences sharedPreferences = yg7.s1(i).Y3;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        mk0 mk0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = mk0.b;
                    } catch (Exception e) {
                        exc = e;
                        nk0Var = this;
                        ue4.g(exc, true);
                        nk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        mk0Var2 = new mk0();
                    } catch (Exception e2) {
                        nk0Var = this;
                        exc = e2;
                        ue4.g(exc, true);
                        nk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                mk0Var = (mk0) TLObject.TLdeserialize(mk0.class, mk0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                nk0Var = this;
            }
            if (mk0Var != null && !mk0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < mk0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) mk0Var.a.get(i3)).contact_id));
                }
                nk0Var = this;
                try {
                    oj7.a0(i).a.c(new dt6(nk0Var, i, arrayList, mk0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    ue4.g(exc, true);
                    nk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                nk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        nk0Var = this;
        nk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static nk0 a(int i) {
        nk0 nk0Var;
        nk0 nk0Var2 = f[i];
        if (nk0Var2 == null) {
            synchronized (g[i]) {
                nk0Var = f[i];
                if (nk0Var == null) {
                    nk0[] nk0VarArr = f;
                    nk0 nk0Var3 = new nk0(i);
                    nk0VarArr[i] = nk0Var3;
                    nk0Var = nk0Var3;
                }
            }
            return nk0Var;
        }
        return nk0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || lhc.c(userFull)) {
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

    public final lk0 b() {
        lk0 lk0Var = this.c;
        if (lk0Var == null || this.d.contains(lk0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        lk0 lk0Var = this.c;
        if (lk0Var != null && lk0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull Y1 = yg7.s1(this.a).Y1(j);
        if (Y1 != null && e(Y1.birthday) && !lhc.c(Y1)) {
            return true;
        }
        return false;
    }
}
