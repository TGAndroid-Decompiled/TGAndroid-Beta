package defpackage;

import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
public final class bs6 implements f9a {
    public static final bs6[] h = new bs6[4];
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public bs6(int i, fs6 fs6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = fs6Var;
        zr6 c = fs6Var.c(fs6Var.j().index, new rq6(fs6Var, (byte) 1));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length >= 16 && "MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            int s = s(8, g);
            int s2 = s(12, g);
            if (s == 1 && s2 >= 0 && (s2 << 3) + 16 <= g.length) {
                this.d = new long[s2];
                int i2 = 0;
                while (true) {
                    jArr = (long[]) this.d;
                    if (i2 >= s2) {
                        break;
                    }
                    int i3 = i2 << 3;
                    jArr[i2] = (s(i3 + 16, g) & 4294967295L) | (s(i3 + 20, g) << 32);
                    i2++;
                }
                Arrays.sort(jArr);
                zr6 c2 = fs6Var.c(fs6Var.j().style, new rq6(fs6Var, (byte) 1));
                ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(c2.g((int) c2.c, 0L)));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            while (true) {
                                int read = zipInputStream.read(bArr);
                                if (read > 0) {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                }
                            }
                            ((HashMap) this.e).put(nextEntry.getName(), byteArrayOutputStream.toString("UTF-8"));
                        } else {
                            zipInputStream.close();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                vi6.l(o40.i(s, s2, "unsupported map index ", "/"));
                throw null;
            }
        } else {
            vi6.l("bad map index");
            throw null;
        }
    }

    public static void d(float f, float f2, float f3, float f4, int i, float[] fArr) {
        int i2 = i << 3;
        fArr[i2] = f;
        fArr[i2 + 1] = f2;
        fArr[i2 + 2] = f3;
        fArr[i2 + 3] = f2;
        fArr[i2 + 4] = f3;
        fArr[i2 + 5] = f4;
        fArr[i2 + 6] = f;
        fArr[i2 + 7] = f4;
    }

    public static void m(bs6 bs6Var, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = bs6Var.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        bs6Var.l(i, str, str2);
        throw null;
    }

    public static int s(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static bs6 t(int i) {
        fs6 d = fs6.d(i);
        int h2 = d.h();
        bs6[] bs6VarArr = h;
        synchronized (bs6VarArr) {
            bs6 bs6Var = bs6VarArr[i];
            if (bs6Var != null && bs6Var.b == h2) {
                return bs6Var;
            }
            bs6 bs6Var2 = new bs6(h2, d);
            synchronized (bs6VarArr) {
                bs6VarArr[i] = bs6Var2;
            }
            return bs6Var2;
        }
    }

    public final int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 >= charSequence.length()) {
            this.b = i;
            if (i2 < charSequence.length()) {
                return a(this.b, charSequence);
            }
            m(this, "Unexpected EOF during unicode escape", 0, 6);
            throw null;
        }
        ((StringBuilder) this.e).append((char) (o(i + 3, charSequence) + (o(i, charSequence) << 12) + (o(i + 1, charSequence) << 8) + (o(i + 2, charSequence) << 4)));
        return i2;
    }

    @Override
    public final void b(m88 m88Var) {
        w5c w5cVar;
        int i;
        w5c w5cVar2;
        SparseArray sparseArray;
        int i2;
        jf1 jf1Var;
        int i3;
        mjc b0;
        int i4;
        int i5;
        w5c w5cVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        jf1 jf1Var2 = (jf1) this.c;
        jjc jjcVar = (jjc) this.f;
        SparseArray sparseArray3 = jjcVar.h;
        SparseBooleanArray sparseBooleanArray = jjcVar.i;
        qd qdVar = jjcVar.f;
        List list = jjcVar.c;
        byte b = jjcVar.a;
        if (m88Var.A() == 2) {
            if (b != 1 && b != 2 && jjcVar.n != 1) {
                w5cVar = new w5c(((w5c) list.get(0)).d());
                list.add(w5cVar);
            } else {
                w5cVar = (w5c) list.get(0);
            }
            if ((m88Var.A() & 128) != 0) {
                m88Var.O(1);
                int H = m88Var.H();
                m88Var.O(3);
                m88Var.k(0, 2, jf1Var2.b);
                jf1Var2.l(0);
                jf1Var2.n(3);
                jjcVar.t = jf1Var2.f(13);
                m88Var.k(0, 2, jf1Var2.b);
                jf1Var2.l(0);
                jf1Var2.n(4);
                m88Var.O(jf1Var2.f(12));
                if (b == 2 && jjcVar.r == null) {
                    mjc b02 = qdVar.b0(21, new u89(21, null, 0, null, spc.b));
                    jjcVar.r = b02;
                    if (b02 != null) {
                        b02.c(w5cVar, jjcVar.m, new ljc(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = m88Var.a();
                while (a > 0) {
                    m88Var.k(0, 5, jf1Var2.b);
                    jf1Var2.l(0);
                    int f = jf1Var2.f(8);
                    jf1Var2.n(3);
                    int f2 = jf1Var2.f(13);
                    jf1Var2.n(4);
                    int f3 = jf1Var2.f(12);
                    int i6 = m88Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (m88Var.b < i7) {
                            int A = m88Var.A();
                            jf1Var = jf1Var2;
                            int A2 = m88Var.b + m88Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = m88Var.C();
                                if (C == 1094921523) {
                                    i8 = 129;
                                } else if (C == 1161904947) {
                                    i8 = 135;
                                } else {
                                    if (C != 1094921524) {
                                        if (C == 1212503619) {
                                            i8 = 36;
                                        }
                                    }
                                    i8 = 172;
                                }
                                i4 = A2;
                                i5 = H;
                                w5cVar3 = w5cVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                w5cVar3 = w5cVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                w5cVar3 = w5cVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = m88Var.A();
                                    if (A3 != 21) {
                                        if (A3 == 14) {
                                            i8 = 136;
                                        } else if (A3 == 33) {
                                            i8 = 139;
                                        }
                                    }
                                    i8 = 172;
                                } else if (A == 123) {
                                    i8 = 138;
                                } else if (A == 10) {
                                    str = m88Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = m88Var.A();
                                    i5 = H;
                                    w5cVar3 = w5cVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (m88Var.b < A2) {
                                        String trim = m88Var.y(3, StandardCharsets.UTF_8).trim();
                                        m88Var.A();
                                        w5c w5cVar4 = w5cVar;
                                        byte[] bArr = new byte[4];
                                        m88Var.k(0, 4, bArr);
                                        arrayList2.add(new kjc(trim, bArr));
                                        w5cVar = w5cVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    w5cVar3 = w5cVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    w5cVar3 = w5cVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                w5cVar3 = w5cVar;
                            }
                            m88Var.O(i4 - m88Var.b);
                            w5cVar = w5cVar3;
                            jf1Var2 = jf1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            jf1Var = jf1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    w5c w5cVar5 = w5cVar;
                    m88Var.N(i7);
                    u89 u89Var = new u89(i8, str, i9, arrayList, Arrays.copyOfRange(m88Var.a, i6, i7));
                    if (f == 6 || f == 5) {
                        f = i8;
                    }
                    int i12 = i10 - (f3 + 5);
                    if (b == 2) {
                        i3 = f;
                    } else {
                        i3 = f2;
                    }
                    if (!sparseBooleanArray.get(i3)) {
                        if (b == 2 && f == 21) {
                            b0 = jjcVar.r;
                        } else {
                            b0 = qdVar.b0(f, u89Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, b0);
                        }
                    }
                    a = i12;
                    w5cVar = w5cVar5;
                    jf1Var2 = jf1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                w5c w5cVar6 = w5cVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    jjcVar.j.put(valueAt, true);
                    mjc mjcVar = (mjc) sparseArray2.valueAt(i14);
                    if (mjcVar != null) {
                        if (mjcVar != jjcVar.r) {
                            i2 = i13;
                            w5cVar2 = w5cVar6;
                            mjcVar.c(w5cVar2, jjcVar.m, new ljc(i2, keyAt, 8192));
                        } else {
                            w5cVar2 = w5cVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, mjcVar);
                    } else {
                        w5cVar2 = w5cVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    w5cVar6 = w5cVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!jjcVar.o) {
                        jjcVar.m.j0();
                        jjcVar.n = 0;
                        jjcVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = jjcVar.n - 1;
                }
                jjcVar.n = i;
                if (i == 0) {
                    jjcVar.m.j0();
                    jjcVar.o = true;
                }
            }
        }
    }

    public final boolean e() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i;
                if (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') {
                    return false;
                }
                return true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public final void f(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                    m(this, "Expected valid boolean literal prefix, but had '" + k() + '\'', 0, 6);
                    throw null;
                }
            }
            this.b = str.length() + i;
            return;
        }
        m(this, "Unexpected end of boolean literal", 0, 6);
        throw null;
    }

    public final String g() {
        String str;
        char c;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        h('\"');
        int i = this.b;
        int g = jpb.g(str2, '\"', i, 4);
        if (g != -1) {
            int i2 = i;
            while (i2 < g) {
                if (str2.charAt(i2) == '\\') {
                    int i3 = this.b;
                    char charAt = str2.charAt(i2);
                    boolean z = false;
                    while (charAt != '\"') {
                        if (charAt == '\\') {
                            sb.append((CharSequence) str2, i3, i2);
                            int u = u(i2 + 1);
                            if (u != -1) {
                                int i4 = u + 1;
                                char charAt2 = str2.charAt(u);
                                if (charAt2 == 'u') {
                                    i4 = a(i4, str2);
                                } else {
                                    if (charAt2 < 'u') {
                                        c = gl1.a[charAt2];
                                    } else {
                                        c = 0;
                                    }
                                    if (c != 0) {
                                        sb.append(c);
                                    } else {
                                        m(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                        throw null;
                                    }
                                }
                                i3 = u(i4);
                                if (i3 == -1) {
                                    m(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                m(this, "Expected escape sequence to continue, got EOF", 0, 6);
                                throw null;
                            }
                        } else {
                            i2++;
                            if (i2 >= str2.length()) {
                                sb.append((CharSequence) str2, i3, i2);
                                i3 = u(i2);
                                if (i3 == -1) {
                                    m(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                continue;
                                charAt = str2.charAt(i2);
                            }
                        }
                        i2 = i3;
                        z = true;
                        charAt = str2.charAt(i2);
                    }
                    if (!z) {
                        str = str2.subSequence(i3, i2).toString();
                    } else {
                        sb.append((CharSequence) str2, i3, i2);
                        String sb2 = sb.toString();
                        sb.setLength(0);
                        str = sb2;
                    }
                    this.b = i2 + 1;
                    return str;
                }
                i2++;
            }
            this.b = g + 1;
            return str2.substring(i, g);
        }
        k();
        n((byte) 1, false);
        throw null;
    }

    public final void h(char c) {
        int i = this.b;
        if (i != -1) {
            String str = (String) this.f;
            while (i < str.length()) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.b = i2;
                    if (charAt == c) {
                        return;
                    }
                    y(c);
                    throw null;
                }
                i = i2;
            }
            this.b = -1;
            y(c);
            throw null;
        }
        y(c);
        throw null;
    }

    public final long i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs6.i():long");
    }

    public final String j() {
        String str = (String) this.d;
        if (str != null) {
            str.getClass();
            this.d = null;
            return str;
        }
        return g();
    }

    public final String k() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        String str3 = (String) this.d;
        if (str3 != null) {
            str3.getClass();
            this.d = null;
            return str3;
        }
        int w = w();
        if (w < str2.length() && w != -1) {
            byte a = f4e.a(str2.charAt(w));
            if (a == 1) {
                return j();
            }
            if (a == 0) {
                boolean z = false;
                while (f4e.a(str2.charAt(w)) == 0) {
                    w++;
                    if (w >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, w);
                        int u = u(w);
                        if (u == -1) {
                            this.b = w;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        w = u;
                        z = true;
                    }
                }
                int i = this.b;
                if (!z) {
                    str = str2.subSequence(i, w).toString();
                } else {
                    sb.append((CharSequence) str2, i, w);
                    String sb3 = sb.toString();
                    sb.setLength(0);
                    str = sb3;
                }
                this.b = w;
                return str;
            }
            m(this, "Expected beginning of the string, but got " + str2.charAt(w), 0, 6);
            throw null;
        }
        m(this, "EOF", w, 4);
        throw null;
    }

    public final void l(int i, String str, String str2) {
        String concat;
        String str3;
        str2.getClass();
        if (str2.length() == 0) {
            concat = "";
        } else {
            concat = "\n".concat(str2);
        }
        StringBuilder m = o40.m(str, " at path: ");
        m.append(((kq) this.c).n());
        m.append(concat);
        String sb = m.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) d5f.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new IllegalArgumentException(str4);
    }

    public final void n(byte b, boolean z) {
        String str;
        int i;
        String str2;
        String str3 = (String) this.f;
        if (b == 1) {
            str = "quotation mark '\"'";
        } else if (b == 2) {
            str = "string escape sequence '\\'";
        } else if (b == 4) {
            str = "comma ','";
        } else if (b == 5) {
            str = "colon ':'";
        } else if (b == 6) {
            str = "start of the object '{'";
        } else if (b == 7) {
            str = "end of the object '}'";
        } else if (b == 8) {
            str = "start of the array '['";
        } else if (b == 9) {
            str = "end of the array ']'";
        } else if (b == 10) {
            str = "end of the input";
        } else if (b == Byte.MAX_VALUE) {
            str = "invalid token";
        } else {
            str = "valid token";
        }
        int i2 = this.b;
        if (z) {
            i = i2 - 1;
        } else {
            i = i2;
        }
        if (i2 != str3.length() && i >= 0) {
            str2 = String.valueOf(str3.charAt(i));
        } else {
            str2 = "EOF";
        }
        m(this, o40.k("Expected ", str, ", but had '", str2, "' instead"), i, 4);
        throw null;
    }

    public final int o(int i, CharSequence charSequence) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        m(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] p(int i, int i2, int i3) {
        long j;
        s48 s48Var;
        int i4 = i;
        while (true) {
            if (i4 >= 0) {
                int i5 = i - i4;
                j = s48.e(i4, i2 >> i5, i3 >> i5);
                if (Arrays.binarySearch((long[]) this.d, j) >= 0) {
                    break;
                }
                i4--;
            } else {
                j = -1;
                break;
            }
        }
        if (j < 0) {
            return null;
        }
        synchronized (((LruCache) this.f)) {
            s48Var = (s48) ((LruCache) this.f).get(Long.valueOf(j));
            if (s48Var == null) {
                s48Var = new s48(((fs6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), s48Var);
                }
            }
        }
        return s48Var.a(i, i2, i3);
    }

    public final boolean q(bs6 bs6Var, int i) {
        if (Objects.equals(((nl9[]) this.c)[i], ((nl9[]) bs6Var.c)[i]) && Objects.equals(((aa4[]) this.d)[i], ((aa4[]) bs6Var.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean r(int i) {
        if (((nl9[]) this.c)[i] != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((ko7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((o74) this.d);
                sb.append("\n version: ");
                sb.append((nrc) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((b01) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((b01) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 4:
                return "JsonReader(source='" + ((Object) ((String) this.f)) + "', currentPosition=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public final int u(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final void v(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final int w() {
        char charAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.f;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    public final boolean x() {
        int w = w();
        String str = (String) this.f;
        if (w >= str.length() || w == -1 || str.charAt(w) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void y(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String k = k();
                this.b = i;
                if (ry5.a(k, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(f4e.a(c), true);
        throw null;
    }

    public final void z(int i) {
        cvb[] cvbVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (cvb cvbVar : ((cvb[][]) this.d)[i]) {
            z(cvbVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((cvb[]) this.c)[i2] = cvbVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
    }

    public bs6() {
        this.a = (byte) 3;
    }

    public bs6(int i) {
        this.a = (byte) 2;
        this.b = i;
        int i2 = i << 3;
        this.c = new float[i2];
        this.d = new float[i2];
        this.e = new short[i * 6];
        this.f = new int[i << 2];
        for (short s = 0; s < i; s = (short) (s + 1)) {
            int i3 = s * 6;
            int i4 = s << 2;
            short[] sArr = (short[]) this.e;
            short s2 = (short) i4;
            sArr[i3] = s2;
            sArr[i3 + 1] = (short) (i4 + 1);
            short s3 = (short) (i4 + 2);
            sArr[i3 + 2] = s3;
            sArr[i3 + 3] = s3;
            sArr[i3 + 4] = (short) (i4 + 3);
            sArr[i3 + 5] = s2;
        }
    }

    public bs6(nl9[] nl9VarArr, aa4[] aa4VarArr, dfc dfcVar, xy4 xy4Var) {
        this.a = (byte) 1;
        vaf.f(nl9VarArr.length == aa4VarArr.length);
        this.c = nl9VarArr;
        this.d = (aa4[]) aa4VarArr.clone();
        this.e = dfcVar;
        this.f = xy4Var;
        this.b = nl9VarArr.length;
    }

    public bs6(String str) {
        this.a = (byte) 4;
        str.getClass();
        kq kqVar = new kq((byte) 7, false);
        kqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        kqVar.d = iArr;
        kqVar.b = -1;
        this.c = kqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public bs6(jjc jjcVar, int i) {
        this.a = (byte) 6;
        this.f = jjcVar;
        this.c = new jf1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public bs6(evb evbVar, cvb[] cvbVarArr) {
        this.a = (byte) 5;
        this.f = evbVar;
        int length = cvbVarArr.length;
        this.c = new cvb[length];
        this.b = length - 1;
        int e = evbVar.e() + 1;
        cvb[][] cvbVarArr2 = new cvb[e];
        int[] iArr = new int[e];
        for (cvb cvbVar : cvbVarArr) {
            int i = cvbVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            cvbVarArr2[i2] = new cvb[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (cvb cvbVar2 : cvbVarArr) {
            int i3 = cvbVar2.a.a;
            cvb[] cvbVarArr3 = cvbVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            cvbVarArr3[i4] = cvbVar2;
        }
        this.d = cvbVarArr2;
        this.e = new int[((evb) this.f).e() + 1];
    }
}
