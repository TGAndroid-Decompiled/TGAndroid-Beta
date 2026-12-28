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
public final class coe {
    public static volatile coe[] e = new coe[4];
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

    public coe(int i) {
        this.a = i;
    }

    public static coe b(int i) {
        coe coeVar;
        coe coeVar2 = e[i];
        if (coeVar2 == null) {
            synchronized (f[i]) {
                coeVar = e[i];
                if (coeVar == null) {
                    coe[] coeVarArr = e;
                    coe coeVar3 = new coe(i);
                    coeVarArr[i] = coeVar3;
                    coeVar = coeVar3;
                }
            }
            return coeVar;
        }
        return coeVar2;
    }

    public static String d(ksc kscVar, boolean z) {
        if (kscVar == null) {
            return null;
        }
        String str = kscVar.name;
        if (z) {
            return str + ", " + f(kscVar);
        }
        return str;
    }

    public static String f(ksc kscVar) {
        String str;
        String str2;
        int i = kscVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        if (i < 0) {
            str = "-";
        } else {
            str = "+";
        }
        String concat = "GMT".concat(str);
        int abs = Math.abs(kscVar.utc_offset) / 60;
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

    public final ksc a(String str) {
        if (str != null) {
            g();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i < arrayList.size()) {
                    ksc kscVar = (ksc) arrayList.get(i);
                    if (TextUtils.equals(kscVar.id, str)) {
                        return kscVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coe.c():java.lang.String");
    }

    public final String e(String str, boolean z) {
        String str2;
        ksc a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        String str3 = "";
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, ki6.D0().y);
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
            SharedPreferences sharedPreferences = gj7.w1(i).d4;
            s9d s9dVar = null;
            String string = sharedPreferences.getString("timezones", null);
            int i2 = 0;
            if (string != null) {
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                s9dVar = s9d.a(serializedData, serializedData.readInt32(false), false);
            }
            ArrayList arrayList = this.d;
            arrayList.clear();
            if (s9dVar != null) {
                arrayList.addAll(s9dVar.timezones);
            }
            yv7.f(i).k(yv7.x3, new Object[0]);
            ?? tLMethod = new TLMethod();
            if (s9dVar != null) {
                i2 = s9dVar.hash;
            }
            tLMethod.hash = i2;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ata(this, sharedPreferences, (byte) 19));
        }
    }
}
