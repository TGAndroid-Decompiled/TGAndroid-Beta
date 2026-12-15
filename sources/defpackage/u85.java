package defpackage;

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class u85 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public u85 f;
    public List g;
    public TL_wallet.WalletOnchainGiftAction h;
    public TL_stars.StarGift i;
    public boolean j;
    public TL_wallet.WalletStakingAction k;
    public long l;
    public volatile boolean m;

    public u85(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static u85 a(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty() && arrayList.size() <= 255) {
            if (arrayList.size() == 1) {
                return b((TL_stars.TL_payments_starGiftOnchainOfferTxMessage) arrayList.get(0));
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            long j = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 b = b((TL_stars.TL_payments_starGiftOnchainOfferTxMessage) obj);
                arrayList2.add(b);
                j += b.b;
            }
            u85 u85Var = (u85) arrayList2.get(0);
            u85 u85Var2 = new u85(u85Var.a, j, u85Var.c, u85Var.d, u85Var.e);
            u85Var2.g = DesugarCollections.unmodifiableList(arrayList2);
            return u85Var2;
        }
        ei6.j("Invalid prepared message count");
        return null;
    }

    public static u85 b(TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage) {
        byte[] bArr;
        qd qdVar;
        int i;
        int i2;
        int[] iArr;
        TL_stars.TL_payments_starGiftOnchainOfferTxInitState tL_payments_starGiftOnchainOfferTxInitState = tL_payments_starGiftOnchainOfferTxMessage.init_state;
        qd qdVar2 = null;
        if (tL_payments_starGiftOnchainOfferTxInitState != null) {
            byte[] bArr2 = tL_payments_starGiftOnchainOfferTxInitState.code;
            byte[] bArr3 = tL_payments_starGiftOnchainOfferTxInitState.data;
            if (bArr2 != null && bArr2.length > 0) {
                qdVar = ecf.b(bArr2);
            } else {
                qdVar = null;
            }
            if (bArr3 != null && bArr3.length > 0) {
                qdVar2 = ecf.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            ?? obj = new Object();
            arrayList.add(obj);
            ArrayList arrayList2 = new ArrayList();
            if (qdVar != null) {
                arrayList2.add(Integer.valueOf(ecf.a(arrayList, qdVar)));
            }
            if (qdVar2 != null) {
                arrayList2.add(Integer.valueOf(ecf.a(arrayList, qdVar2)));
            }
            if (qdVar != null) {
                i = 4;
            } else {
                i = 0;
            }
            if (qdVar2 != null) {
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
                v6c v6cVar = (v6c) obj2;
                i5 += (v6cVar.d.length * i4) + v6cVar.c.length + 2;
            }
            int i7 = 1;
            while (i7 < 4 && (i5 >>> (i7 << 3)) != 0) {
                i7++;
            }
            int max = Math.max(1, i7);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ecf.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i4 | 64);
            byteArrayOutputStream.write(max);
            ecf.d(byteArrayOutputStream, arrayList.size(), i4);
            ecf.d(byteArrayOutputStream, 1, i4);
            ecf.d(byteArrayOutputStream, 0, i4);
            ecf.d(byteArrayOutputStream, i5, max);
            ecf.d(byteArrayOutputStream, 0, i4);
            int size3 = arrayList.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList.get(i8);
                i8++;
                v6c v6cVar2 = (v6c) obj3;
                byteArrayOutputStream.write(v6cVar2.a);
                byteArrayOutputStream.write(v6cVar2.b);
                byte[] bArr4 = v6cVar2.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i9 : v6cVar2.d) {
                    ecf.d(byteArrayOutputStream, i9, i4);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (ecf.a == null) {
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
                ecf.a = iArr2;
            }
            int i14 = -1;
            for (byte b : byteArray) {
                i14 = (i14 >>> 8) ^ ecf.a[(b ^ i14) & 255];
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
        return new u85(tL_payments_starGiftOnchainOfferTxMessage.destination, tL_payments_starGiftOnchainOfferTxMessage.value, tL_payments_starGiftOnchainOfferTxMessage.body, bArr, tL_payments_starGiftOnchainOfferTxMessage.mode);
    }
}
