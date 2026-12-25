package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class rlc implements p95, rfa {
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rlc(u1c u1cVar, s1c[] s1cVarArr) {
        this.a = (byte) 5;
        this.f = u1cVar;
        int length = s1cVarArr.length;
        this.c = new s1c[length];
        this.b = length - 1;
        int e = u1cVar.e() + 1;
        s1c[][] s1cVarArr2 = new s1c[e];
        int[] iArr = new int[e];
        for (s1c s1cVar : s1cVarArr) {
            int i = s1cVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            s1cVarArr2[i2] = new s1c[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (s1c s1cVar2 : s1cVarArr) {
            int i3 = s1cVar2.a.a;
            s1c[] s1cVarArr3 = s1cVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            s1cVarArr3[i4] = s1cVar2;
        }
        this.d = s1cVarArr2;
        this.e = new int[((u1c) this.f).e() + 1];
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

    public static void m(rlc rlcVar, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = rlcVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        rlcVar.l(i, str, str2);
        throw null;
    }

    @Override
    public final synchronized void J() {
        gbc gbcVar = (gbc) ((ArrayDeque) this.f).poll();
        if (gbcVar == null) {
            this.b++;
            return;
        }
        ((ozc) this.e).f(new ih1(this, gbcVar, (byte) 4), true);
        gbc gbcVar2 = (gbc) ((ArrayDeque) this.f).peek();
        if (gbcVar2 != null && gbcVar2.b == Long.MIN_VALUE) {
            r95 r95Var = (r95) this.d;
            Objects.requireNonNull(r95Var);
            ((ozc) this.e).f(new jh1(r95Var, (byte) 1), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    @Override
    public final synchronized void T0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    @Override
    public final void a(yd8 yd8Var) {
        kcc kccVar;
        int i;
        kcc kccVar2;
        SparseArray sparseArray;
        int i2;
        bh1 bh1Var;
        int i3;
        jqc h0;
        int i4;
        int i5;
        kcc kccVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        bh1 bh1Var2 = (bh1) this.c;
        gqc gqcVar = (gqc) this.f;
        SparseArray sparseArray3 = gqcVar.h;
        SparseBooleanArray sparseBooleanArray = gqcVar.i;
        re reVar = gqcVar.f;
        List list = gqcVar.c;
        byte b = gqcVar.a;
        if (yd8Var.A() == 2) {
            if (b != 1 && b != 2 && gqcVar.n != 1) {
                kccVar = new kcc(((kcc) list.get(0)).d());
                list.add(kccVar);
            } else {
                kccVar = (kcc) list.get(0);
            }
            if ((yd8Var.A() & 128) != 0) {
                yd8Var.O(1);
                int H = yd8Var.H();
                yd8Var.O(3);
                yd8Var.k(0, 2, bh1Var2.b);
                bh1Var2.l(0);
                bh1Var2.n(3);
                gqcVar.t = bh1Var2.f(13);
                yd8Var.k(0, 2, bh1Var2.b);
                bh1Var2.l(0);
                bh1Var2.n(4);
                yd8Var.O(bh1Var2.f(12));
                if (b == 2 && gqcVar.r == null) {
                    jqc h02 = reVar.h0(21, new le9(21, null, 0, null, swc.b));
                    gqcVar.r = h02;
                    if (h02 != null) {
                        h02.b(kccVar, gqcVar.m, new iqc(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = yd8Var.a();
                while (a > 0) {
                    yd8Var.k(0, 5, bh1Var2.b);
                    bh1Var2.l(0);
                    int f = bh1Var2.f(8);
                    bh1Var2.n(3);
                    int f2 = bh1Var2.f(13);
                    bh1Var2.n(4);
                    int f3 = bh1Var2.f(12);
                    int i6 = yd8Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (yd8Var.b < i7) {
                            int A = yd8Var.A();
                            bh1Var = bh1Var2;
                            int A2 = yd8Var.b + yd8Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = yd8Var.C();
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
                                kccVar3 = kccVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                kccVar3 = kccVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                kccVar3 = kccVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = yd8Var.A();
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
                                    str = yd8Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = yd8Var.A();
                                    i5 = H;
                                    kccVar3 = kccVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (yd8Var.b < A2) {
                                        String trim = yd8Var.y(3, StandardCharsets.UTF_8).trim();
                                        yd8Var.A();
                                        kcc kccVar4 = kccVar;
                                        byte[] bArr = new byte[4];
                                        yd8Var.k(0, 4, bArr);
                                        arrayList2.add(new hqc(trim, bArr));
                                        kccVar = kccVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    kccVar3 = kccVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    kccVar3 = kccVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                kccVar3 = kccVar;
                            }
                            yd8Var.O(i4 - yd8Var.b);
                            kccVar = kccVar3;
                            bh1Var2 = bh1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            bh1Var = bh1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    kcc kccVar5 = kccVar;
                    yd8Var.N(i7);
                    le9 le9Var = new le9(i8, str, i9, arrayList, Arrays.copyOfRange(yd8Var.a, i6, i7));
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
                            h0 = gqcVar.r;
                        } else {
                            h0 = reVar.h0(f, le9Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, h0);
                        }
                    }
                    a = i12;
                    kccVar = kccVar5;
                    bh1Var2 = bh1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                kcc kccVar6 = kccVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    gqcVar.j.put(valueAt, true);
                    jqc jqcVar = (jqc) sparseArray2.valueAt(i14);
                    if (jqcVar != null) {
                        if (jqcVar != gqcVar.r) {
                            i2 = i13;
                            kccVar2 = kccVar6;
                            jqcVar.b(kccVar2, gqcVar.m, new iqc(i2, keyAt, 8192));
                        } else {
                            kccVar2 = kccVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, jqcVar);
                    } else {
                        kccVar2 = kccVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    kccVar6 = kccVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!gqcVar.o) {
                        gqcVar.m.Z();
                        gqcVar.n = 0;
                        gqcVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = gqcVar.n - 1;
                }
                gqcVar.n = i;
                if (i == 0) {
                    gqcVar.m.Z();
                    gqcVar.o = true;
                }
            }
        }
    }

    public final int c(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 >= charSequence.length()) {
            this.b = i;
            if (i2 < charSequence.length()) {
                return c(this.b, charSequence);
            }
            m(this, "Unexpected EOF during unicode escape", 0, 6);
            throw null;
        }
        ((StringBuilder) this.e).append((char) (o(i + 3, charSequence) + (o(i, charSequence) << 12) + (o(i + 1, charSequence) << 8) + (o(i + 2, charSequence) << 4)));
        return i2;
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
        int g = fwb.g(str2, '\"', i, 4);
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
                                    i4 = c(i4, str2);
                                } else {
                                    if (charAt2 < 'u') {
                                        c = bn1.a[charAt2];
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
                    x(c);
                    throw null;
                }
                i = i2;
            }
            this.b = -1;
            x(c);
            throw null;
        }
        x(c);
        throw null;
    }

    public final long i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlc.i():long");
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
        int v = v();
        if (v < str2.length() && v != -1) {
            byte a = wce.a(str2.charAt(v));
            if (a == 1) {
                return j();
            }
            if (a == 0) {
                boolean z = false;
                while (wce.a(str2.charAt(v)) == 0) {
                    v++;
                    if (v >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, v);
                        int r = r(v);
                        if (r == -1) {
                            this.b = v;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        v = r;
                        z = true;
                    }
                }
                int i = this.b;
                if (!z) {
                    str = str2.subSequence(i, v).toString();
                } else {
                    sb.append((CharSequence) str2, i, v);
                    String sb3 = sb.toString();
                    sb.setLength(0);
                    str = sb3;
                }
                this.b = v;
                return str;
            }
            m(this, "Expected beginning of the string, but got " + str2.charAt(v), 0, 6);
            throw null;
        }
        m(this, "EOF", v, 4);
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
        StringBuilder l = y50.l(str, " at path: ");
        l.append(((lr) this.c).n());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) pef.b(i, str3));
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
        m(this, y50.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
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

    public final boolean p(rlc rlcVar, int i) {
        if (Objects.equals(((gr9[]) this.c)[i], ((gr9[]) rlcVar.c)[i]) && Objects.equals(((le4[]) this.d)[i], ((le4[]) rlcVar.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean q(int i) {
        if (((gr9[]) this.c)[i] != null) {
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

    public final synchronized void s(final s95 s95Var, final long j) {
        if (this.b > 0) {
            ((ozc) this.e).f(new nzc() {
                @Override
                public final void run() {
                    rlc rlcVar = rlc.this;
                    ((r95) rlcVar.d).c((l95) rlcVar.c, s95Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new gbc(s95Var, j));
        }
    }

    public final void t(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((xt7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((rb4) this.d);
                sb.append("\n version: ");
                sb.append((kyc) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((nm0) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((nm0) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 4:
                return "JsonReader(source='" + ((Object) ((String) this.f)) + "', currentPosition=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public final synchronized void u() {
        if (!((ArrayDeque) this.f).isEmpty()) {
            ((ArrayDeque) this.f).add(new gbc(s95.e, Long.MIN_VALUE));
        } else {
            r95 r95Var = (r95) this.d;
            Objects.requireNonNull(r95Var);
            ((ozc) this.e).f(new jh1(r95Var, (byte) 1), true);
        }
    }

    public final int v() {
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

    public final boolean w() {
        int v = v();
        String str = (String) this.f;
        if (v >= str.length() || v == -1 || str.charAt(v) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void x(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String k = k();
                this.b = i;
                if (n46.a(k, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(wce.a(c), true);
        throw null;
    }

    public final void y(int i) {
        s1c[] s1cVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (s1c s1cVar : ((s1c[][]) this.d)[i]) {
            y(s1cVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((s1c[]) this.c)[i2] = s1cVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final void Y(s95 s95Var) {
    }

    @Override
    public final void b(kcc kccVar, tf4 tf4Var, iqc iqcVar) {
    }

    public rlc(int i) {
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

    public rlc(l95 l95Var, r95 r95Var, ozc ozcVar) {
        this.a = (byte) 2;
        this.c = l95Var;
        this.d = r95Var;
        this.e = ozcVar;
        this.f = new ArrayDeque();
    }

    public rlc(gr9[] gr9VarArr, le4[] le4VarArr, tlc tlcVar, w35 w35Var) {
        this.a = (byte) 0;
        tjf.f(gr9VarArr.length == le4VarArr.length);
        this.c = gr9VarArr;
        this.d = (le4[]) le4VarArr.clone();
        this.e = tlcVar;
        this.f = w35Var;
        this.b = gr9VarArr.length;
    }

    public rlc(String str) {
        this.a = (byte) 4;
        str.getClass();
        lr lrVar = new lr((byte) 7, false);
        lrVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        lrVar.d = iArr;
        lrVar.b = -1;
        this.c = lrVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public rlc(gqc gqcVar, int i) {
        this.a = (byte) 6;
        this.f = gqcVar;
        this.c = new bh1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public rlc() {
        this.a = (byte) 3;
    }
}
