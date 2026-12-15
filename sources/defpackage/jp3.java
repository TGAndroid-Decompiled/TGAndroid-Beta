package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.ui.Dictation.DictationAsr;
public final class jp3 {
    public final String a;
    public final String[] b;
    public volatile String[] c;
    public volatile String[] d;
    public volatile long e;
    public volatile long f;
    public long g;
    public boolean h;
    public int j;
    public boolean l;
    public boolean m;
    public volatile float n;
    public final Object i = new Object();
    public final ArrayList k = new ArrayList();
    public final ArrayList o = new ArrayList();
    public final HashSet p = new HashSet();

    public jp3(String str, String[] strArr, String[] strArr2, long j) {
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
            sb.append(DictationAsr.A0(this, str2));
        }
        return sb.toString();
    }

    public final String b() {
        return o40.l(new StringBuilder(), this.a, ".tzf");
    }

    public final boolean c(String str) {
        String o = DictationAsr.o(str);
        for (String str2 : this.b) {
            if (str2.equals(o)) {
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
            if (DictationAsr.o(str2).equals(str)) {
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
                String z0 = DictationAsr.z0(arrayList);
                if (z0 != null) {
                    arrayList.remove(z0);
                    arrayList.add(0, z0);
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
        if (DictationAsr.o(strArr4[0]).equals(str)) {
            Collections.sort(arrayList, new s01(strArr4, (byte) 3));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
