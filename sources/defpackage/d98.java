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
public final class d98 {
    public static volatile d98 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public d98() {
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
                    yc4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(255);
                this.c = new HashMap(255);
                this.d = new HashMap(10);
                this.i = new HashMap(255);
                int k = k(0);
                int i = 4;
                int i2 = (k * 12) + 4;
                for (int i3 = 0; i3 < k; i3++) {
                    String l = l(i);
                    String l2 = l(i + 4);
                    int k2 = k(i + 8) + i2;
                    i += 12;
                    if (l2.equals((String) this.g)) {
                        this.h = l;
                    }
                    ((HashMap) this.i).put(l2, l);
                    this.b.put(l, Integer.valueOf(k2));
                    ArrayList arrayList = (ArrayList) this.c.get(l);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.c.put(l, arrayList);
                    }
                    arrayList.add(l2);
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
                        yc4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        yc4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        yc4.g(e7, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e8) {
                        yc4.g(e8, true);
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

    public static d98 f() {
        d98 d98Var;
        d98 d98Var2 = j;
        if (d98Var2 == null) {
            synchronized (d98.class) {
                d98Var = j;
                if (d98Var == null) {
                    d98Var = new d98();
                    j = d98Var;
                }
            }
            return d98Var;
        }
        return d98Var2;
    }

    public static String h(String str, boolean z) {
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

    public static void i(String str, String str2, HashMap hashMap) {
        if (hashMap.containsKey(str) && !str2.equals(hashMap.get(str))) {
            throw e08.b("The group ID " + str + " is associated with more than one pathway from variants", null);
        }
        hashMap.put(str, str2);
    }

    public final y91 a(String str) {
        Integer num;
        d98 d98Var = this;
        HashMap hashMap = d98Var.d;
        y91 y91Var = (y91) hashMap.get(str);
        if (y91Var == null && (num = (Integer) d98Var.b.get(str)) != null) {
            byte[] bArr = (byte[]) d98Var.e;
            int intValue = num.intValue();
            ?? obj = new Object();
            obj.a = "";
            obj.b = new ArrayList();
            obj.c = new ArrayList();
            obj.d = new ArrayList();
            obj.a = str;
            ArrayList arrayList = (ArrayList) d98Var.c.get(str);
            hashMap.put(str, obj);
            short j2 = d98Var.j(intValue);
            short j3 = d98Var.j(intValue + 4);
            short j4 = d98Var.j(intValue + 8);
            int i = intValue + 12;
            ArrayList arrayList2 = new ArrayList(5);
            while (true) {
                String l = d98Var.l(i);
                if (l.length() == 0) {
                    break;
                }
                arrayList2.add(l);
                i += l.length() + 1;
            }
            obj.b = arrayList2;
            int i2 = i + 1;
            ArrayList arrayList3 = new ArrayList(5);
            while (true) {
                String l2 = d98Var.l(i2);
                if (l2.length() == 0) {
                    break;
                }
                arrayList3.add(l2);
                i2 += l2.length() + 1;
            }
            obj.c = arrayList3;
            ArrayList arrayList4 = new ArrayList(j4);
            int i3 = intValue + j2;
            int i4 = i3;
            int i5 = 0;
            while (i5 < j4) {
                ?? obj2 = new Object();
                obj2.b = new ArrayList();
                obj2.a = d98Var.j(i4);
                short j5 = d98Var.j(i4 + 2);
                i4 += 4;
                ArrayList arrayList5 = new ArrayList(j5);
                int i6 = 0;
                while (i6 < j5) {
                    ?? obj3 = new Object();
                    obj3.a = d98Var.k(i4);
                    obj3.b = d98Var.k(i4 + 4);
                    byte b = bArr[i4 + 8];
                    obj3.c = bArr[i4 + 9];
                    byte b2 = bArr[i4 + 10];
                    byte b3 = bArr[i4 + 11];
                    obj3.d = bArr[i4 + 12];
                    byte b4 = bArr[i4 + 13];
                    short j6 = d98Var.j(i4 + 14);
                    i4 += 16;
                    String l3 = d98Var.l(i3 + j3 + j6);
                    obj3.e = l3;
                    int indexOf = l3.indexOf("[[");
                    if (indexOf != -1) {
                        obj3.e = obj3.e.substring(0, indexOf).concat(obj3.e.substring(obj3.e.indexOf("]]") + 2));
                    }
                    arrayList5.add(obj3);
                    i6++;
                    d98Var = this;
                }
                obj2.b = arrayList5;
                arrayList4.add(obj2);
                i5++;
                d98Var = this;
            }
            obj.d = arrayList4;
            return obj;
        }
        return y91Var;
    }

    public final op5 b(List list, HashMap hashMap) {
        boolean z;
        d98 d98Var;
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
            gi5 gi5Var = (gi5) list.get(i);
            Uri uri = gi5Var.a;
            oi5 oi5Var = new oi5(gi5Var.b, gi5Var.e, gi5Var.d);
            if (z && (str = (String) hashMap.get(gi5Var.c)) == null) {
                d98Var = this;
            } else {
                Uri uri2 = gi5Var.a;
                d98Var = this;
                d98Var.g(uri2, str, i, arrayList, oi5Var, hashMap2, hashMap3);
            }
            i++;
            this = d98Var;
        }
        d98 d98Var2 = this;
        if (z) {
            pi5 pi5Var = (pi5) ((op5) d98Var2.f).get(0);
            pi5Var.getClass();
            aq5 a = pi5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((pi5) arrayList.get(i2)).a().equals(a)) {
                    throw e08.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return op5.q(arrayList);
    }

    public final op5 c(int i) {
        ii5 ii5Var = (ii5) this.e;
        d();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    op5 op5Var = (op5) this.i;
                    if (op5Var == null) {
                        op5 b = b(ii5Var.h, this.d);
                        this.i = b;
                        return b;
                    }
                    return op5Var;
                }
                kr5.i("Invalid type for creating rendition redundant group list");
                return null;
            }
            op5 op5Var2 = (op5) this.h;
            if (op5Var2 == null) {
                op5 b2 = b(ii5Var.g, this.c);
                this.h = b2;
                return b2;
            }
            return op5Var2;
        }
        op5 op5Var3 = (op5) this.g;
        if (op5Var3 == null) {
            op5 b3 = b(ii5Var.f, this.b);
            this.g = b3;
            return b3;
        }
        return op5Var3;
    }

    public final void d() {
        boolean z;
        ii5 ii5Var = (ii5) this.e;
        if (((op5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = ii5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                hi5 hi5Var = (hi5) ii5Var.e.get(i);
                d98 d98Var = this;
                String g = d98Var.g(hi5Var.a, hi5Var.g, i, arrayList, new oi5(hi5Var.b, hi5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = hi5Var.c;
                    if (str != null) {
                        i(str, g, d98Var.b);
                    }
                    String str2 = hi5Var.d;
                    if (str2 != null) {
                        i(str2, g, d98Var.c);
                    }
                    String str3 = hi5Var.e;
                    if (str3 != null) {
                        i(str3, g, d98Var.d);
                    }
                }
                i++;
                this = d98Var;
            }
            d98 d98Var2 = this;
            op5 q = op5.q(arrayList);
            d98Var2.f = q;
            if (z) {
                pi5 pi5Var = (pi5) q.get(0);
                pi5Var.getClass();
                aq5 a = pi5Var.a();
                for (int i2 = 1; i2 < ((op5) d98Var2.f).size(); i2++) {
                    if (!((pi5) ((op5) d98Var2.f).get(i2)).a().equals(a)) {
                        throw e08.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final String e(String str) {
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
                y91 y91Var = null;
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    int i = 0;
                    while (i < 3 && i < substring.length()) {
                        i++;
                        y91Var = a(substring.substring(0, i));
                        if (y91Var != null) {
                            break;
                        }
                    }
                    if (y91Var != null) {
                        return "+" + y91Var.a(substring);
                    }
                } else {
                    y91 a = a((String) this.h);
                    if (a != null) {
                        ArrayList arrayList = a.c;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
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
                            int i3 = 0;
                            while (i3 < 3 && i3 < substring2.length()) {
                                i3++;
                                y91Var = a(substring2.substring(0, i3));
                                if (y91Var != null) {
                                    break;
                                }
                            }
                            if (y91Var != null) {
                                substring2 = y91Var.a(substring2);
                            }
                            if (substring2.length() == 0) {
                                return str2;
                            }
                            return str2 + " " + substring2;
                        }
                        return a.a(sb2);
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
                return str;
            }
        }
        return str;
    }

    public final String g(Uri uri, String str, int i, ArrayList arrayList, oi5 oi5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(oi5Var);
        boolean z = false;
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(oi5Var, 1);
                str = ".";
            } else {
                hashMap2.put(oi5Var, 0);
            }
            pi5 pi5Var = new pi5(oi5Var, str, uri, i);
            hashMap.put(oi5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(pi5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(oi5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw e08.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                if (i4 >= 0) {
                    z = true;
                }
                yye.c(i4, "invalid count: %s", z);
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
                    throw new ArrayIndexOutOfBoundsException(uv6.n(j2, "Required array size too large: "));
                }
            }
            hashMap2.put(oi5Var, Integer.valueOf(i4));
            str = str2;
        }
        pi5 pi5Var2 = (pi5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) pi5Var2.b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw e08.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
        }
        pi5Var2.b.put(str, uri);
        if (i != -1) {
            pi5Var2.c.add(Integer.valueOf(i));
        }
        return str;
    }

    public final short j(int i) {
        if (i + 2 <= ((byte[]) this.e).length) {
            ((ByteBuffer) this.f).position(i);
            return ((ByteBuffer) this.f).getShort();
        }
        return (short) 0;
    }

    public final int k(int i) {
        if (i + 4 <= ((byte[]) this.e).length) {
            ((ByteBuffer) this.f).position(i);
            return ((ByteBuffer) this.f).getInt();
        }
        return 0;
    }

    public final java.lang.String l(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d98.l(int):java.lang.String");
    }

    public d98(ii5 ii5Var) {
        this.e = ii5Var;
        this.a = ii5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
