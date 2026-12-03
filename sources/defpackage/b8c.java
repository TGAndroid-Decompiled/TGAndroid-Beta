package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class b8c implements w3a {
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public b8c(mob mobVar, kob[] kobVarArr) {
        this.a = (byte) 4;
        this.f = mobVar;
        int length = kobVarArr.length;
        this.c = new kob[length];
        this.b = length - 1;
        int e = mobVar.e() + 1;
        kob[][] kobVarArr2 = new kob[e];
        int[] iArr = new int[e];
        for (kob kobVar : kobVarArr) {
            int i = kobVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            kobVarArr2[i2] = new kob[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (kob kobVar2 : kobVarArr) {
            int i3 = kobVar2.a.a;
            kob[] kobVarArr3 = kobVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            kobVarArr3[i4] = kobVar2;
        }
        this.d = kobVarArr2;
        this.e = new int[((mob) this.f).e() + 1];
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

    public static void m(b8c b8cVar, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = b8cVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        b8cVar.l(i, str, str2);
        throw null;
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
    public final void b(d38 d38Var) {
        ryb rybVar;
        int i;
        ryb rybVar2;
        SparseArray sparseArray;
        int i2;
        af1 af1Var;
        int i3;
        kcc c0;
        int i4;
        int i5;
        ryb rybVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        af1 af1Var2 = (af1) this.c;
        hcc hccVar = (hcc) this.f;
        SparseArray sparseArray3 = hccVar.h;
        SparseBooleanArray sparseBooleanArray = hccVar.i;
        md mdVar = hccVar.f;
        List list = hccVar.c;
        byte b = hccVar.a;
        if (d38Var.A() == 2) {
            if (b != 1 && b != 2 && hccVar.n != 1) {
                rybVar = new ryb(((ryb) list.get(0)).d());
                list.add(rybVar);
            } else {
                rybVar = (ryb) list.get(0);
            }
            if ((d38Var.A() & 128) != 0) {
                d38Var.O(1);
                int H = d38Var.H();
                d38Var.O(3);
                d38Var.k(0, 2, af1Var2.b);
                af1Var2.l(0);
                af1Var2.n(3);
                hccVar.t = af1Var2.f(13);
                d38Var.k(0, 2, af1Var2.b);
                af1Var2.l(0);
                af1Var2.n(4);
                d38Var.O(af1Var2.f(12));
                if (b == 2 && hccVar.r == null) {
                    kcc c02 = mdVar.c0(21, new d39(21, null, 0, null, hic.b));
                    hccVar.r = c02;
                    if (c02 != null) {
                        c02.c(rybVar, hccVar.m, new jcc(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = d38Var.a();
                while (a > 0) {
                    d38Var.k(0, 5, af1Var2.b);
                    af1Var2.l(0);
                    int f = af1Var2.f(8);
                    af1Var2.n(3);
                    int f2 = af1Var2.f(13);
                    af1Var2.n(4);
                    int f3 = af1Var2.f(12);
                    int i6 = d38Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (d38Var.b < i7) {
                            int A = d38Var.A();
                            af1Var = af1Var2;
                            int A2 = d38Var.b + d38Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = d38Var.C();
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
                                rybVar3 = rybVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                rybVar3 = rybVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                rybVar3 = rybVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = d38Var.A();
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
                                    str = d38Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = d38Var.A();
                                    i5 = H;
                                    rybVar3 = rybVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (d38Var.b < A2) {
                                        String trim = d38Var.y(3, StandardCharsets.UTF_8).trim();
                                        d38Var.A();
                                        ryb rybVar4 = rybVar;
                                        byte[] bArr = new byte[4];
                                        d38Var.k(0, 4, bArr);
                                        arrayList2.add(new icc(trim, bArr));
                                        rybVar = rybVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    rybVar3 = rybVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    rybVar3 = rybVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                rybVar3 = rybVar;
                            }
                            d38Var.O(i4 - d38Var.b);
                            rybVar = rybVar3;
                            af1Var2 = af1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            af1Var = af1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    ryb rybVar5 = rybVar;
                    d38Var.N(i7);
                    d39 d39Var = new d39(i8, str, i9, arrayList, Arrays.copyOfRange(d38Var.a, i6, i7));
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
                            c0 = hccVar.r;
                        } else {
                            c0 = mdVar.c0(f, d39Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, c0);
                        }
                    }
                    a = i12;
                    rybVar = rybVar5;
                    af1Var2 = af1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                ryb rybVar6 = rybVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    hccVar.j.put(valueAt, true);
                    kcc kccVar = (kcc) sparseArray2.valueAt(i14);
                    if (kccVar != null) {
                        if (kccVar != hccVar.r) {
                            i2 = i13;
                            rybVar2 = rybVar6;
                            kccVar.c(rybVar2, hccVar.m, new jcc(i2, keyAt, 8192));
                        } else {
                            rybVar2 = rybVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, kccVar);
                    } else {
                        rybVar2 = rybVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    rybVar6 = rybVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!hccVar.o) {
                        hccVar.m.B();
                        hccVar.n = 0;
                        hccVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = hccVar.n - 1;
                }
                hccVar.n = i;
                if (i == 0) {
                    hccVar.m.B();
                    hccVar.o = true;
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
        int g = ajb.g(str2, '\"', i, 4);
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
                            int r = r(i2 + 1);
                            if (r != -1) {
                                int i4 = r + 1;
                                char charAt2 = str2.charAt(r);
                                if (charAt2 == 'u') {
                                    i4 = a(i4, str2);
                                } else {
                                    if (charAt2 < 'u') {
                                        c = zk1.a[charAt2];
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
                                i3 = r(i4);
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
                                i3 = r(i2);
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
                    v(c);
                    throw null;
                }
                i = i2;
            }
            this.b = -1;
            v(c);
            throw null;
        }
        v(c);
        throw null;
    }

    public final long i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b8c.i():long");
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
        int t = t();
        if (t < str2.length() && t != -1) {
            byte a = owd.a(str2.charAt(t));
            if (a == 1) {
                return j();
            }
            if (a == 0) {
                boolean z = false;
                while (owd.a(str2.charAt(t)) == 0) {
                    t++;
                    if (t >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, t);
                        int r = r(t);
                        if (r == -1) {
                            this.b = t;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        t = r;
                        z = true;
                    }
                }
                int i = this.b;
                if (!z) {
                    str = str2.subSequence(i, t).toString();
                } else {
                    sb.append((CharSequence) str2, i, t);
                    String sb3 = sb.toString();
                    sb.setLength(0);
                    str = sb3;
                }
                this.b = t;
                return str;
            }
            m(this, "Expected beginning of the string, but got " + str2.charAt(t), 0, 6);
            throw null;
        }
        m(this, "EOF", t, 4);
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
        StringBuilder l = a10.l(str, " at path: ");
        l.append(((xp) this.c).m());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) hxe.b(i, str3));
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
        m(this, a10.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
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

    public final boolean p(b8c b8cVar, int i) {
        if (Objects.equals(((ag9[]) this.c)[i], ((ag9[]) b8cVar.c)[i]) && Objects.equals(((g94[]) this.d)[i], ((g94[]) b8cVar.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean q(int i) {
        if (((ag9[]) this.c)[i] != null) {
            return true;
        }
        return false;
    }

    public final int r(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final void s(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final int t() {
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

    public final String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((vk7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((u64) this.d);
                sb.append("\n version: ");
                sb.append((yjc) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((rk0) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((rk0) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 3:
                return "JsonReader(source='" + ((Object) ((String) this.f)) + "', currentPosition=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public final boolean u() {
        int t = t();
        String str = (String) this.f;
        if (t >= str.length() || t == -1 || str.charAt(t) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void v(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String k = k();
                this.b = i;
                if (qv5.a(k, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(owd.a(c), true);
        throw null;
    }

    public final void w(int i) {
        kob[] kobVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (kob kobVar : ((kob[][]) this.d)[i]) {
            w(kobVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((kob[]) this.c)[i2] = kobVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final void c(ryb rybVar, ha4 ha4Var, jcc jccVar) {
    }

    public b8c(int i) {
        this.a = (byte) 1;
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

    public b8c(ag9[] ag9VarArr, g94[] g94VarArr, d8c d8cVar, kx4 kx4Var) {
        this.a = (byte) 0;
        v2f.f(ag9VarArr.length == g94VarArr.length);
        this.c = ag9VarArr;
        this.d = (g94[]) g94VarArr.clone();
        this.e = d8cVar;
        this.f = kx4Var;
        this.b = ag9VarArr.length;
    }

    public b8c(String str) {
        this.a = (byte) 3;
        str.getClass();
        xp xpVar = new xp((byte) 6, false);
        xpVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        xpVar.d = iArr;
        xpVar.b = -1;
        this.c = xpVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public b8c(hcc hccVar, int i) {
        this.a = (byte) 5;
        this.f = hccVar;
        this.c = new af1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public b8c() {
        this.a = (byte) 2;
    }
}
