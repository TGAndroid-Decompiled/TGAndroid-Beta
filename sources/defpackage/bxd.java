package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class bxd {
    public static volatile bxd[] e = new bxd[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public boolean b;
    public boolean c;
    public final ArrayList d = new ArrayList();

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public bxd(int i) {
        this.a = i;
    }

    public static bxd b(int i) {
        bxd bxdVar;
        bxd bxdVar2 = e[i];
        if (bxdVar2 == null) {
            synchronized (f[i]) {
                bxdVar = e[i];
                if (bxdVar == null) {
                    bxd[] bxdVarArr = e;
                    bxd bxdVar3 = new bxd(i);
                    bxdVarArr[i] = bxdVar3;
                    bxdVar = bxdVar3;
                }
            }
            return bxdVar;
        }
        return bxdVar2;
    }

    public static String d(p9c p9cVar, boolean z) {
        if (p9cVar == null) {
            return null;
        }
        String str = p9cVar.name;
        if (z) {
            return str + ", " + f(p9cVar);
        }
        return str;
    }

    public static String f(p9c p9cVar) {
        String str;
        String str2;
        int i = p9cVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        if (i < 0) {
            str = "-";
        } else {
            str = "+";
        }
        String concat = "GMT".concat(str);
        int abs = Math.abs(p9cVar.utc_offset) / 60;
        int i2 = abs / 60;
        int i3 = abs % 60;
        StringBuilder sb = new StringBuilder(concat);
        String str3 = "";
        if (i2 >= 10) {
            str2 = "";
        } else {
            str2 = "0";
        }
        sb.append(str2);
        sb.append(i2);
        StringBuilder sb2 = new StringBuilder(sb.toString().concat(":"));
        if (i3 < 10) {
            str3 = "0";
        }
        sb2.append(str3);
        sb2.append(i3);
        return sb2.toString();
    }

    public final p9c a(String str) {
        if (str != null) {
            g();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i < arrayList.size()) {
                    p9c p9cVar = (p9c) arrayList.get(i);
                    if (TextUtils.equals(p9cVar.id, str)) {
                        return p9cVar;
                    }
                    i++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    public final java.lang.String c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxd.c():java.lang.String");
    }

    public final String e(String str, boolean z) {
        String str2;
        p9c a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        String str3 = "";
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, qo6.D0().y);
            str2 = "GMT";
            if (displayName.length() != 1 || displayName.charAt(0) != 'Z') {
                str2 = "GMT".concat(displayName);
            }
        } else {
            str2 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(of.getId().replace("/", ", ").replace("_", " "));
        if (str2 != null) {
            str3 = ", ".concat(str2);
        }
        sb.append(str3);
        return sb.toString();
    }

    public final void g() {
        if (!this.b && !this.c) {
            this.b = true;
            int i = this.a;
            SharedPreferences sharedPreferences = kq7.w1(i).d4;
            TLRPC.help_timezonesList help_timezoneslist = null;
            String string = sharedPreferences.getString("timezones", null);
            int i2 = 0;
            if (string != null) {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                help_timezoneslist = TLRPC.help_timezonesList.TLdeserialize(serializedData, serializedData.readInt32(false), false);
            }
            ArrayList arrayList = this.d;
            arrayList.clear();
            if (help_timezoneslist != null) {
                arrayList.addAll(help_timezoneslist.timezones);
            }
            e38.f(i).k(e38.x3, new Object[0]);
            ?? tLMethod = new TLMethod();
            if (help_timezoneslist != null) {
                i2 = help_timezoneslist.hash;
            }
            tLMethod.hash = i2;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new x3b(this, sharedPreferences, (byte) 20));
        }
    }
}
