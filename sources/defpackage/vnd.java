package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
public abstract class vnd {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(xg3[] xg3VarArr, byte[] bArr) {
        int i = 0;
        for (xg3 xg3Var : xg3VarArr) {
            i += ((((xg3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, xg3Var.a, xg3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (xg3Var.e << 1) + xg3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, xnd.c)) {
            for (xg3 xg3Var2 : xg3VarArr) {
                j(byteArrayOutputStream, xg3Var2, b(bArr, xg3Var2.a, xg3Var2.b));
                l(byteArrayOutputStream, xg3Var2);
                int[] iArr = xg3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    bre.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, xg3Var2);
            }
        } else {
            for (xg3 xg3Var3 : xg3VarArr) {
                j(byteArrayOutputStream, xg3Var3, b(bArr, xg3Var3.a, xg3Var3.b));
            }
            for (xg3 xg3Var4 : xg3VarArr) {
                l(byteArrayOutputStream, xg3Var4);
                int[] iArr2 = xg3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    bre.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, xg3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        Object obj;
        byte[] bArr2 = xnd.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = xnd.d;
        String str3 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = ":";
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else if (str2.equals("classes.dex")) {
            return str;
        } else {
            if (!str2.contains("!") && !str2.contains(":")) {
                if (!str2.endsWith(".apk")) {
                    return z00.k(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : ":", str2);
                }
            } else if ("!".equals(obj)) {
                return str2.replace(":", "!");
            } else {
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) bre.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static xg3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, xg3[] xg3VarArr) {
        byte[] bArr3 = xnd.f;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(xnd.a, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int d = (int) bre.d(1, fileInputStream);
                    byte[] c = bre.c(fileInputStream, (int) bre.d(4, fileInputStream), (int) bre.d(4, fileInputStream));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                        try {
                            xg3[] e = e(byteArrayInputStream, d, xg3VarArr);
                            byteArrayInputStream.close();
                            return e;
                        } catch (Throwable th) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    knb.g("Content found after the end of file");
                    return null;
                }
                knb.g("Unsupported meta version");
                return null;
            }
            knb.g("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        } else if (Arrays.equals(bArr, xnd.g)) {
            int d2 = (int) bre.d(2, fileInputStream);
            byte[] c2 = bre.c(fileInputStream, (int) bre.d(4, fileInputStream), (int) bre.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
                try {
                    xg3[] f = f(byteArrayInputStream2, bArr2, d2, xg3VarArr);
                    byteArrayInputStream2.close();
                    return f;
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            knb.g("Content found after the end of file");
            return null;
        } else {
            knb.g("Unsupported meta version");
            return null;
        }
    }

    public static xg3[] e(ByteArrayInputStream byteArrayInputStream, int i, xg3[] xg3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new xg3[0];
        }
        if (i == xg3VarArr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = (int) bre.d(2, byteArrayInputStream);
                strArr[i2] = new String(bre.b((int) bre.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            }
            for (int i3 = 0; i3 < i; i3++) {
                xg3 xg3Var = xg3VarArr[i3];
                if (xg3Var.b.equals(strArr[i3])) {
                    int i4 = iArr[i3];
                    xg3Var.e = i4;
                    xg3Var.h = c(byteArrayInputStream, i4);
                } else {
                    knb.g("Order of dexfiles in metadata did not match baseline");
                    return null;
                }
            }
            return xg3VarArr;
        }
        knb.g("Mismatched number of dex files found in metadata");
        return null;
    }

    public static xg3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, xg3[] xg3VarArr) {
        xg3 xg3Var;
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new xg3[0];
        }
        if (i == xg3VarArr.length) {
            for (int i2 = 0; i2 < i; i2++) {
                bre.d(2, byteArrayInputStream);
                String str2 = new String(bre.b((int) bre.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
                long d = bre.d(4, byteArrayInputStream);
                int d2 = (int) bre.d(2, byteArrayInputStream);
                if (xg3VarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    for (int i3 = 0; i3 < xg3VarArr.length; i3++) {
                        if (xg3VarArr[i3].b.equals(str)) {
                            xg3Var = xg3VarArr[i3];
                            break;
                        }
                    }
                }
                xg3Var = null;
                if (xg3Var != null) {
                    xg3Var.d = d;
                    int[] c = c(byteArrayInputStream, d2);
                    if (Arrays.equals(bArr, xnd.e)) {
                        xg3Var.e = d2;
                        xg3Var.h = c;
                    }
                } else {
                    knb.g("Missing profile key: ".concat(str2));
                    return null;
                }
            }
            return xg3VarArr;
        }
        knb.g("Mismatched number of dex files found in metadata");
        return null;
    }

    public static xg3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, xnd.b)) {
            int d = (int) bre.d(1, fileInputStream);
            byte[] c = bre.c(fileInputStream, (int) bre.d(4, fileInputStream), (int) bre.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                try {
                    xg3[] h = h(byteArrayInputStream, str, d);
                    byteArrayInputStream.close();
                    return h;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            knb.g("Content found after the end of file");
            return null;
        }
        knb.g("Unsupported version");
        return null;
    }

    public static xg3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2;
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new xg3[0];
        }
        xg3[] xg3VarArr = new xg3[i];
        for (int i4 = 0; i4 < i; i4++) {
            int d = (int) bre.d(2, byteArrayInputStream);
            xg3VarArr[i4] = new xg3(str, new String(bre.b((int) bre.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8), bre.d(4, byteArrayInputStream), d, (int) bre.d(4, byteArrayInputStream), (int) bre.d(4, byteArrayInputStream), new int[d], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i) {
            xg3 xg3Var = xg3VarArr[i5];
            int available = byteArrayInputStream.available();
            int i6 = xg3Var.f;
            int i7 = xg3Var.g;
            TreeMap treeMap = xg3Var.i;
            int i8 = available - i6;
            int i9 = i3;
            while (byteArrayInputStream.available() > i8) {
                i9 += (int) bre.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i9), 1);
                int d2 = (int) bre.d(2, byteArrayInputStream);
                while (d2 > 0) {
                    bre.d(2, byteArrayInputStream);
                    int d3 = (int) bre.d(1, byteArrayInputStream);
                    if (d3 != 6 && d3 != 7) {
                        while (d3 > 0) {
                            bre.d(1, byteArrayInputStream);
                            int i10 = i3;
                            int i11 = i5;
                            for (int d4 = (int) bre.d(1, byteArrayInputStream); d4 > 0; d4--) {
                                bre.d(2, byteArrayInputStream);
                            }
                            d3--;
                            i3 = i10;
                            i5 = i11;
                        }
                    }
                    d2--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i12 = i3;
            int i13 = i5;
            if (byteArrayInputStream.available() == i8) {
                xg3Var.h = c(byteArrayInputStream, xg3Var.e);
                BitSet valueOf = BitSet.valueOf(bre.b((((i7 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
                for (int i14 = i12; i14 < i7; i14++) {
                    if (valueOf.get(i14)) {
                        i2 = 2;
                    } else {
                        i2 = i12;
                    }
                    if (valueOf.get(i14 + i7)) {
                        i2 |= 4;
                    }
                    if (i2 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i14));
                        if (num == null) {
                            num = Integer.valueOf(i12);
                        }
                        treeMap.put(Integer.valueOf(i14), Integer.valueOf(num.intValue() | i2));
                    }
                }
                i5 = i13 + 1;
                i3 = i12;
            } else {
                knb.g("Read too much data during profile line parse");
                return null;
            }
        }
        return xg3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, xg3[] xg3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = xnd.a;
        int i2 = 0;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                bre.f(byteArrayOutputStream2, xg3VarArr.length);
                int i3 = 2;
                for (xg3 xg3Var : xg3VarArr) {
                    bre.e(byteArrayOutputStream2, xg3Var.c, 4);
                    bre.e(byteArrayOutputStream2, xg3Var.d, 4);
                    bre.e(byteArrayOutputStream2, xg3Var.g, 4);
                    String b2 = b(bArr2, xg3Var.a, xg3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = b2.getBytes(charset).length;
                    bre.f(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(b2.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 == byteArray.length) {
                    cad cadVar = new cad(1, false, byteArray);
                    byteArrayOutputStream2.close();
                    arrayList2.add(cadVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < xg3VarArr.length) {
                        try {
                            xg3 xg3Var2 = xg3VarArr[i4];
                            bre.f(byteArrayOutputStream3, i4);
                            bre.f(byteArrayOutputStream3, xg3Var2.e);
                            i5 = i5 + 4 + (xg3Var2.e << 1);
                            int[] iArr = xg3Var2.h;
                            int length3 = iArr.length;
                            int i6 = i2;
                            while (i2 < length3) {
                                int i7 = iArr[i2];
                                bre.f(byteArrayOutputStream3, i7 - i6);
                                i2++;
                                i6 = i7;
                            }
                            i4++;
                            i2 = 0;
                        } finally {
                        }
                    }
                    int i8 = 2;
                    byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                    if (i5 == byteArray2.length) {
                        cad cadVar2 = new cad(3, true, byteArray2);
                        byteArrayOutputStream3.close();
                        arrayList2.add(cadVar2);
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < xg3VarArr.length) {
                            try {
                                xg3 xg3Var3 = xg3VarArr[i9];
                                int i11 = 0;
                                for (Map.Entry entry : xg3Var3.i.entrySet()) {
                                    i11 |= ((Integer) entry.getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                k(byteArrayOutputStream4, xg3Var3);
                                byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                byteArrayOutputStream4.close();
                                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                l(byteArrayOutputStream5, xg3Var3);
                                byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                                byteArrayOutputStream5.close();
                                bre.f(byteArrayOutputStream2, i9);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i12 = i10 + 6;
                                ArrayList arrayList4 = arrayList3;
                                bre.e(byteArrayOutputStream2, length4, 4);
                                bre.f(byteArrayOutputStream2, i11);
                                byteArrayOutputStream2.write(byteArray3);
                                byteArrayOutputStream2.write(byteArray4);
                                i10 = i12 + length4;
                                i9++;
                                arrayList3 = arrayList4;
                            } finally {
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream2.toByteArray();
                        if (i10 == byteArray5.length) {
                            cad cadVar3 = new cad(4, true, byteArray5);
                            byteArrayOutputStream2.close();
                            arrayList2.add(cadVar3);
                            long size = 12 + (arrayList2.size() << 4);
                            bre.e(byteArrayOutputStream, arrayList2.size(), 4);
                            int i13 = 0;
                            while (i13 < arrayList2.size()) {
                                cad cadVar4 = (cad) arrayList2.get(i13);
                                int i14 = cadVar4.a;
                                byte[] bArr3 = cadVar4.b;
                                if (i14 != 1) {
                                    if (i14 != i8) {
                                        if (i14 != 3) {
                                            if (i14 != 4) {
                                                if (i14 == 5) {
                                                    i = 4;
                                                } else {
                                                    throw null;
                                                }
                                            } else {
                                                i = 3;
                                            }
                                        } else {
                                            i = 2;
                                        }
                                    } else {
                                        i = 1;
                                    }
                                } else {
                                    i = 0;
                                }
                                bre.e(byteArrayOutputStream, i, 4);
                                bre.e(byteArrayOutputStream, size, 4);
                                if (cadVar4.c) {
                                    long length5 = bArr3.length;
                                    byte[] a2 = bre.a(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(a2);
                                    bre.e(byteArrayOutputStream, a2.length, 4);
                                    bre.e(byteArrayOutputStream, length5, 4);
                                    length = a2.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    bre.e(byteArrayOutputStream, bArr3.length, 4);
                                    bre.e(byteArrayOutputStream, 0L, 4);
                                    length = bArr3.length;
                                }
                                size += length;
                                i13++;
                                arrayList5 = arrayList;
                                i8 = 2;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                                byteArrayOutputStream.write((byte[]) arrayList6.get(i15));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
            } finally {
                try {
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        }
        byte[] bArr4 = xnd.b;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] a3 = a(xg3VarArr, bArr4);
            bre.e(byteArrayOutputStream, xg3VarArr.length, 1);
            bre.e(byteArrayOutputStream, a3.length, 4);
            byte[] a4 = bre.a(a3);
            bre.e(byteArrayOutputStream, a4.length, 4);
            byteArrayOutputStream.write(a4);
            return true;
        }
        byte[] bArr5 = xnd.d;
        if (Arrays.equals(bArr, bArr5)) {
            bre.e(byteArrayOutputStream, xg3VarArr.length, 1);
            for (xg3 xg3Var4 : xg3VarArr) {
                String b3 = b(bArr5, xg3Var4.a, xg3Var4.b);
                Charset charset2 = StandardCharsets.UTF_8;
                bre.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                bre.f(byteArrayOutputStream, xg3Var4.h.length);
                bre.e(byteArrayOutputStream, xg3Var4.i.size() << 2, 4);
                bre.e(byteArrayOutputStream, xg3Var4.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                for (Integer num : xg3Var4.i.keySet()) {
                    bre.f(byteArrayOutputStream, num.intValue());
                    bre.f(byteArrayOutputStream, 0);
                }
                for (int i16 : xg3Var4.h) {
                    bre.f(byteArrayOutputStream, i16);
                }
            }
            return true;
        }
        byte[] bArr6 = xnd.c;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] a5 = a(xg3VarArr, bArr6);
            bre.e(byteArrayOutputStream, xg3VarArr.length, 1);
            bre.e(byteArrayOutputStream, a5.length, 4);
            byte[] a6 = bre.a(a5);
            bre.e(byteArrayOutputStream, a6.length, 4);
            byteArrayOutputStream.write(a6);
            return true;
        }
        byte[] bArr7 = xnd.e;
        if (Arrays.equals(bArr, bArr7)) {
            bre.f(byteArrayOutputStream, xg3VarArr.length);
            for (xg3 xg3Var5 : xg3VarArr) {
                String str = xg3Var5.a;
                TreeMap treeMap = xg3Var5.i;
                String b4 = b(bArr7, str, xg3Var5.b);
                Charset charset3 = StandardCharsets.UTF_8;
                bre.f(byteArrayOutputStream, b4.getBytes(charset3).length);
                bre.f(byteArrayOutputStream, treeMap.size());
                bre.f(byteArrayOutputStream, xg3Var5.h.length);
                bre.e(byteArrayOutputStream, xg3Var5.c, 4);
                byteArrayOutputStream.write(b4.getBytes(charset3));
                for (Integer num2 : treeMap.keySet()) {
                    bre.f(byteArrayOutputStream, num2.intValue());
                }
                for (int i17 : xg3Var5.h) {
                    bre.f(byteArrayOutputStream, i17);
                }
            }
            return true;
        }
        return false;
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, xg3 xg3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        bre.f(byteArrayOutputStream, str.getBytes(charset).length);
        bre.f(byteArrayOutputStream, xg3Var.e);
        bre.e(byteArrayOutputStream, xg3Var.f, 4);
        bre.e(byteArrayOutputStream, xg3Var.c, 4);
        bre.e(byteArrayOutputStream, xg3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, xg3 xg3Var) {
        byte[] bArr = new byte[(((xg3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : xg3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + xg3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, xg3 xg3Var) {
        int i = 0;
        for (Map.Entry entry : xg3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                bre.f(byteArrayOutputStream, intValue - i);
                bre.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
