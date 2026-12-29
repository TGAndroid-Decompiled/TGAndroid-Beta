package defpackage;

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class na5 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public na5 f;
    public List g;
    public TL_wallet.WalletOnchainGiftAction h;
    public TL_stars.StarGift i;
    public boolean j;
    public t4d k;
    public long l;
    public volatile boolean m;

    public na5(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static na5 a(oid oidVar) {
        byte[] bArr;
        ls6 ls6Var;
        int i;
        int i2;
        int[] iArr;
        nid nidVar = oidVar.init_state;
        ls6 ls6Var2 = null;
        if (nidVar != null) {
            byte[] bArr2 = nidVar.code;
            byte[] bArr3 = nidVar.data;
            if (bArr2 != null && bArr2.length > 0) {
                ls6Var = f4i.b(bArr2);
            } else {
                ls6Var = null;
            }
            if (bArr3 != null && bArr3.length > 0) {
                ls6Var2 = f4i.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            ?? obj = new Object();
            arrayList.add(obj);
            ArrayList arrayList2 = new ArrayList();
            if (ls6Var != null) {
                arrayList2.add(Integer.valueOf(f4i.a(arrayList, ls6Var)));
            }
            if (ls6Var2 != null) {
                arrayList2.add(Integer.valueOf(f4i.a(arrayList, ls6Var2)));
            }
            if (ls6Var != null) {
                i = 4;
            } else {
                i = 0;
            }
            if (ls6Var2 != null) {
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
                yue yueVar = (yue) obj2;
                i5 += (yueVar.d.length * i4) + yueVar.c.length + 2;
            }
            int i7 = 1;
            while (i7 < 4 && (i5 >>> (i7 << 3)) != 0) {
                i7++;
            }
            int max = Math.max(1, i7);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f4i.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i4 | 64);
            byteArrayOutputStream.write(max);
            f4i.d(byteArrayOutputStream, arrayList.size(), i4);
            f4i.d(byteArrayOutputStream, 1, i4);
            f4i.d(byteArrayOutputStream, 0, i4);
            f4i.d(byteArrayOutputStream, i5, max);
            f4i.d(byteArrayOutputStream, 0, i4);
            int size3 = arrayList.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList.get(i8);
                i8++;
                yue yueVar2 = (yue) obj3;
                byteArrayOutputStream.write(yueVar2.a);
                byteArrayOutputStream.write(yueVar2.b);
                byte[] bArr4 = yueVar2.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i9 : yueVar2.d) {
                    f4i.d(byteArrayOutputStream, i9, i4);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (f4i.a == null) {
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
                f4i.a = iArr2;
            }
            int i14 = -1;
            for (byte b : byteArray) {
                i14 = (i14 >>> 8) ^ f4i.a[(b ^ i14) & 255];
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
        return new na5(oidVar.destination, oidVar.value, oidVar.body, bArr, oidVar.mode);
    }

    public static na5 b(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty() && arrayList.size() <= 255) {
            if (arrayList.size() == 1) {
                return a((oid) arrayList.get(0));
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            long j = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                na5 a = a((oid) obj);
                arrayList2.add(a);
                j += a.b;
            }
            na5 na5Var = (na5) arrayList2.get(0);
            na5 na5Var2 = new na5(na5Var.a, j, na5Var.c, na5Var.d, na5Var.e);
            na5Var2.g = DesugarCollections.unmodifiableList(arrayList2);
            return na5Var2;
        }
        ej6.j("Invalid prepared message count");
        return null;
    }
}
