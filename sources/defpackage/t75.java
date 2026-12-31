package defpackage;

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
public final class t75 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public t75 f;
    public List g;
    public pbd h;
    public fwc i;
    public boolean j;
    public zbd k;
    public long l;
    public volatile boolean m;

    public t75(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static t75 a(grd grdVar) {
        byte[] bArr;
        so6 so6Var;
        int i;
        int i2;
        int[] iArr;
        frd frdVar = grdVar.init_state;
        so6 so6Var2 = null;
        if (frdVar != null) {
            byte[] bArr2 = frdVar.code;
            byte[] bArr3 = frdVar.data;
            if (bArr2 != null && bArr2.length > 0) {
                so6Var = adi.b(bArr2);
            } else {
                so6Var = null;
            }
            if (bArr3 != null && bArr3.length > 0) {
                so6Var2 = adi.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            ?? obj = new Object();
            arrayList.add(obj);
            ArrayList arrayList2 = new ArrayList();
            if (so6Var != null) {
                arrayList2.add(Integer.valueOf(adi.a(arrayList, so6Var)));
            }
            if (so6Var2 != null) {
                arrayList2.add(Integer.valueOf(adi.a(arrayList, so6Var2)));
            }
            if (so6Var != null) {
                i = 4;
            } else {
                i = 0;
            }
            if (so6Var2 != null) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            obj.c = new byte[]{(byte) (((i | i2) << 3) | 4)};
            obj.d = new int[arrayList2.size()];
            int i3 = 0;
            while (true) {
                iArr = obj.d;
                if (i3 >= iArr.length) {
                    break;
                }
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
                i3++;
            }
            obj.a = iArr.length;
            obj.b = 1;
            int size = arrayList.size();
            int i4 = 1;
            while (i4 < 4 && (size >>> (i4 << 3)) != 0) {
                i4++;
            }
            int size2 = arrayList.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                u3f u3fVar = (u3f) obj2;
                i5 += (u3fVar.d.length * i4) + u3fVar.c.length + 2;
            }
            int i7 = 1;
            while (i7 < 4 && (i5 >>> (i7 << 3)) != 0) {
                i7++;
            }
            int max = Math.max(1, i7);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            adi.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i4 | 64);
            byteArrayOutputStream.write(max);
            adi.d(byteArrayOutputStream, arrayList.size(), i4);
            adi.d(byteArrayOutputStream, 1, i4);
            adi.d(byteArrayOutputStream, 0, i4);
            adi.d(byteArrayOutputStream, i5, max);
            adi.d(byteArrayOutputStream, 0, i4);
            int size3 = arrayList.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList.get(i8);
                i8++;
                u3f u3fVar2 = (u3f) obj3;
                byteArrayOutputStream.write(u3fVar2.a);
                byteArrayOutputStream.write(u3fVar2.b);
                byte[] bArr4 = u3fVar2.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i9 : u3fVar2.d) {
                    adi.d(byteArrayOutputStream, i9, i4);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (adi.a == null) {
                int[] iArr2 = new int[256];
                for (int i10 = 0; i10 < 256; i10++) {
                    int i11 = i10;
                    for (int i12 = 0; i12 < 8; i12++) {
                        int i13 = i11 & 1;
                        i11 >>>= 1;
                        if (i13 != 0) {
                            i11 ^= -2097792136;
                        }
                    }
                    iArr2[i10] = i11;
                }
                adi.a = iArr2;
            }
            int i14 = -1;
            for (byte b : byteArray) {
                i14 = (i14 >>> 8) ^ adi.a[(b ^ i14) & 255];
            }
            int i15 = ~i14;
            byte[] bArr5 = new byte[byteArray.length + 4];
            System.arraycopy(byteArray, 0, bArr5, 0, byteArray.length);
            bArr5[byteArray.length] = (byte) i15;
            bArr5[byteArray.length + 1] = (byte) (i15 >>> 8);
            bArr5[byteArray.length + 2] = (byte) (i15 >>> 16);
            bArr5[byteArray.length + 3] = (byte) (i15 >>> 24);
            bArr = bArr5;
        } else {
            bArr = null;
        }
        return new t75(grdVar.destination, grdVar.value, grdVar.body, bArr, grdVar.mode);
    }

    public static t75 b(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty() && arrayList.size() <= 255) {
            if (arrayList.size() == 1) {
                return a((grd) arrayList.get(0));
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            long j = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t75 a = a((grd) obj);
                arrayList2.add(a);
                j += a.b;
            }
            t75 t75Var = (t75) arrayList2.get(0);
            t75 t75Var2 = new t75(t75Var.a, j, t75Var.c, t75Var.d, t75Var.e);
            t75Var2.g = DesugarCollections.unmodifiableList(arrayList2);
            return t75Var2;
        }
        qf6.j("Invalid prepared message count");
        return null;
    }
}
