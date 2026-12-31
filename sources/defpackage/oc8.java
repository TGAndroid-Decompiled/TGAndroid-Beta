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
public final class oc8 {
    public static volatile oc8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public oc8() {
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
                    qe4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    qe4.g(e3, true);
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
                        qe4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        qe4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        qe4.g(e7, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e8) {
                        qe4.g(e8, true);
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

    public static oc8 g() {
        oc8 oc8Var;
        oc8 oc8Var2 = j;
        if (oc8Var2 == null) {
            synchronized (oc8.class) {
                oc8Var = j;
                if (oc8Var == null) {
                    oc8Var = new oc8();
                    j = oc8Var;
                }
            }
            return oc8Var;
        }
        return oc8Var2;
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
            throw k48.b("The group ID " + str + " is associated with more than one pathway from variants", null);
        }
        hashMap.put(str, str2);
    }

    public final ya1 a(String str) {
        Integer num;
        oc8 oc8Var = this;
        HashMap hashMap = oc8Var.d;
        ya1 ya1Var = (ya1) hashMap.get(str);
        if (ya1Var == null && (num = (Integer) oc8Var.b.get(str)) != null) {
            byte[] bArr = (byte[]) oc8Var.e;
            int intValue = num.intValue();
            ?? obj = new Object();
            obj.a = new ArrayList();
            obj.b = "";
            obj.c = new ArrayList();
            obj.d = new ArrayList();
            obj.e = new ArrayList();
            obj.b = str;
            obj.a = (ArrayList) oc8Var.c.get(str);
            hashMap.put(str, obj);
            short k = oc8Var.k(intValue);
            short k2 = oc8Var.k(intValue + 4);
            short k3 = oc8Var.k(intValue + 8);
            int i = intValue + 12;
            ArrayList arrayList = new ArrayList(5);
            while (true) {
                String m = oc8Var.m(i);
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
                String m2 = oc8Var.m(i2);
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
                obj2.a = oc8Var.k(i4);
                short k4 = oc8Var.k(i4 + 2);
                i4 += 4;
                ArrayList arrayList4 = new ArrayList(k4);
                int i6 = 0;
                while (i6 < k4) {
                    ?? obj3 = new Object();
                    obj3.a = oc8Var.l(i4);
                    obj3.b = oc8Var.l(i4 + 4);
                    byte b = bArr[i4 + 8];
                    obj3.c = bArr[i4 + 9];
                    byte b2 = bArr[i4 + 10];
                    byte b3 = bArr[i4 + 11];
                    obj3.d = bArr[i4 + 12];
                    byte b4 = bArr[i4 + 13];
                    short k5 = oc8Var.k(i4 + 14);
                    i4 += 16;
                    String m3 = oc8Var.m(i3 + k2 + k5);
                    obj3.e = m3;
                    int indexOf = m3.indexOf("[[");
                    if (indexOf != -1) {
                        obj3.e = obj3.e.substring(0, indexOf).concat(obj3.e.substring(obj3.e.indexOf("]]") + 2));
                    }
                    arrayList4.add(obj3);
                    i6++;
                    oc8Var = this;
                }
                obj2.b = arrayList4;
                arrayList3.add(obj2);
                i5++;
                oc8Var = this;
            }
            obj.e = arrayList3;
            return obj;
        }
        return ya1Var;
    }

    public final vr5 b(List list, HashMap hashMap) {
        boolean z;
        oc8 oc8Var;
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
            sk5 sk5Var = (sk5) list.get(i);
            Uri uri = sk5Var.a;
            al5 al5Var = new al5(sk5Var.b, sk5Var.e, sk5Var.d);
            if (z && (str = (String) hashMap.get(sk5Var.c)) == null) {
                oc8Var = this;
            } else {
                Uri uri2 = sk5Var.a;
                oc8Var = this;
                oc8Var.h(uri2, str, i, arrayList, al5Var, hashMap2, hashMap3);
            }
            i++;
            this = oc8Var;
        }
        oc8 oc8Var2 = this;
        if (z) {
            bl5 bl5Var = (bl5) ((vr5) oc8Var2.f).get(0);
            bl5Var.getClass();
            hs5 a = bl5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((bl5) arrayList.get(i2)).a().equals(a)) {
                    throw k48.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return vr5.q(arrayList);
    }

    public final vr5 c(int i) {
        uk5 uk5Var = (uk5) this.e;
        d();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    vr5 vr5Var = (vr5) this.i;
                    if (vr5Var == null) {
                        vr5 b = b(uk5Var.h, this.d);
                        this.i = b;
                        return b;
                    }
                    return vr5Var;
                }
                qf6.j("Invalid type for creating rendition redundant group list");
                return null;
            }
            vr5 vr5Var2 = (vr5) this.h;
            if (vr5Var2 == null) {
                vr5 b2 = b(uk5Var.g, this.c);
                this.h = b2;
                return b2;
            }
            return vr5Var2;
        }
        vr5 vr5Var3 = (vr5) this.g;
        if (vr5Var3 == null) {
            vr5 b3 = b(uk5Var.f, this.b);
            this.g = b3;
            return b3;
        }
        return vr5Var3;
    }

    public final void d() {
        boolean z;
        uk5 uk5Var = (uk5) this.e;
        if (((vr5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = uk5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                tk5 tk5Var = (tk5) uk5Var.e.get(i);
                oc8 oc8Var = this;
                String h = oc8Var.h(tk5Var.a, tk5Var.g, i, arrayList, new al5(tk5Var.b, tk5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = tk5Var.c;
                    if (str != null) {
                        j(str, h, oc8Var.b);
                    }
                    String str2 = tk5Var.d;
                    if (str2 != null) {
                        j(str2, h, oc8Var.c);
                    }
                    String str3 = tk5Var.e;
                    if (str3 != null) {
                        j(str3, h, oc8Var.d);
                    }
                }
                i++;
                this = oc8Var;
            }
            oc8 oc8Var2 = this;
            vr5 q = vr5.q(arrayList);
            oc8Var2.f = q;
            if (z) {
                bl5 bl5Var = (bl5) q.get(0);
                bl5Var.getClass();
                hs5 a = bl5Var.a();
                for (int i2 = 1; i2 < ((vr5) oc8Var2.f).size(); i2++) {
                    if (!((bl5) ((vr5) oc8Var2.f).get(i2)).a().equals(a)) {
                        throw k48.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final ya1 e(String str) {
        ya1 ya1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            ya1Var = a(str.substring(0, i));
            if (ya1Var != null) {
                break;
            }
        }
        return ya1Var;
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
                    ya1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    ya1 a = a((String) this.h);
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
                            ya1 e2 = e(substring2);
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
                qe4.g(e3, true);
                return str;
            }
        }
        return str;
    }

    public final String h(Uri uri, String str, int i, ArrayList arrayList, al5 al5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(al5Var);
        boolean z = false;
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(al5Var, 1);
                str = ".";
            } else {
                hashMap2.put(al5Var, 0);
            }
            bl5 bl5Var = new bl5(al5Var, str, uri, i);
            hashMap.put(al5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(bl5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(al5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw k48.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                if (i4 >= 0) {
                    z = true;
                }
                a7i.c(i4, "invalid count: %s", z);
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
                    throw new ArrayIndexOutOfBoundsException(zo6.n(j2, "Required array size too large: "));
                }
            }
            hashMap2.put(al5Var, Integer.valueOf(i4));
            str = str2;
        }
        bl5 bl5Var2 = (bl5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) bl5Var2.b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw k48.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
        }
        bl5Var2.b.put(str, uri);
        if (i != -1) {
            bl5Var2.c.add(Integer.valueOf(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc8.m(int):java.lang.String");
    }

    public oc8(uk5 uk5Var) {
        this.e = uk5Var;
        this.a = uk5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
