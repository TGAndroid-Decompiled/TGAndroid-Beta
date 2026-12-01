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
public final class ak0 {
    public static volatile ak0[] f = new ak0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public yj0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public ak0(int i) {
        ak0 ak0Var;
        Exception exc;
        zj0 zj0Var;
        this.a = i;
        SharedPreferences sharedPreferences = fg7.s1(i).Y3;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        zj0 zj0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = zj0.b;
                    } catch (Exception e) {
                        exc = e;
                        ak0Var = this;
                        zd4.g(exc, true);
                        ak0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        zj0Var2 = new zj0();
                    } catch (Exception e2) {
                        ak0Var = this;
                        exc = e2;
                        zd4.g(exc, true);
                        ak0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                zj0Var = (zj0) TLObject.TLdeserialize(zj0.class, zj0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                ak0Var = this;
            }
            if (zj0Var != null && !zj0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < zj0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) zj0Var.a.get(i3)).contact_id));
                }
                ak0Var = this;
                try {
                    ui7.a0(i).a.c(new ks6(ak0Var, i, arrayList, zj0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    zd4.g(exc, true);
                    ak0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                ak0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        ak0Var = this;
        ak0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static ak0 a(int i) {
        ak0 ak0Var;
        ak0 ak0Var2 = f[i];
        if (ak0Var2 == null) {
            synchronized (g[i]) {
                ak0Var = f[i];
                if (ak0Var == null) {
                    ak0[] ak0VarArr = f;
                    ak0 ak0Var3 = new ak0(i);
                    ak0VarArr[i] = ak0Var3;
                    ak0Var = ak0Var3;
                }
            }
            return ak0Var;
        }
        return ak0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || lgc.c(userFull)) {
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

    public final yj0 b() {
        yj0 yj0Var = this.c;
        if (yj0Var == null || this.d.contains(yj0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        yj0 yj0Var = this.c;
        if (yj0Var != null && yj0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull Y1 = fg7.s1(this.a).Y1(j);
        if (Y1 != null && e(Y1.birthday) && !lgc.c(Y1)) {
            return true;
        }
        return false;
    }
}
