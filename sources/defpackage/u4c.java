package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class u4c implements w0a {
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public u4c(elb elbVar, clb[] clbVarArr) {
        this.a = (byte) 4;
        this.f = elbVar;
        int length = clbVarArr.length;
        this.c = new clb[length];
        this.b = length - 1;
        int e = elbVar.e() + 1;
        clb[][] clbVarArr2 = new clb[e];
        int[] iArr = new int[e];
        for (clb clbVar : clbVarArr) {
            int i = clbVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            clbVarArr2[i2] = new clb[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (clb clbVar2 : clbVarArr) {
            int i3 = clbVar2.a.a;
            clb[] clbVarArr3 = clbVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            clbVarArr3[i4] = clbVar2;
        }
        this.d = clbVarArr2;
        this.e = new int[((elb) this.f).e() + 1];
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

    public static void m(u4c u4cVar, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = u4cVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        u4cVar.l(i, str, str2);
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
    public final void b(b08 b08Var) {
        kvb kvbVar;
        int i;
        kvb kvbVar2;
        SparseArray sparseArray;
        int i2;
        be1 be1Var;
        int i3;
        c9c c0;
        int i4;
        int i5;
        kvb kvbVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        be1 be1Var2 = (be1) this.c;
        z8c z8cVar = (z8c) this.f;
        SparseArray sparseArray3 = z8cVar.h;
        SparseBooleanArray sparseBooleanArray = z8cVar.i;
        dd ddVar = z8cVar.f;
        List list = z8cVar.c;
        byte b = z8cVar.a;
        if (b08Var.A() == 2) {
            if (b != 1 && b != 2 && z8cVar.n != 1) {
                kvbVar = new kvb(((kvb) list.get(0)).d());
                list.add(kvbVar);
            } else {
                kvbVar = (kvb) list.get(0);
            }
            if ((b08Var.A() & 128) != 0) {
                b08Var.O(1);
                int H = b08Var.H();
                b08Var.O(3);
                b08Var.k(0, 2, be1Var2.b);
                be1Var2.l(0);
                be1Var2.n(3);
                z8cVar.t = be1Var2.f(13);
                b08Var.k(0, 2, be1Var2.b);
                be1Var2.l(0);
                be1Var2.n(4);
                b08Var.O(be1Var2.f(12));
                if (b == 2 && z8cVar.r == null) {
                    c9c c02 = ddVar.c0(21, new zz8(21, null, 0, null, xec.b));
                    z8cVar.r = c02;
                    if (c02 != null) {
                        c02.c(kvbVar, z8cVar.m, new b9c(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = b08Var.a();
                while (a > 0) {
                    b08Var.k(0, 5, be1Var2.b);
                    be1Var2.l(0);
                    int f = be1Var2.f(8);
                    be1Var2.n(3);
                    int f2 = be1Var2.f(13);
                    be1Var2.n(4);
                    int f3 = be1Var2.f(12);
                    int i6 = b08Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (b08Var.b < i7) {
                            int A = b08Var.A();
                            be1Var = be1Var2;
                            int A2 = b08Var.b + b08Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = b08Var.C();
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
                                kvbVar3 = kvbVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                kvbVar3 = kvbVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                kvbVar3 = kvbVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = b08Var.A();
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
                                    str = b08Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = b08Var.A();
                                    i5 = H;
                                    kvbVar3 = kvbVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (b08Var.b < A2) {
                                        String trim = b08Var.y(3, StandardCharsets.UTF_8).trim();
                                        b08Var.A();
                                        kvb kvbVar4 = kvbVar;
                                        byte[] bArr = new byte[4];
                                        b08Var.k(0, 4, bArr);
                                        arrayList2.add(new a9c(trim, bArr));
                                        kvbVar = kvbVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    kvbVar3 = kvbVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    kvbVar3 = kvbVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                kvbVar3 = kvbVar;
                            }
                            b08Var.O(i4 - b08Var.b);
                            kvbVar = kvbVar3;
                            be1Var2 = be1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            be1Var = be1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    kvb kvbVar5 = kvbVar;
                    b08Var.N(i7);
                    zz8 zz8Var = new zz8(i8, str, i9, arrayList, Arrays.copyOfRange(b08Var.a, i6, i7));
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
                            c0 = z8cVar.r;
                        } else {
                            c0 = ddVar.c0(f, zz8Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, c0);
                        }
                    }
                    a = i12;
                    kvbVar = kvbVar5;
                    be1Var2 = be1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                kvb kvbVar6 = kvbVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    z8cVar.j.put(valueAt, true);
                    c9c c9cVar = (c9c) sparseArray2.valueAt(i14);
                    if (c9cVar != null) {
                        if (c9cVar != z8cVar.r) {
                            i2 = i13;
                            kvbVar2 = kvbVar6;
                            c9cVar.c(kvbVar2, z8cVar.m, new b9c(i2, keyAt, 8192));
                        } else {
                            kvbVar2 = kvbVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, c9cVar);
                    } else {
                        kvbVar2 = kvbVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    kvbVar6 = kvbVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!z8cVar.o) {
                        z8cVar.m.D();
                        z8cVar.n = 0;
                        z8cVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = z8cVar.n - 1;
                }
                z8cVar.n = i;
                if (i == 0) {
                    z8cVar.m.D();
                    z8cVar.o = true;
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
        int g = ufb.g(str2, '\"', i, 4);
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
                                        c = zj1.a[charAt2];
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4c.i():long");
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
            byte a = isd.a(str2.charAt(t));
            if (a == 1) {
                return j();
            }
            if (a == 0) {
                boolean z = false;
                while (isd.a(str2.charAt(t)) == 0) {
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
        StringBuilder l = b00.l(str, " at path: ");
        l.append(((kp) this.c).m());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) ete.b(i, str3));
        if (i >= 0) {
            str4 = a2f.d("Unexpected JSON token at offset ", i, ": ", str4);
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
        m(this, b00.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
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

    public final boolean p(u4c u4cVar, int i) {
        if (Objects.equals(((yc9[]) this.c)[i], ((yc9[]) u4cVar.c)[i]) && Objects.equals(((n74[]) this.d)[i], ((n74[]) u4cVar.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean q(int i) {
        if (((yc9[]) this.c)[i] != null) {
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
                sb.append((xh7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((a54) this.d);
                sb.append("\n version: ");
                sb.append((ogc) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((sj0) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((sj0) this.f);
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
                if (us5.a(k, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(isd.a(c), true);
        throw null;
    }

    public final void w(int i) {
        clb[] clbVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (clb clbVar : ((clb[][]) this.d)[i]) {
            w(clbVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((clb[]) this.c)[i2] = clbVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final void c(kvb kvbVar, p84 p84Var, b9c b9cVar) {
    }

    public u4c(int i) {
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

    public u4c(yc9[] yc9VarArr, n74[] n74VarArr, w4c w4cVar, ko koVar) {
        this.a = (byte) 0;
        yye.f(yc9VarArr.length == n74VarArr.length);
        this.c = yc9VarArr;
        this.d = (n74[]) n74VarArr.clone();
        this.e = w4cVar;
        this.f = koVar;
        this.b = yc9VarArr.length;
    }

    public u4c(String str) {
        this.a = (byte) 3;
        str.getClass();
        kp kpVar = new kp((byte) 6, false);
        kpVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        kpVar.d = iArr;
        kpVar.b = -1;
        this.c = kpVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public u4c(z8c z8cVar, int i) {
        this.a = (byte) 5;
        this.f = z8cVar;
        this.c = new be1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public u4c() {
        this.a = (byte) 2;
    }
}
