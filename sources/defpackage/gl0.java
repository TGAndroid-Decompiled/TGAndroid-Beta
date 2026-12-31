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
public final class gl0 {
    public static volatile gl0[] f = new gl0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public r7g c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public gl0(int i) {
        gl0 gl0Var;
        Exception exc;
        fl0 fl0Var;
        this.a = i;
        SharedPreferences sharedPreferences = gg7.w1(i).d4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        fl0 fl0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = fl0.b;
                    } catch (Exception e) {
                        exc = e;
                        gl0Var = this;
                        qe4.g(exc, true);
                        gl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        fl0Var2 = new fl0();
                    } catch (Exception e2) {
                        gl0Var = this;
                        exc = e2;
                        qe4.g(exc, true);
                        gl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                fl0Var = (fl0) TLObject.TLdeserialize((Class<fl0>) fl0.class, fl0Var2, (InputSerializedData) serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                gl0Var = this;
            }
            if (fl0Var != null && !fl0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < fl0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((kub) fl0Var.a.get(i3)).contact_id));
                }
                gl0Var = this;
                try {
                    wi7.c0(i).a.b(new jt6(gl0Var, i, arrayList, fl0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    qe4.g(exc, true);
                    gl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                gl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        gl0Var = this;
        gl0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static gl0 a(int i) {
        gl0 gl0Var;
        gl0 gl0Var2 = f[i];
        if (gl0Var2 == null) {
            synchronized (g[i]) {
                gl0Var = f[i];
                if (gl0Var == null) {
                    gl0[] gl0VarArr = f;
                    gl0 gl0Var3 = new gl0(i);
                    gl0VarArr[i] = gl0Var3;
                    gl0Var = gl0Var3;
                }
            }
            return gl0Var;
        }
        return gl0Var2;
    }

    public static boolean d(elb elbVar) {
        if (elbVar == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(5);
        int i2 = calendar.get(2) + 1;
        if (elbVar.day != i || elbVar.month != i2) {
            return false;
        }
        return true;
    }

    public static boolean e(t8d t8dVar) {
        if (t8dVar == null || !d(t8dVar.birthday) || iif.c(t8dVar)) {
            return false;
        }
        return true;
    }

    public final r7g b() {
        r7g r7gVar = this.c;
        if (r7gVar != null) {
            if (this.d.contains((String) r7gVar.a)) {
                return null;
            }
            return this.c;
        }
        return null;
    }

    public final boolean c(long j) {
        r7g r7gVar = this.c;
        if (r7gVar != null && r7gVar.j(j)) {
            return true;
        }
        t8d c2 = gg7.w1(this.a).c2(j);
        if (c2 != null && d(c2.birthday) && !iif.c(c2)) {
            return true;
        }
        return false;
    }
}
