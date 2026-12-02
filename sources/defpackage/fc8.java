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
public final class fc8 {
    public static volatile fc8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public fc8() {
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
                    ve4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    ve4.g(e3, true);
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
                        ve4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        ve4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        ve4.g(e7, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e8) {
                        ve4.g(e8, true);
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

    public static fc8 f() {
        fc8 fc8Var;
        fc8 fc8Var2 = j;
        if (fc8Var2 == null) {
            synchronized (fc8.class) {
                fc8Var = j;
                if (fc8Var == null) {
                    fc8Var = new fc8();
                    j = fc8Var;
                }
            }
            return fc8Var;
        }
        return fc8Var2;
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
            throw g38.b("The group ID " + str + " is associated with more than one pathway from variants", null);
        }
        hashMap.put(str, str2);
    }

    public final wa1 a(String str) {
        Integer num;
        fc8 fc8Var = this;
        HashMap hashMap = fc8Var.d;
        wa1 wa1Var = (wa1) hashMap.get(str);
        if (wa1Var == null && (num = (Integer) fc8Var.b.get(str)) != null) {
            byte[] bArr = (byte[]) fc8Var.e;
            int intValue = num.intValue();
            ?? obj = new Object();
            obj.a = "";
            obj.b = new ArrayList();
            obj.c = new ArrayList();
            obj.d = new ArrayList();
            obj.a = str;
            ArrayList arrayList = (ArrayList) fc8Var.c.get(str);
            hashMap.put(str, obj);
            short j2 = fc8Var.j(intValue);
            short j3 = fc8Var.j(intValue + 4);
            short j4 = fc8Var.j(intValue + 8);
            int i = intValue + 12;
            ArrayList arrayList2 = new ArrayList(5);
            while (true) {
                String l = fc8Var.l(i);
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
                String l2 = fc8Var.l(i2);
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
                obj2.a = fc8Var.j(i4);
                short j5 = fc8Var.j(i4 + 2);
                i4 += 4;
                ArrayList arrayList5 = new ArrayList(j5);
                int i6 = 0;
                while (i6 < j5) {
                    ?? obj3 = new Object();
                    obj3.a = fc8Var.k(i4);
                    obj3.b = fc8Var.k(i4 + 4);
                    byte b = bArr[i4 + 8];
                    obj3.c = bArr[i4 + 9];
                    byte b2 = bArr[i4 + 10];
                    byte b3 = bArr[i4 + 11];
                    obj3.d = bArr[i4 + 12];
                    byte b4 = bArr[i4 + 13];
                    short j6 = fc8Var.j(i4 + 14);
                    i4 += 16;
                    String l3 = fc8Var.l(i3 + j3 + j6);
                    obj3.e = l3;
                    int indexOf = l3.indexOf("[[");
                    if (indexOf != -1) {
                        obj3.e = obj3.e.substring(0, indexOf).concat(obj3.e.substring(obj3.e.indexOf("]]") + 2));
                    }
                    arrayList5.add(obj3);
                    i6++;
                    fc8Var = this;
                }
                obj2.b = arrayList5;
                arrayList4.add(obj2);
                i5++;
                fc8Var = this;
            }
            obj.d = arrayList4;
            return obj;
        }
        return wa1Var;
    }

    public final js5 b(List list, HashMap hashMap) {
        boolean z;
        fc8 fc8Var;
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
            cl5 cl5Var = (cl5) list.get(i);
            Uri uri = cl5Var.a;
            kl5 kl5Var = new kl5(cl5Var.b, cl5Var.e, cl5Var.d);
            if (z && (str = (String) hashMap.get(cl5Var.c)) == null) {
                fc8Var = this;
            } else {
                Uri uri2 = cl5Var.a;
                fc8Var = this;
                fc8Var.g(uri2, str, i, arrayList, kl5Var, hashMap2, hashMap3);
            }
            i++;
            this = fc8Var;
        }
        fc8 fc8Var2 = this;
        if (z) {
            ll5 ll5Var = (ll5) ((js5) fc8Var2.f).get(0);
            ll5Var.getClass();
            vs5 a = ll5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((ll5) arrayList.get(i2)).a().equals(a)) {
                    throw g38.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return js5.q(arrayList);
    }

    public final js5 c(int i) {
        el5 el5Var = (el5) this.e;
        d();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    js5 js5Var = (js5) this.i;
                    if (js5Var == null) {
                        js5 b = b(el5Var.h, this.d);
                        this.i = b;
                        return b;
                    }
                    return js5Var;
                }
                of6.i("Invalid type for creating rendition redundant group list");
                return null;
            }
            js5 js5Var2 = (js5) this.h;
            if (js5Var2 == null) {
                js5 b2 = b(el5Var.g, this.c);
                this.h = b2;
                return b2;
            }
            return js5Var2;
        }
        js5 js5Var3 = (js5) this.g;
        if (js5Var3 == null) {
            js5 b3 = b(el5Var.f, this.b);
            this.g = b3;
            return b3;
        }
        return js5Var3;
    }

    public final void d() {
        boolean z;
        el5 el5Var = (el5) this.e;
        if (((js5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = el5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                dl5 dl5Var = (dl5) el5Var.e.get(i);
                fc8 fc8Var = this;
                String g = fc8Var.g(dl5Var.a, dl5Var.g, i, arrayList, new kl5(dl5Var.b, dl5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = dl5Var.c;
                    if (str != null) {
                        i(str, g, fc8Var.b);
                    }
                    String str2 = dl5Var.d;
                    if (str2 != null) {
                        i(str2, g, fc8Var.c);
                    }
                    String str3 = dl5Var.e;
                    if (str3 != null) {
                        i(str3, g, fc8Var.d);
                    }
                }
                i++;
                this = fc8Var;
            }
            fc8 fc8Var2 = this;
            js5 q = js5.q(arrayList);
            fc8Var2.f = q;
            if (z) {
                ll5 ll5Var = (ll5) q.get(0);
                ll5Var.getClass();
                vs5 a = ll5Var.a();
                for (int i2 = 1; i2 < ((js5) fc8Var2.f).size(); i2++) {
                    if (!((ll5) ((js5) fc8Var2.f).get(i2)).a().equals(a)) {
                        throw g38.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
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
                wa1 wa1Var = null;
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    int i = 0;
                    while (i < 3 && i < substring.length()) {
                        i++;
                        wa1Var = a(substring.substring(0, i));
                        if (wa1Var != null) {
                            break;
                        }
                    }
                    if (wa1Var != null) {
                        return "+" + wa1Var.a(substring);
                    }
                } else {
                    wa1 a = a((String) this.h);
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
                                wa1Var = a(substring2.substring(0, i3));
                                if (wa1Var != null) {
                                    break;
                                }
                            }
                            if (wa1Var != null) {
                                substring2 = wa1Var.a(substring2);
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
                ve4.g(e, true);
                return str;
            }
        }
        return str;
    }

    public final String g(Uri uri, String str, int i, ArrayList arrayList, kl5 kl5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(kl5Var);
        boolean z = false;
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(kl5Var, 1);
                str = ".";
            } else {
                hashMap2.put(kl5Var, 0);
            }
            ll5 ll5Var = new ll5(kl5Var, str, uri, i);
            hashMap.put(kl5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(ll5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(kl5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw g38.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                if (i4 >= 0) {
                    z = true;
                }
                w2f.c(i4, "invalid count: %s", z);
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
                    throw new ArrayIndexOutOfBoundsException(ny6.n(j2, "Required array size too large: "));
                }
            }
            hashMap2.put(kl5Var, Integer.valueOf(i4));
            str = str2;
        }
        ll5 ll5Var2 = (ll5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) ll5Var2.b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw g38.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
        }
        ll5Var2.b.put(str, uri);
        if (i != -1) {
            ll5Var2.c.add(Integer.valueOf(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc8.l(int):java.lang.String");
    }

    public fc8(el5 el5Var) {
        this.e = el5Var;
        this.a = el5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
