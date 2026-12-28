package defpackage;

import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
public final class sf8 {
    public static volatile sf8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public sf8() {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        this.a = false;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            inputStream = a.b.getAssets().open("PhoneFormats.dat");
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr, 0, 1024);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                this.e = byteArray;
                ByteBuffer wrap = ByteBuffer.wrap(byteArray);
                this.f = wrap;
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(255);
                this.c = new HashMap(255);
                this.d = new HashMap(10);
                this.i = new HashMap(255);
                int l = l(0);
                int i = 4;
                int i2 = (l * 12) + 4;
                for (int i3 = 0; i3 < l; i3++) {
                    String m = m(i);
                    String m2 = m(i + 4);
                    int l2 = l(i + 8) + i2;
                    i += 12;
                    if (m2.equals((String) this.g)) {
                        this.h = m;
                    }
                    ((HashMap) this.i).put(m2, m);
                    this.b.put(m, Integer.valueOf(l2));
                    ArrayList arrayList = (ArrayList) this.c.get(m);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.c.put(m, arrayList);
                    }
                    arrayList.add(m2);
                }
                String str = (String) this.h;
                if (str != null) {
                    a(str);
                }
                this.a = true;
            } catch (Exception e4) {
                e = e4;
                byteArrayOutputStream2 = byteArrayOutputStream;
                e.printStackTrace();
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e5) {
                        tg4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        tg4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        tg4.g(e7, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e8) {
                        tg4.g(e8, true);
                    }
                }
                throw th;
            }
        } catch (Exception e9) {
            e = e9;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    public static sf8 g() {
        sf8 sf8Var;
        sf8 sf8Var2 = j;
        if (sf8Var2 == null) {
            synchronized (sf8.class) {
                sf8Var = j;
                if (sf8Var == null) {
                    sf8Var = new sf8();
                    j = sf8Var;
                }
            }
            return sf8Var;
        }
        return sf8Var2;
    }

    public static String i(String str, boolean z) {
        String str2;
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        if (z) {
            str2 = "0123456789+";
        } else {
            str2 = "0123456789";
        }
        for (int length = sb.length() - 1; length >= 0; length--) {
            if (!str2.contains(sb.substring(length, length + 1))) {
                sb.deleteCharAt(length);
            }
        }
        return sb.toString();
    }

    public static void j(String str, String str2, HashMap hashMap) {
        if (hashMap.containsKey(str) && !str2.equals(hashMap.get(str))) {
            throw c78.b("The group ID " + str + " is associated with more than one pathway from variants", null);
        }
        hashMap.put(str, str2);
    }

    public final mb1 a(String str) {
        Integer num;
        sf8 sf8Var = this;
        HashMap hashMap = sf8Var.d;
        mb1 mb1Var = (mb1) hashMap.get(str);
        if (mb1Var == null && (num = (Integer) sf8Var.b.get(str)) != null) {
            byte[] bArr = (byte[]) sf8Var.e;
            int intValue = num.intValue();
            ?? obj = new Object();
            obj.a = new ArrayList();
            obj.b = "";
            obj.c = new ArrayList();
            obj.d = new ArrayList();
            obj.e = new ArrayList();
            obj.b = str;
            obj.a = (ArrayList) sf8Var.c.get(str);
            hashMap.put(str, obj);
            short k = sf8Var.k(intValue);
            short k2 = sf8Var.k(intValue + 4);
            short k3 = sf8Var.k(intValue + 8);
            int i = intValue + 12;
            ArrayList arrayList = new ArrayList(5);
            while (true) {
                String m = sf8Var.m(i);
                if (m.length() == 0) {
                    break;
                }
                arrayList.add(m);
                i += m.length() + 1;
            }
            obj.c = arrayList;
            int i2 = i + 1;
            ArrayList arrayList2 = new ArrayList(5);
            while (true) {
                String m2 = sf8Var.m(i2);
                if (m2.length() == 0) {
                    break;
                }
                arrayList2.add(m2);
                i2 += m2.length() + 1;
            }
            obj.d = arrayList2;
            ArrayList arrayList3 = new ArrayList(k3);
            int i3 = intValue + k;
            int i4 = i3;
            int i5 = 0;
            while (i5 < k3) {
                ?? obj2 = new Object();
                obj2.b = new ArrayList();
                obj2.a = sf8Var.k(i4);
                short k4 = sf8Var.k(i4 + 2);
                i4 += 4;
                ArrayList arrayList4 = new ArrayList(k4);
                int i6 = 0;
                while (i6 < k4) {
                    ?? obj3 = new Object();
                    obj3.a = sf8Var.l(i4);
                    obj3.b = sf8Var.l(i4 + 4);
                    byte b = bArr[i4 + 8];
                    obj3.c = bArr[i4 + 9];
                    byte b2 = bArr[i4 + 10];
                    byte b3 = bArr[i4 + 11];
                    obj3.d = bArr[i4 + 12];
                    byte b4 = bArr[i4 + 13];
                    short k5 = sf8Var.k(i4 + 14);
                    i4 += 16;
                    String m3 = sf8Var.m(i3 + k2 + k5);
                    obj3.e = m3;
                    int indexOf = m3.indexOf("[[");
                    if (indexOf != -1) {
                        obj3.e = obj3.e.substring(0, indexOf).concat(obj3.e.substring(obj3.e.indexOf("]]") + 2));
                    }
                    arrayList4.add(obj3);
                    i6++;
                    sf8Var = this;
                }
                obj2.b = arrayList4;
                arrayList3.add(obj2);
                i5++;
                sf8Var = this;
            }
            obj.e = arrayList3;
            return obj;
        }
        return mb1Var;
    }

    public final dv5 b(List list, HashMap hashMap) {
        boolean z;
        sf8 sf8Var;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        int i = 0;
        while (true) {
            int size = list.size();
            z = this.a;
            String str = null;
            if (i >= size) {
                break;
            }
            un5 un5Var = (un5) list.get(i);
            Uri uri = un5Var.a;
            co5 co5Var = new co5(un5Var.b, un5Var.e, un5Var.d);
            if (z && (str = (String) hashMap.get(un5Var.c)) == null) {
                sf8Var = this;
            } else {
                Uri uri2 = un5Var.a;
                sf8Var = this;
                sf8Var.h(uri2, str, i, arrayList, co5Var, hashMap2, hashMap3);
            }
            i++;
            this = sf8Var;
        }
        sf8 sf8Var2 = this;
        if (z) {
            do5 do5Var = (do5) ((dv5) sf8Var2.f).get(0);
            do5Var.getClass();
            pv5 a = do5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((do5) arrayList.get(i2)).a().equals(a)) {
                    throw c78.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return dv5.q(arrayList);
    }

    public final dv5 c(int i) {
        wn5 wn5Var = (wn5) this.e;
        d();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    dv5 dv5Var = (dv5) this.i;
                    if (dv5Var == null) {
                        dv5 b = b(wn5Var.h, this.d);
                        this.i = b;
                        return b;
                    }
                    return dv5Var;
                }
                ji6.l("Invalid type for creating rendition redundant group list");
                return null;
            }
            dv5 dv5Var2 = (dv5) this.h;
            if (dv5Var2 == null) {
                dv5 b2 = b(wn5Var.g, this.c);
                this.h = b2;
                return b2;
            }
            return dv5Var2;
        }
        dv5 dv5Var3 = (dv5) this.g;
        if (dv5Var3 == null) {
            dv5 b3 = b(wn5Var.f, this.b);
            this.g = b3;
            return b3;
        }
        return dv5Var3;
    }

    public final void d() {
        boolean z;
        wn5 wn5Var = (wn5) this.e;
        if (((dv5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = wn5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                vn5 vn5Var = (vn5) wn5Var.e.get(i);
                sf8 sf8Var = this;
                String h = sf8Var.h(vn5Var.a, vn5Var.g, i, arrayList, new co5(vn5Var.b, vn5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = vn5Var.c;
                    if (str != null) {
                        j(str, h, sf8Var.b);
                    }
                    String str2 = vn5Var.d;
                    if (str2 != null) {
                        j(str2, h, sf8Var.c);
                    }
                    String str3 = vn5Var.e;
                    if (str3 != null) {
                        j(str3, h, sf8Var.d);
                    }
                }
                i++;
                this = sf8Var;
            }
            sf8 sf8Var2 = this;
            dv5 q = dv5.q(arrayList);
            sf8Var2.f = q;
            if (z) {
                do5 do5Var = (do5) q.get(0);
                do5Var.getClass();
                pv5 a = do5Var.a();
                for (int i2 = 1; i2 < ((dv5) sf8Var2.f).size(); i2++) {
                    if (!((do5) ((dv5) sf8Var2.f).get(i2)).a().equals(a)) {
                        throw c78.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final mb1 e(String str) {
        mb1 mb1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            mb1Var = a(str.substring(0, i));
            if (mb1Var != null) {
                break;
            }
        }
        return mb1Var;
    }

    public final String f(String str) {
        String str2;
        if (this.a) {
            try {
                StringBuilder sb = new StringBuilder(str);
                for (int length = sb.length() - 1; length >= 0; length--) {
                    if (!"0123456789+*#".contains(sb.substring(length, length + 1))) {
                        sb.deleteCharAt(length);
                    }
                }
                String sb2 = sb.toString();
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    mb1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    mb1 a = a((String) this.h);
                    if (a != null) {
                        ArrayList arrayList = a.d;
                        int size = arrayList.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                str2 = (String) obj;
                                if (sb2.startsWith(str2)) {
                                    break;
                                }
                            } else {
                                str2 = null;
                                break;
                            }
                        }
                        if (str2 != null) {
                            String substring2 = sb2.substring(str2.length());
                            mb1 e2 = e(substring2);
                            if (e2 != null) {
                                substring2 = e2.a(substring2);
                            }
                            if (substring2.length() == 0) {
                                return str2;
                            }
                            return str2 + " " + substring2;
                        }
                        return a.a(sb2);
                    }
                }
            } catch (Exception e3) {
                tg4.g(e3, true);
                return str;
            }
        }
        return str;
    }

    public final String h(Uri uri, String str, int i, ArrayList arrayList, co5 co5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(co5Var);
        boolean z = false;
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(co5Var, 1);
                str = ".";
            } else {
                hashMap2.put(co5Var, 0);
            }
            do5 do5Var = new do5(co5Var, str, uri, i);
            hashMap.put(co5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(do5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(co5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw c78.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                if (i4 >= 0) {
                    z = true;
                }
                evh.c(i4, "invalid count: %s", z);
                if (i4 != 0) {
                    str2 = ".";
                } else {
                    str2 = "";
                }
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 == j2) {
                    char[] cArr = new char[i5];
                    ".".getChars(0, 1, cArr, 0);
                    while (true) {
                        i2 = i5 - i3;
                        if (i3 >= i2) {
                            break;
                        }
                        System.arraycopy(cArr, 0, cArr, i3, i3);
                        i3 <<= 1;
                    }
                    System.arraycopy(cArr, 0, cArr, i3, i2);
                    str2 = new String(cArr);
                } else {
                    throw new ArrayIndexOutOfBoundsException(ss6.n(j2, "Required array size too large: "));
                }
            }
            hashMap2.put(co5Var, Integer.valueOf(i4));
            str = str2;
        }
        do5 do5Var2 = (do5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) do5Var2.b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw c78.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
        }
        do5Var2.b.put(str, uri);
        if (i != -1) {
            do5Var2.c.add(Integer.valueOf(i));
        }
        return str;
    }

    public final short k(int i) {
        if (i + 2 <= ((byte[]) this.e).length) {
            ((ByteBuffer) this.f).position(i);
            return ((ByteBuffer) this.f).getShort();
        }
        return (short) 0;
    }

    public final int l(int i) {
        if (i + 4 <= ((byte[]) this.e).length) {
            ((ByteBuffer) this.f).position(i);
            return ((ByteBuffer) this.f).getInt();
        }
        return 0;
    }

    public final java.lang.String m(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf8.m(int):java.lang.String");
    }

    public sf8(wn5 wn5Var) {
        this.e = wn5Var;
        this.a = wn5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
