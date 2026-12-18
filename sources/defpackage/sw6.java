package defpackage;

import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
public final class sw6 implements i85, afa {
    public static final sw6[] h = new sw6[4];
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sw6(int i, xw6 xw6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = xw6Var;
        qw6 c = xw6Var.c(xw6Var.j().index, new vw6(xw6Var, (byte) 0));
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
                qw6 c2 = xw6Var.c(xw6Var.j().style, new vw6(xw6Var, (byte) 0));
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
                nn6.o(y40.h(s, s2, "unsupported map index ", "/"));
                throw null;
            }
        } else {
            nn6.o("bad map index");
            throw null;
        }
    }

    public static void d(float[] fArr, int i, float f, float f2, float f3, float f4) {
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

    public static void m(sw6 sw6Var, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = sw6Var.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        sw6Var.l(i, str, str2);
        throw null;
    }

    public static int s(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static sw6 t(int i) {
        xw6 d = xw6.d(i);
        int h2 = d.h();
        sw6[] sw6VarArr = h;
        synchronized (sw6VarArr) {
            sw6 sw6Var = sw6VarArr[i];
            if (sw6Var != null && sw6Var.b == h2) {
                return sw6Var;
            }
            sw6 sw6Var2 = new sw6(h2, d);
            synchronized (sw6VarArr) {
                sw6VarArr[i] = sw6Var2;
            }
            return sw6Var2;
        }
    }

    public final void A(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String k = k();
                this.b = i;
                if (j36.a(k, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(kbe.a(c), true);
        throw null;
    }

    public final void B(int i) {
        x0c[] x0cVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (x0c x0cVar : ((x0c[][]) this.d)[i]) {
            B(x0cVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((x0c[]) this.c)[i2] = x0cVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final synchronized void G() {
        pac pacVar = (pac) ((ArrayDeque) this.f).poll();
        if (pacVar == null) {
            this.b++;
            return;
        }
        ((pyc) this.e).f(new mg1(this, pacVar, (byte) 4), true);
        pac pacVar2 = (pac) ((ArrayDeque) this.f).peek();
        if (pacVar2 != null && pacVar2.b == Long.MIN_VALUE) {
            k85 k85Var = (k85) this.d;
            Objects.requireNonNull(k85Var);
            ((pyc) this.e).f(new ng1(k85Var, (byte) 1), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    @Override
    public final synchronized void O0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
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
    public final void b(jd8 jd8Var) {
        pbc pbcVar;
        int i;
        pbc pbcVar2;
        SparseArray sparseArray;
        int i2;
        eg1 eg1Var;
        int i3;
        npc h0;
        int i4;
        int i5;
        pbc pbcVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        eg1 eg1Var2 = (eg1) this.c;
        kpc kpcVar = (kpc) this.f;
        SparseArray sparseArray3 = kpcVar.h;
        SparseBooleanArray sparseBooleanArray = kpcVar.i;
        rd rdVar = kpcVar.f;
        List list = kpcVar.c;
        byte b = kpcVar.a;
        if (jd8Var.A() == 2) {
            if (b != 1 && b != 2 && kpcVar.n != 1) {
                pbcVar = new pbc(((pbc) list.get(0)).d());
                list.add(pbcVar);
            } else {
                pbcVar = (pbc) list.get(0);
            }
            if ((jd8Var.A() & 128) != 0) {
                jd8Var.O(1);
                int H = jd8Var.H();
                jd8Var.O(3);
                jd8Var.k(0, 2, eg1Var2.b);
                eg1Var2.l(0);
                eg1Var2.n(3);
                kpcVar.t = eg1Var2.f(13);
                jd8Var.k(0, 2, eg1Var2.b);
                eg1Var2.l(0);
                eg1Var2.n(4);
                jd8Var.O(eg1Var2.f(12));
                if (b == 2 && kpcVar.r == null) {
                    npc h02 = rdVar.h0(21, new sd9(21, null, 0, null, ovc.b));
                    kpcVar.r = h02;
                    if (h02 != null) {
                        h02.c(pbcVar, kpcVar.m, new mpc(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = jd8Var.a();
                while (a > 0) {
                    jd8Var.k(0, 5, eg1Var2.b);
                    eg1Var2.l(0);
                    int f = eg1Var2.f(8);
                    eg1Var2.n(3);
                    int f2 = eg1Var2.f(13);
                    eg1Var2.n(4);
                    int f3 = eg1Var2.f(12);
                    int i6 = jd8Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (jd8Var.b < i7) {
                            int A = jd8Var.A();
                            eg1Var = eg1Var2;
                            int A2 = jd8Var.b + jd8Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = jd8Var.C();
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
                                pbcVar3 = pbcVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                pbcVar3 = pbcVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                pbcVar3 = pbcVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = jd8Var.A();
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
                                    str = jd8Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = jd8Var.A();
                                    i5 = H;
                                    pbcVar3 = pbcVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (jd8Var.b < A2) {
                                        String trim = jd8Var.y(3, StandardCharsets.UTF_8).trim();
                                        jd8Var.A();
                                        pbc pbcVar4 = pbcVar;
                                        byte[] bArr = new byte[4];
                                        jd8Var.k(0, 4, bArr);
                                        arrayList2.add(new lpc(trim, bArr));
                                        pbcVar = pbcVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    pbcVar3 = pbcVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    pbcVar3 = pbcVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                pbcVar3 = pbcVar;
                            }
                            jd8Var.O(i4 - jd8Var.b);
                            pbcVar = pbcVar3;
                            eg1Var2 = eg1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            eg1Var = eg1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    pbc pbcVar5 = pbcVar;
                    jd8Var.N(i7);
                    sd9 sd9Var = new sd9(i8, str, i9, arrayList, Arrays.copyOfRange(jd8Var.a, i6, i7));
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
                            h0 = kpcVar.r;
                        } else {
                            h0 = rdVar.h0(f, sd9Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, h0);
                        }
                    }
                    a = i12;
                    pbcVar = pbcVar5;
                    eg1Var2 = eg1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                pbc pbcVar6 = pbcVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    kpcVar.j.put(valueAt, true);
                    npc npcVar = (npc) sparseArray2.valueAt(i14);
                    if (npcVar != null) {
                        if (npcVar != kpcVar.r) {
                            i2 = i13;
                            pbcVar2 = pbcVar6;
                            npcVar.c(pbcVar2, kpcVar.m, new mpc(i2, keyAt, 8192));
                        } else {
                            pbcVar2 = pbcVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, npcVar);
                    } else {
                        pbcVar2 = pbcVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    pbcVar6 = pbcVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!kpcVar.o) {
                        kpcVar.m.E0();
                        kpcVar.n = 0;
                        kpcVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = kpcVar.n - 1;
                }
                kpcVar.n = i;
                if (i == 0) {
                    kpcVar.m.E0();
                    kpcVar.o = true;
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
        int g = cvb.g(str2, '\"', i, 4);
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
                                        c = fm1.a[charAt2];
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
                    A(c);
                    throw null;
                }
                i = i2;
            }
            this.b = -1;
            A(c);
            throw null;
        }
        A(c);
        throw null;
    }

    public final long i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw6.i():long");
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
        int y = y();
        if (y < str2.length() && y != -1) {
            byte a = kbe.a(str2.charAt(y));
            if (a == 1) {
                return j();
            }
            if (a == 0) {
                boolean z = false;
                while (kbe.a(str2.charAt(y)) == 0) {
                    y++;
                    if (y >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, y);
                        int u = u(y);
                        if (u == -1) {
                            this.b = y;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        y = u;
                        z = true;
                    }
                }
                int i = this.b;
                if (!z) {
                    str = str2.subSequence(i, y).toString();
                } else {
                    sb.append((CharSequence) str2, i, y);
                    String sb3 = sb.toString();
                    sb.setLength(0);
                    str = sb3;
                }
                this.b = y;
                return str;
            }
            m(this, "Expected beginning of the string, but got " + str2.charAt(y), 0, 6);
            throw null;
        }
        m(this, "EOF", y, 4);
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
        StringBuilder l = y40.l(str, " at path: ");
        l.append(((lq) this.c).n());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) edf.b(i, str3));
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
        m(this, y40.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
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
        r98 r98Var;
        int i4 = i;
        while (true) {
            if (i4 >= 0) {
                int i5 = i - i4;
                j = r98.e(i4, i2 >> i5, i3 >> i5);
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
            r98Var = (r98) ((LruCache) this.f).get(Long.valueOf(j));
            if (r98Var == null) {
                r98Var = new r98(((xw6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), r98Var);
                }
            }
        }
        return r98Var.a(i, i2, i3);
    }

    public final boolean q(sw6 sw6Var, int i) {
        if (Objects.equals(((oq9[]) this.c)[i], ((oq9[]) sw6Var.c)[i]) && Objects.equals(((id4[]) this.d)[i], ((id4[]) sw6Var.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean r(int i) {
        if (((oq9[]) this.c)[i] != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((zs7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((ma4) this.d);
                sb.append("\n version: ");
                sb.append((jxc) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((t01) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((t01) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 5:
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

    public final synchronized void v(final l85 l85Var, final long j) {
        if (this.b > 0) {
            ((pyc) this.e).f(new oyc() {
                @Override
                public final void run() {
                    sw6 sw6Var = sw6.this;
                    ((k85) sw6Var.d).c((e85) sw6Var.c, l85Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new pac(l85Var, j));
        }
    }

    public final void w(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void x() {
        if (!((ArrayDeque) this.f).isEmpty()) {
            ((ArrayDeque) this.f).add(new pac(l85.e, Long.MIN_VALUE));
        } else {
            k85 k85Var = (k85) this.d;
            Objects.requireNonNull(k85Var);
            ((pyc) this.e).f(new ng1(k85Var, (byte) 1), true);
        }
    }

    public final int y() {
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

    public final boolean z() {
        int y = y();
        String str = (String) this.f;
        if (y >= str.length() || y == -1 || str.charAt(y) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    @Override
    public final void g0(l85 l85Var) {
    }

    @Override
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
    }

    public sw6() {
        this.a = (byte) 4;
    }

    public sw6(int i) {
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

    public sw6(e85 e85Var, k85 k85Var, pyc pycVar) {
        this.a = (byte) 3;
        this.c = e85Var;
        this.d = k85Var;
        this.e = pycVar;
        this.f = new ArrayDeque();
    }

    public sw6(oq9[] oq9VarArr, id4[] id4VarArr, ykc ykcVar, u25 u25Var) {
        this.a = (byte) 1;
        nif.f(oq9VarArr.length == id4VarArr.length);
        this.c = oq9VarArr;
        this.d = (id4[]) id4VarArr.clone();
        this.e = ykcVar;
        this.f = u25Var;
        this.b = oq9VarArr.length;
    }

    public sw6(String str) {
        this.a = (byte) 5;
        str.getClass();
        lq lqVar = new lq((byte) 7, false);
        lqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        lqVar.d = iArr;
        lqVar.b = -1;
        this.c = lqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public sw6(kpc kpcVar, int i) {
        this.a = (byte) 7;
        this.f = kpcVar;
        this.c = new eg1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public sw6(z0c z0cVar, x0c[] x0cVarArr) {
        this.a = (byte) 6;
        this.f = z0cVar;
        int length = x0cVarArr.length;
        this.c = new x0c[length];
        this.b = length - 1;
        int e = z0cVar.e() + 1;
        x0c[][] x0cVarArr2 = new x0c[e];
        int[] iArr = new int[e];
        for (x0c x0cVar : x0cVarArr) {
            int i = x0cVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            x0cVarArr2[i2] = new x0c[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (x0c x0cVar2 : x0cVarArr) {
            int i3 = x0cVar2.a.a;
            x0c[] x0cVarArr3 = x0cVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            x0cVarArr3[i4] = x0cVar2;
        }
        this.d = x0cVarArr2;
        this.e = new int[((z0c) this.f).e() + 1];
    }
}
