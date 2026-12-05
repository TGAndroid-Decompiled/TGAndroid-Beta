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
public final class nd8 {
    public static volatile nd8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public nd8() {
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
                    ef4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    ef4.g(e3, true);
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
                        ef4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        ef4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        ef4.g(e7, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e8) {
                        ef4.g(e8, true);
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

    public static nd8 g() {
        nd8 nd8Var;
        nd8 nd8Var2 = j;
        if (nd8Var2 == null) {
            synchronized (nd8.class) {
                nd8Var = j;
                if (nd8Var == null) {
                    nd8Var = new nd8();
                    j = nd8Var;
                }
            }
            return nd8Var;
        }
        return nd8Var2;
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
            throw o48.b("The group ID " + str + " is associated with more than one pathway from variants", null);
        }
        hashMap.put(str, str2);
    }

    public final xa1 a(String str) {
        Integer num;
        nd8 nd8Var = this;
        HashMap hashMap = nd8Var.d;
        xa1 xa1Var = (xa1) hashMap.get(str);
        if (xa1Var == null && (num = (Integer) nd8Var.b.get(str)) != null) {
            byte[] bArr = (byte[]) nd8Var.e;
            int intValue = num.intValue();
            ?? obj = new Object();
            obj.a = new ArrayList();
            obj.b = "";
            obj.c = new ArrayList();
            obj.d = new ArrayList();
            obj.e = new ArrayList();
            obj.b = str;
            obj.a = (ArrayList) nd8Var.c.get(str);
            hashMap.put(str, obj);
            short k = nd8Var.k(intValue);
            short k2 = nd8Var.k(intValue + 4);
            short k3 = nd8Var.k(intValue + 8);
            int i = intValue + 12;
            ArrayList arrayList = new ArrayList(5);
            while (true) {
                String m = nd8Var.m(i);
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
                String m2 = nd8Var.m(i2);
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
                obj2.a = nd8Var.k(i4);
                short k4 = nd8Var.k(i4 + 2);
                i4 += 4;
                ArrayList arrayList4 = new ArrayList(k4);
                int i6 = 0;
                while (i6 < k4) {
                    ?? obj3 = new Object();
                    obj3.a = nd8Var.l(i4);
                    obj3.b = nd8Var.l(i4 + 4);
                    byte b = bArr[i4 + 8];
                    obj3.c = bArr[i4 + 9];
                    byte b2 = bArr[i4 + 10];
                    byte b3 = bArr[i4 + 11];
                    obj3.d = bArr[i4 + 12];
                    byte b4 = bArr[i4 + 13];
                    short k5 = nd8Var.k(i4 + 14);
                    i4 += 16;
                    String m3 = nd8Var.m(i3 + k2 + k5);
                    obj3.e = m3;
                    int indexOf = m3.indexOf("[[");
                    if (indexOf != -1) {
                        obj3.e = obj3.e.substring(0, indexOf).concat(obj3.e.substring(obj3.e.indexOf("]]") + 2));
                    }
                    arrayList4.add(obj3);
                    i6++;
                    nd8Var = this;
                }
                obj2.b = arrayList4;
                arrayList3.add(obj2);
                i5++;
                nd8Var = this;
            }
            obj.e = arrayList3;
            return obj;
        }
        return xa1Var;
    }

    public final rs5 b(List list, HashMap hashMap) {
        boolean z;
        nd8 nd8Var;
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
            kl5 kl5Var = (kl5) list.get(i);
            Uri uri = kl5Var.a;
            sl5 sl5Var = new sl5(kl5Var.b, kl5Var.e, kl5Var.d);
            if (z && (str = (String) hashMap.get(kl5Var.c)) == null) {
                nd8Var = this;
            } else {
                Uri uri2 = kl5Var.a;
                nd8Var = this;
                nd8Var.h(uri2, str, i, arrayList, sl5Var, hashMap2, hashMap3);
            }
            i++;
            this = nd8Var;
        }
        nd8 nd8Var2 = this;
        if (z) {
            tl5 tl5Var = (tl5) ((rs5) nd8Var2.f).get(0);
            tl5Var.getClass();
            dt5 a = tl5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((tl5) arrayList.get(i2)).a().equals(a)) {
                    throw o48.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return rs5.q(arrayList);
    }

    public final rs5 c(int i) {
        ml5 ml5Var = (ml5) this.e;
        d();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    rs5 rs5Var = (rs5) this.i;
                    if (rs5Var == null) {
                        rs5 b = b(ml5Var.h, this.d);
                        this.i = b;
                        return b;
                    }
                    return rs5Var;
                }
                zf6.i("Invalid type for creating rendition redundant group list");
                return null;
            }
            rs5 rs5Var2 = (rs5) this.h;
            if (rs5Var2 == null) {
                rs5 b2 = b(ml5Var.g, this.c);
                this.h = b2;
                return b2;
            }
            return rs5Var2;
        }
        rs5 rs5Var3 = (rs5) this.g;
        if (rs5Var3 == null) {
            rs5 b3 = b(ml5Var.f, this.b);
            this.g = b3;
            return b3;
        }
        return rs5Var3;
    }

    public final void d() {
        boolean z;
        ml5 ml5Var = (ml5) this.e;
        if (((rs5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = ml5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                ll5 ll5Var = (ll5) ml5Var.e.get(i);
                nd8 nd8Var = this;
                String h = nd8Var.h(ll5Var.a, ll5Var.g, i, arrayList, new sl5(ll5Var.b, ll5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = ll5Var.c;
                    if (str != null) {
                        j(str, h, nd8Var.b);
                    }
                    String str2 = ll5Var.d;
                    if (str2 != null) {
                        j(str2, h, nd8Var.c);
                    }
                    String str3 = ll5Var.e;
                    if (str3 != null) {
                        j(str3, h, nd8Var.d);
                    }
                }
                i++;
                this = nd8Var;
            }
            nd8 nd8Var2 = this;
            rs5 q = rs5.q(arrayList);
            nd8Var2.f = q;
            if (z) {
                tl5 tl5Var = (tl5) q.get(0);
                tl5Var.getClass();
                dt5 a = tl5Var.a();
                for (int i2 = 1; i2 < ((rs5) nd8Var2.f).size(); i2++) {
                    if (!((tl5) ((rs5) nd8Var2.f).get(i2)).a().equals(a)) {
                        throw o48.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final xa1 e(String str) {
        xa1 xa1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            xa1Var = a(str.substring(0, i));
            if (xa1Var != null) {
                break;
            }
        }
        return xa1Var;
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
                    xa1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    xa1 a = a((String) this.h);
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
                            xa1 e2 = e(substring2);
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
                ef4.g(e3, true);
                return str;
            }
        }
        return str;
    }

    public final String h(Uri uri, String str, int i, ArrayList arrayList, sl5 sl5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(sl5Var);
        boolean z = false;
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(sl5Var, 1);
                str = ".";
            } else {
                hashMap2.put(sl5Var, 0);
            }
            tl5 tl5Var = new tl5(sl5Var, str, uri, i);
            hashMap.put(sl5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(tl5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(sl5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw o48.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                if (i4 >= 0) {
                    z = true;
                }
                q4f.c(i4, "invalid count: %s", z);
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
                    throw new ArrayIndexOutOfBoundsException(wx6.n(j2, "Required array size too large: "));
                }
            }
            hashMap2.put(sl5Var, Integer.valueOf(i4));
            str = str2;
        }
        tl5 tl5Var2 = (tl5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) tl5Var2.b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw o48.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
        }
        tl5Var2.b.put(str, uri);
        if (i != -1) {
            tl5Var2.c.add(Integer.valueOf(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd8.m(int):java.lang.String");
    }

    public nd8(ml5 ml5Var) {
        this.e = ml5Var;
        this.a = ml5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
