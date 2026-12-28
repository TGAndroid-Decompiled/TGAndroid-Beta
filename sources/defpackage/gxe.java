package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.support.LongSparseLongArray;
public final class gxe implements j55, o6a {
    public static final gxe[] h = new gxe[4];
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public gxe(int i, byte b) {
        this.a = b;
        switch (b) {
            case 2:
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
                return;
            default:
                this.c = new LongSparseLongArray();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new k6f(this);
                this.b = i;
                return;
        }
    }

    public static void b(float f, float f2, float f3, float f4, int i, float[] fArr) {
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

    public static void n(gxe gxeVar, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = gxeVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        gxeVar.m(i, str, str2);
        throw null;
    }

    @Override
    public final synchronized void C() {
        xme xmeVar = (xme) ((ArrayDeque) this.f).poll();
        if (xmeVar == null) {
            this.b++;
            return;
        }
        ((qaf) this.e).f(new vf1(this, xmeVar, (byte) 4), true);
        xme xmeVar2 = (xme) ((ArrayDeque) this.f).peek();
        if (xmeVar2 != null && xmeVar2.b == Long.MIN_VALUE) {
            l55 l55Var = (l55) this.d;
            Objects.requireNonNull(l55Var);
            ((qaf) this.e).f(new wf1(l55Var, (byte) 1), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    @Override
    public final synchronized void E0() {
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
            n(this, "Unexpected EOF during unicode escape", 0, 6);
            throw null;
        }
        ((StringBuilder) this.e).append((char) (p(i + 3, charSequence) + (p(i, charSequence) << 12) + (p(i + 1, charSequence) << 8) + (p(i + 2, charSequence) << 4)));
        return i2;
    }

    public final boolean c() {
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

    public final void d(kf9 kf9Var) {
        long j;
        n0d n0dVar;
        k6f k6fVar = (k6f) this.f;
        LongSparseLongArray longSparseLongArray = (LongSparseLongArray) this.c;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        for (int i = 0; i < kf9Var.getChildCount(); i++) {
            View childAt = kf9Var.getChildAt(i);
            if (childAt instanceof xi3) {
                j = ((xi3) childAt).getDialogId();
            } else if (childAt instanceof y5f) {
                j = ((y5f) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i3 = this.b;
            if (i2 > 0) {
                qzc b2 = gj7.w1(i3).b2(Long.valueOf(j));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (n0dVar = b2.status) != null && !(n0dVar instanceof o0d) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                tub O0 = gj7.w1(i3).O0(Long.valueOf(-j));
                if (pe2.T(O0) && !pe2.p0(O0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((ArrayList) this.e).addAll(arrayList);
            nm.r(k6fVar);
            nm.i3(k6fVar, 300L);
        }
    }

    @Override
    public final void e(z68 z68Var) {
        aoe aoeVar;
        int i;
        aoe aoeVar2;
        SparseArray sparseArray;
        int i2;
        of1 of1Var;
        int i3;
        p1f t;
        int i4;
        int i5;
        aoe aoeVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        of1 of1Var2 = (of1) this.c;
        m1f m1fVar = (m1f) this.f;
        SparseArray sparseArray3 = m1fVar.h;
        SparseBooleanArray sparseBooleanArray = m1fVar.i;
        ne neVar = m1fVar.f;
        List list = m1fVar.c;
        byte b = m1fVar.a;
        if (z68Var.A() == 2) {
            if (b != 1 && b != 2 && m1fVar.n != 1) {
                aoeVar = new aoe(((aoe) list.get(0)).d());
                list.add(aoeVar);
            } else {
                aoeVar = (aoe) list.get(0);
            }
            if ((z68Var.A() & 128) != 0) {
                z68Var.O(1);
                int H = z68Var.H();
                z68Var.O(3);
                z68Var.k(0, 2, of1Var2.b);
                of1Var2.l(0);
                of1Var2.n(3);
                m1fVar.t = of1Var2.f(13);
                z68Var.k(0, 2, of1Var2.b);
                of1Var2.l(0);
                of1Var2.n(4);
                z68Var.O(of1Var2.f(12));
                if (b == 2 && m1fVar.r == null) {
                    p1f t2 = neVar.t(21, new h69(21, null, 0, null, t7f.b));
                    m1fVar.r = t2;
                    if (t2 != null) {
                        t2.f(aoeVar, m1fVar.m, new o1f(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = z68Var.a();
                while (a > 0) {
                    z68Var.k(0, 5, of1Var2.b);
                    of1Var2.l(0);
                    int f = of1Var2.f(8);
                    of1Var2.n(3);
                    int f2 = of1Var2.f(13);
                    of1Var2.n(4);
                    int f3 = of1Var2.f(12);
                    int i6 = z68Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (z68Var.b < i7) {
                            int A = z68Var.A();
                            of1Var = of1Var2;
                            int A2 = z68Var.b + z68Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = z68Var.C();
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
                                aoeVar3 = aoeVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                aoeVar3 = aoeVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                aoeVar3 = aoeVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = z68Var.A();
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
                                    str = z68Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = z68Var.A();
                                    i5 = H;
                                    aoeVar3 = aoeVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (z68Var.b < A2) {
                                        String trim = z68Var.y(3, StandardCharsets.UTF_8).trim();
                                        z68Var.A();
                                        aoe aoeVar4 = aoeVar;
                                        byte[] bArr = new byte[4];
                                        z68Var.k(0, 4, bArr);
                                        arrayList2.add(new n1f(trim, bArr));
                                        aoeVar = aoeVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    aoeVar3 = aoeVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    aoeVar3 = aoeVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                aoeVar3 = aoeVar;
                            }
                            z68Var.O(i4 - z68Var.b);
                            aoeVar = aoeVar3;
                            of1Var2 = of1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            of1Var = of1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    aoe aoeVar5 = aoeVar;
                    z68Var.N(i7);
                    h69 h69Var = new h69(i8, str, i9, arrayList, Arrays.copyOfRange(z68Var.a, i6, i7));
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
                            t = m1fVar.r;
                        } else {
                            t = neVar.t(f, h69Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, t);
                        }
                    }
                    a = i12;
                    aoeVar = aoeVar5;
                    of1Var2 = of1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                aoe aoeVar6 = aoeVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    m1fVar.j.put(valueAt, true);
                    p1f p1fVar = (p1f) sparseArray2.valueAt(i14);
                    if (p1fVar != null) {
                        if (p1fVar != m1fVar.r) {
                            i2 = i13;
                            aoeVar2 = aoeVar6;
                            p1fVar.f(aoeVar2, m1fVar.m, new o1f(i2, keyAt, 8192));
                        } else {
                            aoeVar2 = aoeVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, p1fVar);
                    } else {
                        aoeVar2 = aoeVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    aoeVar6 = aoeVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!m1fVar.o) {
                        m1fVar.m.n0();
                        m1fVar.n = 0;
                        m1fVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = m1fVar.n - 1;
                }
                m1fVar.n = i;
                if (i == 0) {
                    m1fVar.m.n0();
                    m1fVar.o = true;
                }
            }
        }
    }

    public final void g(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                    n(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, 6);
                    throw null;
                }
            }
            this.b = str.length() + i;
            return;
        }
        n(this, "Unexpected end of boolean literal", 0, 6);
        throw null;
    }

    public final String h() {
        String str;
        char c;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        i('\"');
        int i = this.b;
        int g = ilb.g(str2, '\"', i, 4);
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
                            int s = s(i2 + 1);
                            if (s != -1) {
                                int i4 = s + 1;
                                char charAt2 = str2.charAt(s);
                                if (charAt2 == 'u') {
                                    i4 = a(i4, str2);
                                } else {
                                    if (charAt2 < 'u') {
                                        c = ml1.a[charAt2];
                                    } else {
                                        c = 0;
                                    }
                                    if (c != 0) {
                                        sb.append(c);
                                    } else {
                                        n(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                        throw null;
                                    }
                                }
                                i3 = s(i4);
                                if (i3 == -1) {
                                    n(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                n(this, "Expected escape sequence to continue, got EOF", 0, 6);
                                throw null;
                            }
                        } else {
                            i2++;
                            if (i2 >= str2.length()) {
                                sb.append((CharSequence) str2, i3, i2);
                                i3 = s(i2);
                                if (i3 == -1) {
                                    n(this, "Unexpected EOF", i3, 4);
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
        l();
        o((byte) 1, false);
        throw null;
    }

    public final void i(char c) {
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

    public final long j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxe.j():long");
    }

    public final String k() {
        String str = (String) this.d;
        if (str != null) {
            str.getClass();
            this.d = null;
            return str;
        }
        return h();
    }

    public final String l() {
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
            byte a = xng.a(str2.charAt(w));
            if (a == 1) {
                return k();
            }
            if (a == 0) {
                boolean z = false;
                while (xng.a(str2.charAt(w)) == 0) {
                    w++;
                    if (w >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, w);
                        int s = s(w);
                        if (s == -1) {
                            this.b = w;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        w = s;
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
            n(this, "Expected beginning of the string, but got " + str2.charAt(w), 0, 6);
            throw null;
        }
        n(this, "EOF", w, 4);
        throw null;
    }

    public final void m(int i, String str, String str2) {
        String concat;
        String str3;
        str2.getClass();
        if (str2.length() == 0) {
            concat = "";
        } else {
            concat = "\n".concat(str2);
        }
        StringBuilder l = h50.l(str, " at path: ");
        l.append(((wq) this.c).m());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) uph.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new IllegalArgumentException(str4);
    }

    public final void o(byte b, boolean z) {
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
        n(this, h50.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
        throw null;
    }

    public final int p(int i, CharSequence charSequence) {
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
        n(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final boolean q(gxe gxeVar, int i) {
        if (Objects.equals(((vi9[]) this.c)[i], ((vi9[]) gxeVar.c)[i]) && Objects.equals(((ra4[]) this.d)[i], ((ra4[]) gxeVar.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean r(int i) {
        if (((vi9[]) this.c)[i] != null) {
            return true;
        }
        return false;
    }

    public final int s(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void t(final m55 m55Var, final long j) {
        if (this.b > 0) {
            ((qaf) this.e).f(new paf() {
                @Override
                public final void run() {
                    gxe gxeVar = gxe.this;
                    ((l55) gxeVar.d).c((f55) gxeVar.c, m55Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new xme(m55Var, j));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((en7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((x74) this.d);
                sb.append("\n version: ");
                sb.append((l9f) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((pl0) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((pl0) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 5:
                return "JsonReader(source='" + ((Object) ((String) this.f)) + "', currentPosition=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public final void u(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void v() {
        if (!((ArrayDeque) this.f).isEmpty()) {
            ((ArrayDeque) this.f).add(new xme(m55.e, Long.MIN_VALUE));
        } else {
            l55 l55Var = (l55) this.d;
            Objects.requireNonNull(l55Var);
            ((qaf) this.e).f(new wf1(l55Var, (byte) 1), true);
        }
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
                String l = l();
                this.b = i;
                if (uy5.a(l, "null")) {
                    m(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        o(xng.a(c), true);
        throw null;
    }

    public final void z(int i) {
        vde[] vdeVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (vde vdeVar : ((vde[][]) this.d)[i]) {
            z(vdeVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((vde[]) this.c)[i2] = vdeVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final void I(m55 m55Var) {
    }

    @Override
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
    }

    public gxe() {
        this.a = (byte) 4;
    }

    public gxe(f55 f55Var, l55 l55Var, qaf qafVar) {
        this.a = (byte) 3;
        this.c = f55Var;
        this.d = l55Var;
        this.e = qafVar;
        this.f = new ArrayDeque();
    }

    public gxe(vi9[] vi9VarArr, ra4[] ra4VarArr, ixe ixeVar, sz4 sz4Var) {
        this.a = (byte) 0;
        evh.f(vi9VarArr.length == ra4VarArr.length);
        this.c = vi9VarArr;
        this.d = (ra4[]) ra4VarArr.clone();
        this.e = ixeVar;
        this.f = sz4Var;
        this.b = vi9VarArr.length;
    }

    public gxe(String str) {
        this.a = (byte) 5;
        str.getClass();
        wq wqVar = new wq((byte) 7, false);
        wqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        wqVar.d = iArr;
        wqVar.b = -1;
        this.c = wqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public gxe(m1f m1fVar, int i) {
        this.a = (byte) 7;
        this.f = m1fVar;
        this.c = new of1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public gxe(xde xdeVar, vde[] vdeVarArr) {
        this.a = (byte) 6;
        this.f = xdeVar;
        int length = vdeVarArr.length;
        this.c = new vde[length];
        this.b = length - 1;
        int e = xdeVar.e() + 1;
        vde[][] vdeVarArr2 = new vde[e];
        int[] iArr = new int[e];
        for (vde vdeVar : vdeVarArr) {
            int i = vdeVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            vdeVarArr2[i2] = new vde[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (vde vdeVar2 : vdeVarArr) {
            int i3 = vdeVar2.a.a;
            vde[] vdeVarArr3 = vdeVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            vdeVarArr3[i4] = vdeVar2;
        }
        this.d = vdeVarArr2;
        this.e = new int[((xde) this.f).e() + 1];
    }
}
