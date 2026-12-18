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
public final class kl0 {
    public static volatile kl0[] f = new kl0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public il0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public kl0(int i) {
        kl0 kl0Var;
        Exception exc;
        jl0 jl0Var;
        this.a = i;
        SharedPreferences sharedPreferences = ep7.s1(i).d4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        jl0 jl0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = jl0.b;
                    } catch (Exception e) {
                        exc = e;
                        kl0Var = this;
                        pj4.g(exc, true);
                        kl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        jl0Var2 = new jl0();
                    } catch (Exception e2) {
                        kl0Var = this;
                        exc = e2;
                        pj4.g(exc, true);
                        kl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                jl0Var = (jl0) TLObject.TLdeserialize(jl0.class, jl0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                kl0Var = this;
            }
            if (jl0Var != null && !jl0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < jl0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) jl0Var.a.get(i3)).contact_id));
                }
                kl0Var = this;
                try {
                    sr7.a0(i).a.b(new i17(kl0Var, i, arrayList, jl0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    pj4.g(exc, true);
                    kl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                kl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        kl0Var = this;
        kl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static kl0 a(int i) {
        kl0 kl0Var;
        kl0 kl0Var2 = f[i];
        if (kl0Var2 == null) {
            synchronized (g[i]) {
                kl0Var = f[i];
                if (kl0Var == null) {
                    kl0[] kl0VarArr = f;
                    kl0 kl0Var3 = new kl0(i);
                    kl0VarArr[i] = kl0Var3;
                    kl0Var = kl0Var3;
                }
            }
            return kl0Var;
        }
        return kl0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || muc.c(userFull)) {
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

    public final il0 b() {
        il0 il0Var = this.c;
        if (il0Var == null || this.d.contains(il0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        il0 il0Var = this.c;
        if (il0Var != null && il0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull Y1 = ep7.s1(this.a).Y1(j);
        if (Y1 != null && e(Y1.birthday) && !muc.c(Y1)) {
            return true;
        }
        return false;
    }
}
