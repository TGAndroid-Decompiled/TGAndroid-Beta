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
public final class ml0 {
    public static volatile ml0[] f = new ml0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public zzf c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public ml0(int i) {
        ml0 ml0Var;
        Exception exc;
        ll0 ll0Var;
        this.a = i;
        SharedPreferences sharedPreferences = mk7.w1(i).d4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        ll0 ll0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = ll0.b;
                    } catch (Exception e) {
                        exc = e;
                        ml0Var = this;
                        ug4.g(exc, true);
                        ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        ll0Var2 = new ll0();
                    } catch (Exception e2) {
                        ml0Var = this;
                        exc = e2;
                        ug4.g(exc, true);
                        ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                ll0Var = (ll0) TLObject.TLdeserialize((Class<ll0>) ll0.class, ll0Var2, (InputSerializedData) serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                ml0Var = this;
            }
            if (ll0Var != null && !ll0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < ll0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((a0c) ll0Var.a.get(i3)).contact_id));
                }
                ml0Var = this;
                try {
                    cn7.c0(i).a.b(new ww6(ml0Var, i, arrayList, ll0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    ug4.g(exc, true);
                    ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        ml0Var = this;
        ml0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static ml0 a(int i) {
        ml0 ml0Var;
        ml0 ml0Var2 = f[i];
        if (ml0Var2 == null) {
            synchronized (g[i]) {
                ml0Var = f[i];
                if (ml0Var == null) {
                    ml0[] ml0VarArr = f;
                    ml0 ml0Var3 = new ml0(i);
                    ml0VarArr[i] = ml0Var3;
                    ml0Var = ml0Var3;
                }
            }
            return ml0Var;
        }
        return ml0Var2;
    }

    public static boolean d(osb osbVar) {
        if (osbVar == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(5);
        int i2 = calendar.get(2) + 1;
        if (osbVar.day != i || osbVar.month != i2) {
            return false;
        }
        return true;
    }

    public static boolean e(l2d l2dVar) {
        if (l2dVar == null || !d(l2dVar.birthday) || faf.c(l2dVar)) {
            return false;
        }
        return true;
    }

    public final zzf b() {
        zzf zzfVar = this.c;
        if (zzfVar != null) {
            if (this.d.contains((String) zzfVar.b)) {
                return null;
            }
            return this.c;
        }
        return null;
    }

    public final boolean c(long j) {
        zzf zzfVar = this.c;
        if (zzfVar != null && zzfVar.e(j)) {
            return true;
        }
        l2d c2 = mk7.w1(this.a).c2(j);
        if (c2 != null && d(c2.birthday) && !faf.c(c2)) {
            return true;
        }
        return false;
    }
}
