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
public final class qe8 {
    public static volatile qe8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public qe8() {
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
                    lf4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    lf4.g(e3, true);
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
                        lf4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        lf4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        lf4.g(e7, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e8) {
                        lf4.g(e8, true);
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

    public static qe8 g() {
        qe8 qe8Var;
        qe8 qe8Var2 = j;
        if (qe8Var2 == null) {
            synchronized (qe8.class) {
                qe8Var = j;
                if (qe8Var == null) {
                    qe8Var = new qe8();
                    j = qe8Var;
                }
            }
            return qe8Var;
        }
        return qe8Var2;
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
            throw r58.b("The group ID " + str + " is associated with more than one pathway from variants", null);
        }
        hashMap.put(str, str2);
    }

    public final hb1 a(String str) {
        Integer num;
        qe8 qe8Var = this;
        HashMap hashMap = qe8Var.d;
        hb1 hb1Var = (hb1) hashMap.get(str);
        if (hb1Var == null && (num = (Integer) qe8Var.b.get(str)) != null) {
            byte[] bArr = (byte[]) qe8Var.e;
            int intValue = num.intValue();
            ?? obj = new Object();
            obj.a = new ArrayList();
            obj.b = "";
            obj.c = new ArrayList();
            obj.d = new ArrayList();
            obj.e = new ArrayList();
            obj.b = str;
            obj.a = (ArrayList) qe8Var.c.get(str);
            hashMap.put(str, obj);
            short k = qe8Var.k(intValue);
            short k2 = qe8Var.k(intValue + 4);
            short k3 = qe8Var.k(intValue + 8);
            int i = intValue + 12;
            ArrayList arrayList = new ArrayList(5);
            while (true) {
                String m = qe8Var.m(i);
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
                String m2 = qe8Var.m(i2);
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
                obj2.a = qe8Var.k(i4);
                short k4 = qe8Var.k(i4 + 2);
                i4 += 4;
                ArrayList arrayList4 = new ArrayList(k4);
                int i6 = 0;
                while (i6 < k4) {
                    ?? obj3 = new Object();
                    obj3.a = qe8Var.l(i4);
                    obj3.b = qe8Var.l(i4 + 4);
                    byte b = bArr[i4 + 8];
                    obj3.c = bArr[i4 + 9];
                    byte b2 = bArr[i4 + 10];
                    byte b3 = bArr[i4 + 11];
                    obj3.d = bArr[i4 + 12];
                    byte b4 = bArr[i4 + 13];
                    short k5 = qe8Var.k(i4 + 14);
                    i4 += 16;
                    String m3 = qe8Var.m(i3 + k2 + k5);
                    obj3.e = m3;
                    int indexOf = m3.indexOf("[[");
                    if (indexOf != -1) {
                        obj3.e = obj3.e.substring(0, indexOf).concat(obj3.e.substring(obj3.e.indexOf("]]") + 2));
                    }
                    arrayList4.add(obj3);
                    i6++;
                    qe8Var = this;
                }
                obj2.b = arrayList4;
                arrayList3.add(obj2);
                i5++;
                qe8Var = this;
            }
            obj.e = arrayList3;
            return obj;
        }
        return hb1Var;
    }

    public final bu5 b(List list, HashMap hashMap) {
        boolean z;
        qe8 qe8Var;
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
            tm5 tm5Var = (tm5) list.get(i);
            Uri uri = tm5Var.a;
            bn5 bn5Var = new bn5(tm5Var.b, tm5Var.e, tm5Var.d);
            if (z && (str = (String) hashMap.get(tm5Var.c)) == null) {
                qe8Var = this;
            } else {
                Uri uri2 = tm5Var.a;
                qe8Var = this;
                qe8Var.h(uri2, str, i, arrayList, bn5Var, hashMap2, hashMap3);
            }
            i++;
            this = qe8Var;
        }
        qe8 qe8Var2 = this;
        if (z) {
            cn5 cn5Var = (cn5) ((bu5) qe8Var2.f).get(0);
            cn5Var.getClass();
            nu5 a = cn5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((cn5) arrayList.get(i2)).a().equals(a)) {
                    throw r58.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return bu5.q(arrayList);
    }

    public final bu5 c(int i) {
        vm5 vm5Var = (vm5) this.e;
        d();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    bu5 bu5Var = (bu5) this.i;
                    if (bu5Var == null) {
                        bu5 b = b(vm5Var.h, this.d);
                        this.i = b;
                        return b;
                    }
                    return bu5Var;
                }
                ih6.i("Invalid type for creating rendition redundant group list");
                return null;
            }
            bu5 bu5Var2 = (bu5) this.h;
            if (bu5Var2 == null) {
                bu5 b2 = b(vm5Var.g, this.c);
                this.h = b2;
                return b2;
            }
            return bu5Var2;
        }
        bu5 bu5Var3 = (bu5) this.g;
        if (bu5Var3 == null) {
            bu5 b3 = b(vm5Var.f, this.b);
            this.g = b3;
            return b3;
        }
        return bu5Var3;
    }

    public final void d() {
        boolean z;
        vm5 vm5Var = (vm5) this.e;
        if (((bu5) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = vm5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                um5 um5Var = (um5) vm5Var.e.get(i);
                qe8 qe8Var = this;
                String h = qe8Var.h(um5Var.a, um5Var.g, i, arrayList, new bn5(um5Var.b, um5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = um5Var.c;
                    if (str != null) {
                        j(str, h, qe8Var.b);
                    }
                    String str2 = um5Var.d;
                    if (str2 != null) {
                        j(str2, h, qe8Var.c);
                    }
                    String str3 = um5Var.e;
                    if (str3 != null) {
                        j(str3, h, qe8Var.d);
                    }
                }
                i++;
                this = qe8Var;
            }
            qe8 qe8Var2 = this;
            bu5 q = bu5.q(arrayList);
            qe8Var2.f = q;
            if (z) {
                cn5 cn5Var = (cn5) q.get(0);
                cn5Var.getClass();
                nu5 a = cn5Var.a();
                for (int i2 = 1; i2 < ((bu5) qe8Var2.f).size(); i2++) {
                    if (!((cn5) ((bu5) qe8Var2.f).get(i2)).a().equals(a)) {
                        throw r58.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final hb1 e(String str) {
        hb1 hb1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            hb1Var = a(str.substring(0, i));
            if (hb1Var != null) {
                break;
            }
        }
        return hb1Var;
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
                    hb1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    hb1 a = a((String) this.h);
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
                            hb1 e2 = e(substring2);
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
                lf4.g(e3, true);
                return str;
            }
        }
        return str;
    }

    public final String h(Uri uri, String str, int i, ArrayList arrayList, bn5 bn5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(bn5Var);
        boolean z = false;
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(bn5Var, 1);
                str = ".";
            } else {
                hashMap2.put(bn5Var, 0);
            }
            cn5 cn5Var = new cn5(bn5Var, str, uri, i);
            hashMap.put(bn5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(cn5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(bn5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw r58.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                if (i4 >= 0) {
                    z = true;
                }
                g5f.c(i4, "invalid count: %s", z);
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
                    throw new ArrayIndexOutOfBoundsException(xz6.n(j2, "Required array size too large: "));
                }
            }
            hashMap2.put(bn5Var, Integer.valueOf(i4));
            str = str2;
        }
        cn5 cn5Var2 = (cn5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) cn5Var2.b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw r58.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
        }
        cn5Var2.b.put(str, uri);
        if (i != -1) {
            cn5Var2.c.add(Integer.valueOf(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe8.m(int):java.lang.String");
    }

    public qe8(vm5 vm5Var) {
        this.e = vm5Var;
        this.a = vm5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
