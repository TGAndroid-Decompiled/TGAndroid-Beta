package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.ui.Dictation.DictationAsr;
public final class lo3 {
    public final String a;
    public final String[] b;
    public volatile String[] c;
    public volatile String[] d;
    public volatile long e;
    public volatile long f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile float k;
    public final ArrayList h = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final HashSet m = new HashSet();

    public lo3(String str, String[] strArr, String[] strArr2, long j) {
        this.a = str;
        this.b = strArr;
        this.c = strArr2;
        this.e = j;
    }

    public final String a(String str) {
        String[] split;
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split(",")) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(DictationAsr.q0(this, str2));
        }
        return sb.toString();
    }

    public final String b() {
        return z00.k(new StringBuilder(), this.a, ".tzf");
    }

    public final boolean c(String str) {
        for (String str2 : this.b) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final String[] d(String str) {
        String[] strArr;
        String[] strArr2 = this.c;
        String[] strArr3 = this.d;
        ArrayList arrayList = new ArrayList();
        if (strArr3 != null) {
            strArr = strArr3;
        } else {
            strArr = strArr2;
        }
        for (String str2 : strArr) {
            if (DictationAsr.n(str2).equals(str)) {
                arrayList.add(str2);
            }
        }
        if (strArr3 != null) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (String str3 : strArr2) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str4 = (String) obj;
                    if (str4.equalsIgnoreCase(str3) && !arrayList2.contains(str4)) {
                        arrayList2.add(str4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                String p0 = DictationAsr.p0(arrayList);
                if (p0 != null) {
                    arrayList.remove(p0);
                    arrayList.add(0, p0);
                }
            } else {
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    String str5 = (String) obj2;
                    if (!arrayList2.contains(str5)) {
                        arrayList2.add(str5);
                    }
                }
                arrayList = arrayList2;
            }
        }
        String[] strArr4 = DictationAsr.d[0];
        if (DictationAsr.n(strArr4[0]).equals(str)) {
            Collections.sort(arrayList, new h01(strArr4, (byte) 3));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
