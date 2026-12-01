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
public abstract class rmd {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(eg3[] eg3VarArr, byte[] bArr) {
        int i = 0;
        for (eg3 eg3Var : eg3VarArr) {
            i += ((((eg3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, eg3Var.a, eg3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (eg3Var.e << 1) + eg3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, tmd.c)) {
            for (eg3 eg3Var2 : eg3VarArr) {
                j(byteArrayOutputStream, eg3Var2, b(bArr, eg3Var2.a, eg3Var2.b));
                l(byteArrayOutputStream, eg3Var2);
                int[] iArr = eg3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    ype.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, eg3Var2);
            }
        } else {
            for (eg3 eg3Var3 : eg3VarArr) {
                j(byteArrayOutputStream, eg3Var3, b(bArr, eg3Var3.a, eg3Var3.b));
            }
            for (eg3 eg3Var4 : eg3VarArr) {
                l(byteArrayOutputStream, eg3Var4);
                int[] iArr2 = eg3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    ype.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, eg3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        Object obj;
        byte[] bArr2 = tmd.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = tmd.d;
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
                    return m00.k(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : ":", str2);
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
            i2 += (int) ype.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static eg3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, eg3[] eg3VarArr) {
        byte[] bArr3 = tmd.f;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(tmd.a, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int d = (int) ype.d(1, fileInputStream);
                    byte[] c = ype.c(fileInputStream, (int) ype.d(4, fileInputStream), (int) ype.d(4, fileInputStream));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                        try {
                            eg3[] e = e(byteArrayInputStream, d, eg3VarArr);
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
                    nmb.g("Content found after the end of file");
                    return null;
                }
                nmb.g("Unsupported meta version");
                return null;
            }
            nmb.g("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        } else if (Arrays.equals(bArr, tmd.g)) {
            int d2 = (int) ype.d(2, fileInputStream);
            byte[] c2 = ype.c(fileInputStream, (int) ype.d(4, fileInputStream), (int) ype.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
                try {
                    eg3[] f = f(byteArrayInputStream2, bArr2, d2, eg3VarArr);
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
            nmb.g("Content found after the end of file");
            return null;
        } else {
            nmb.g("Unsupported meta version");
            return null;
        }
    }

    public static eg3[] e(ByteArrayInputStream byteArrayInputStream, int i, eg3[] eg3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new eg3[0];
        }
        if (i == eg3VarArr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = (int) ype.d(2, byteArrayInputStream);
                strArr[i2] = new String(ype.b((int) ype.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            }
            for (int i3 = 0; i3 < i; i3++) {
                eg3 eg3Var = eg3VarArr[i3];
                if (eg3Var.b.equals(strArr[i3])) {
                    int i4 = iArr[i3];
                    eg3Var.e = i4;
                    eg3Var.h = c(byteArrayInputStream, i4);
                } else {
                    nmb.g("Order of dexfiles in metadata did not match baseline");
                    return null;
                }
            }
            return eg3VarArr;
        }
        nmb.g("Mismatched number of dex files found in metadata");
        return null;
    }

    public static eg3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, eg3[] eg3VarArr) {
        eg3 eg3Var;
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new eg3[0];
        }
        if (i == eg3VarArr.length) {
            for (int i2 = 0; i2 < i; i2++) {
                ype.d(2, byteArrayInputStream);
                String str2 = new String(ype.b((int) ype.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
                long d = ype.d(4, byteArrayInputStream);
                int d2 = (int) ype.d(2, byteArrayInputStream);
                if (eg3VarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    for (int i3 = 0; i3 < eg3VarArr.length; i3++) {
                        if (eg3VarArr[i3].b.equals(str)) {
                            eg3Var = eg3VarArr[i3];
                            break;
                        }
                    }
                }
                eg3Var = null;
                if (eg3Var != null) {
                    eg3Var.d = d;
                    int[] c = c(byteArrayInputStream, d2);
                    if (Arrays.equals(bArr, tmd.e)) {
                        eg3Var.e = d2;
                        eg3Var.h = c;
                    }
                } else {
                    nmb.g("Missing profile key: ".concat(str2));
                    return null;
                }
            }
            return eg3VarArr;
        }
        nmb.g("Mismatched number of dex files found in metadata");
        return null;
    }

    public static eg3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, tmd.b)) {
            int d = (int) ype.d(1, fileInputStream);
            byte[] c = ype.c(fileInputStream, (int) ype.d(4, fileInputStream), (int) ype.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                try {
                    eg3[] h = h(byteArrayInputStream, str, d);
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
            nmb.g("Content found after the end of file");
            return null;
        }
        nmb.g("Unsupported version");
        return null;
    }

    public static eg3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2;
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new eg3[0];
        }
        eg3[] eg3VarArr = new eg3[i];
        for (int i4 = 0; i4 < i; i4++) {
            int d = (int) ype.d(2, byteArrayInputStream);
            eg3VarArr[i4] = new eg3(str, new String(ype.b((int) ype.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8), ype.d(4, byteArrayInputStream), d, (int) ype.d(4, byteArrayInputStream), (int) ype.d(4, byteArrayInputStream), new int[d], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i) {
            eg3 eg3Var = eg3VarArr[i5];
            int available = byteArrayInputStream.available();
            int i6 = eg3Var.f;
            int i7 = eg3Var.g;
            TreeMap treeMap = eg3Var.i;
            int i8 = available - i6;
            int i9 = i3;
            while (byteArrayInputStream.available() > i8) {
                i9 += (int) ype.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i9), 1);
                int d2 = (int) ype.d(2, byteArrayInputStream);
                while (d2 > 0) {
                    ype.d(2, byteArrayInputStream);
                    int d3 = (int) ype.d(1, byteArrayInputStream);
                    if (d3 != 6 && d3 != 7) {
                        while (d3 > 0) {
                            ype.d(1, byteArrayInputStream);
                            int i10 = i3;
                            int i11 = i5;
                            for (int d4 = (int) ype.d(1, byteArrayInputStream); d4 > 0; d4--) {
                                ype.d(2, byteArrayInputStream);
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
                eg3Var.h = c(byteArrayInputStream, eg3Var.e);
                BitSet valueOf = BitSet.valueOf(ype.b((((i7 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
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
                nmb.g("Read too much data during profile line parse");
                return null;
            }
        }
        return eg3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, eg3[] eg3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = tmd.a;
        int i2 = 0;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                ype.f(byteArrayOutputStream2, eg3VarArr.length);
                int i3 = 2;
                for (eg3 eg3Var : eg3VarArr) {
                    ype.e(byteArrayOutputStream2, eg3Var.c, 4);
                    ype.e(byteArrayOutputStream2, eg3Var.d, 4);
                    ype.e(byteArrayOutputStream2, eg3Var.g, 4);
                    String b2 = b(bArr2, eg3Var.a, eg3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = b2.getBytes(charset).length;
                    ype.f(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(b2.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 == byteArray.length) {
                    z8d z8dVar = new z8d(1, false, byteArray);
                    byteArrayOutputStream2.close();
                    arrayList2.add(z8dVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < eg3VarArr.length) {
                        try {
                            eg3 eg3Var2 = eg3VarArr[i4];
                            ype.f(byteArrayOutputStream3, i4);
                            ype.f(byteArrayOutputStream3, eg3Var2.e);
                            i5 = i5 + 4 + (eg3Var2.e << 1);
                            int[] iArr = eg3Var2.h;
                            int length3 = iArr.length;
                            int i6 = i2;
                            while (i2 < length3) {
                                int i7 = iArr[i2];
                                ype.f(byteArrayOutputStream3, i7 - i6);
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
                        z8d z8dVar2 = new z8d(3, true, byteArray2);
                        byteArrayOutputStream3.close();
                        arrayList2.add(z8dVar2);
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < eg3VarArr.length) {
                            try {
                                eg3 eg3Var3 = eg3VarArr[i9];
                                int i11 = 0;
                                for (Map.Entry entry : eg3Var3.i.entrySet()) {
                                    i11 |= ((Integer) entry.getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                k(byteArrayOutputStream4, eg3Var3);
                                byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                byteArrayOutputStream4.close();
                                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                l(byteArrayOutputStream5, eg3Var3);
                                byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                                byteArrayOutputStream5.close();
                                ype.f(byteArrayOutputStream2, i9);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i12 = i10 + 6;
                                ArrayList arrayList4 = arrayList3;
                                ype.e(byteArrayOutputStream2, length4, 4);
                                ype.f(byteArrayOutputStream2, i11);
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
                            z8d z8dVar3 = new z8d(4, true, byteArray5);
                            byteArrayOutputStream2.close();
                            arrayList2.add(z8dVar3);
                            long size = 12 + (arrayList2.size() << 4);
                            ype.e(byteArrayOutputStream, arrayList2.size(), 4);
                            int i13 = 0;
                            while (i13 < arrayList2.size()) {
                                z8d z8dVar4 = (z8d) arrayList2.get(i13);
                                int i14 = z8dVar4.a;
                                byte[] bArr3 = z8dVar4.b;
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
                                ype.e(byteArrayOutputStream, i, 4);
                                ype.e(byteArrayOutputStream, size, 4);
                                if (z8dVar4.c) {
                                    long length5 = bArr3.length;
                                    byte[] a2 = ype.a(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(a2);
                                    ype.e(byteArrayOutputStream, a2.length, 4);
                                    ype.e(byteArrayOutputStream, length5, 4);
                                    length = a2.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    ype.e(byteArrayOutputStream, bArr3.length, 4);
                                    ype.e(byteArrayOutputStream, 0L, 4);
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
        byte[] bArr4 = tmd.b;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] a3 = a(eg3VarArr, bArr4);
            ype.e(byteArrayOutputStream, eg3VarArr.length, 1);
            ype.e(byteArrayOutputStream, a3.length, 4);
            byte[] a4 = ype.a(a3);
            ype.e(byteArrayOutputStream, a4.length, 4);
            byteArrayOutputStream.write(a4);
            return true;
        }
        byte[] bArr5 = tmd.d;
        if (Arrays.equals(bArr, bArr5)) {
            ype.e(byteArrayOutputStream, eg3VarArr.length, 1);
            for (eg3 eg3Var4 : eg3VarArr) {
                String b3 = b(bArr5, eg3Var4.a, eg3Var4.b);
                Charset charset2 = StandardCharsets.UTF_8;
                ype.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                ype.f(byteArrayOutputStream, eg3Var4.h.length);
                ype.e(byteArrayOutputStream, eg3Var4.i.size() << 2, 4);
                ype.e(byteArrayOutputStream, eg3Var4.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                for (Integer num : eg3Var4.i.keySet()) {
                    ype.f(byteArrayOutputStream, num.intValue());
                    ype.f(byteArrayOutputStream, 0);
                }
                for (int i16 : eg3Var4.h) {
                    ype.f(byteArrayOutputStream, i16);
                }
            }
            return true;
        }
        byte[] bArr6 = tmd.c;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] a5 = a(eg3VarArr, bArr6);
            ype.e(byteArrayOutputStream, eg3VarArr.length, 1);
            ype.e(byteArrayOutputStream, a5.length, 4);
            byte[] a6 = ype.a(a5);
            ype.e(byteArrayOutputStream, a6.length, 4);
            byteArrayOutputStream.write(a6);
            return true;
        }
        byte[] bArr7 = tmd.e;
        if (Arrays.equals(bArr, bArr7)) {
            ype.f(byteArrayOutputStream, eg3VarArr.length);
            for (eg3 eg3Var5 : eg3VarArr) {
                String str = eg3Var5.a;
                TreeMap treeMap = eg3Var5.i;
                String b4 = b(bArr7, str, eg3Var5.b);
                Charset charset3 = StandardCharsets.UTF_8;
                ype.f(byteArrayOutputStream, b4.getBytes(charset3).length);
                ype.f(byteArrayOutputStream, treeMap.size());
                ype.f(byteArrayOutputStream, eg3Var5.h.length);
                ype.e(byteArrayOutputStream, eg3Var5.c, 4);
                byteArrayOutputStream.write(b4.getBytes(charset3));
                for (Integer num2 : treeMap.keySet()) {
                    ype.f(byteArrayOutputStream, num2.intValue());
                }
                for (int i17 : eg3Var5.h) {
                    ype.f(byteArrayOutputStream, i17);
                }
            }
            return true;
        }
        return false;
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, eg3 eg3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        ype.f(byteArrayOutputStream, str.getBytes(charset).length);
        ype.f(byteArrayOutputStream, eg3Var.e);
        ype.e(byteArrayOutputStream, eg3Var.f, 4);
        ype.e(byteArrayOutputStream, eg3Var.c, 4);
        ype.e(byteArrayOutputStream, eg3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, eg3 eg3Var) {
        byte[] bArr = new byte[(((eg3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : eg3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + eg3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, eg3 eg3Var) {
        int i = 0;
        for (Map.Entry entry : eg3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ype.f(byteArrayOutputStream, intValue - i);
                ype.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
